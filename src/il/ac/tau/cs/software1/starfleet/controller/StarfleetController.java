package il.ac.tau.cs.software1.starfleet.controller;

import il.ac.tau.cs.software1.starfleet.StarfleetReport;
import il.ac.tau.cs.software1.starfleet.model.*;
import il.ac.tau.cs.software1.starfleet.view.*;
import java.util.List;

/*
 * The controller of Starfleet Command: it connects the model (a Fleet) with the view.
 *
 * The model does not know that a view exists, and the view does not know what to do with the
 * fleet. The controller is the only one that knows both: it tells the view what to show, and
 * it decides what happens to the fleet when the user asks for something.
 */
public class StarfleetController {

	private Fleet fleet;
	private StarfleetView view;

	public StarfleetController(Fleet fleet, StarfleetView view) {
		this.fleet = fleet;
		this.view = view;

		// TODO (Question 13): add a listener to the fleet, and show the fleet in the view
		fleet.addListener(() -> refresh());
		view.setCommissionCallback((form) -> commission(form));
		view.setDecommissionCallback((ship) -> decommission(ship));
		view.setReportCallback(() -> report());
		refresh();

		// TODO (Question 14): set the three callbacks of the view
	}

	// Shows the current state of the fleet in the view: the ships, and the status line
	public void refresh() {
		// TODO (Question 13): implement
		List<Spaceship> ships = fleet.getShips();
		view.showShips(ships);

		int shipCount = ships.size();
		int crewCount = StarfleetManager.getTotalNumberOfFleetCrewMembers(ships);
		int maintenanceCost = StarfleetManager.getTotalMaintenanceCost(ships);

		String status = "Ships: " + shipCount + " | Crew members: " + crewCount + " | Annual maintenance cost: " + maintenanceCost;
		view.showStatus(status);
	}

	// The user filled the "Commission Ship" form
	public void commission(ShipForm form) {
		// TODO (Question 14): implement
		if (form.name == null || form.name.isEmpty()) {
			view.showError("A ship must have a name");
		}
		else {
			Spaceship ship = ShipFactory.create(form);
			boolean added = fleet.add(ship);
			if (!added) {
				view.showError("The fleet already has a ship named " + form.name);
			}
		}
	}

	// The user asked to decommission the given ship (null if no ship was selected)
	public void decommission(Spaceship ship) {
		// TODO (Question 14): implement
		if (ship == null) {
			view.showError("No ship is selected");
		}
		else {
			fleet.remove(ship);
		}
	}

	// The user asked for the official fleet report
	public void report() {
		// TODO (Question 14): implement
		String reportText = StarfleetReport.create(fleet.getShips());
		view.showReport(reportText);
	}
}

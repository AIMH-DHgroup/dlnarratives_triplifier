package narra.triplifier.resource;

public class Place extends Entity {

	private String coordinatesPoint;
	private String coordinatesPolygon;

	public Place() {
		this.type = "place";
	}

	public String getCoordinatesPoint() {
		return coordinatesPoint;
	}

	public void setCoordinatesPoint(String coordinatesPoint) {
		this.coordinatesPoint = coordinatesPoint;
	}

	public String getCoordinatesPolygon() {
		return coordinatesPolygon;
	}

	public void setCoordinatesPolygon(String coordinatesPolygon) {
		this.coordinatesPolygon = coordinatesPolygon;
	}
}

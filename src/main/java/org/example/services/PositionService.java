package org.example.services;

import gov.nasa.worldwind.geom.Position;
import org.example.api.APICall;
import org.example.repository.ISSJDBC;

public class PositionService {
    ISSJDBC issjdbc = new ISSJDBC();
    public Position getISSPosition(){
        Position position = APICall.getCurrentIssPosition();
        issjdbc.insertPosition(position.getLongitude().toDecimalDegreesString(7).toString(),
                                position.getLatitude().toDecimalDegreesString(7).toString());
        return position;
    }
}

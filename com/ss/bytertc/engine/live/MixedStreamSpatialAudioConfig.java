package com.ss.bytertc.engine.live;

import com.ss.bytertc.engine.data.HumanOrientation;
import com.ss.bytertc.engine.data.Position;

/* loaded from: classes8.dex */
public class MixedStreamSpatialAudioConfig {
    public boolean enableSpatialRender;
    public Position audienceSpatialPosition = new Position();
    public HumanOrientation audienceSpatialOrientation = new HumanOrientation();

    public MixedStreamSpatialAudioConfig setAudienceSpatialPosition(float f, float f2, float f3) {
        Position position = this.audienceSpatialPosition;
        position.x = f;
        position.y = f2;
        position.z = f3;
        return this;
    }
}

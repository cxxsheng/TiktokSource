package com.ss.android.videoshop.event;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes40.dex */
public class ProgressChangeEvent extends CommonLayerEvent {
    public long LIZJ;
    public long LIZLLL;

    public long getDuration() {
        return this.LIZLLL;
    }

    public long getPosition() {
        return this.LIZJ;
    }

    public ProgressChangeEvent() {
        super(CameraPositionSearchWaitTime.DEFAULT);
    }
}

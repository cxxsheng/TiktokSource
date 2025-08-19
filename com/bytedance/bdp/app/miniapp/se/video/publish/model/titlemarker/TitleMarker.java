package com.bytedance.bdp.app.miniapp.se.video.publish.model.titlemarker;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes5.dex */
public abstract class TitleMarker implements Serializable {
    public int distanceOfEnd;

    @SerializedName("start")
    public int start;

    public final int getDistanceOfEnd() {
        return this.distanceOfEnd;
    }

    public final int getStart() {
        return this.start;
    }

    public final void setDistanceOfEnd(int i) {
        this.distanceOfEnd = i;
    }

    public final void setStart(int i) {
        this.start = i;
    }

    public boolean checkValid(int i) {
        if (this.start < 0) {
            this.start = 0;
        }
        if (this.start > i) {
            this.start = i;
            return true;
        }
        return true;
    }
}

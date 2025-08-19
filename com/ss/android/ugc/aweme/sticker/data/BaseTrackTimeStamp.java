package com.ss.android.ugc.aweme.sticker.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes10.dex */
public class BaseTrackTimeStamp implements Serializable {

    @SerializedName("p")
    public int pts;

    public int getPts() {
        return this.pts;
    }

    public BaseTrackTimeStamp() {
        this.pts = -1;
    }

    public boolean isFullTrack() {
        if (-1 == this.pts) {
            return true;
        }
        return false;
    }

    public void setPts(int i) {
        this.pts = i;
    }

    public BaseTrackTimeStamp(int i) {
        this.pts = i;
    }
}

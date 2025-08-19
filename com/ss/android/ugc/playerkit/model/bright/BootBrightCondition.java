package com.ss.android.ugc.playerkit.model.bright;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes36.dex */
public class BootBrightCondition {

    @SerializedName("valueDiff")
    public float valueDiff;

    @SerializedName("start")
    public int start = Integer.MIN_VALUE;

    @SerializedName("end")
    public int end = UserPublishActiveness.INVALID_VALUE;

    public int getEnd() {
        return this.end;
    }

    public int getStart() {
        return this.start;
    }

    public float getValueDiff() {
        return this.valueDiff;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public void setValueDiff(float f) {
        this.valueDiff = f;
    }
}

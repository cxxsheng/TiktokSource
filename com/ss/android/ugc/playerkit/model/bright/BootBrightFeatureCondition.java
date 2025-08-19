package com.ss.android.ugc.playerkit.model.bright;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes36.dex */
public class BootBrightFeatureCondition {

    @SerializedName("name")
    public String name;

    @SerializedName("value")
    public String value;

    @SerializedName("start")
    public int start = Integer.MIN_VALUE;

    @SerializedName("end")
    public int end = UserPublishActiveness.INVALID_VALUE;

    public int getEnd() {
        return this.end;
    }

    public String getName() {
        return this.name;
    }

    public int getStart() {
        return this.start;
    }

    public String getValue() {
        return this.value;
    }

    public void setEnd(int i) {
        this.end = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setStart(int i) {
        this.start = i;
    }

    public void setValue(String str) {
        this.value = str;
    }
}

package com.ss.android.ugc.aweme.ml.ab;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.random.Random;

/* loaded from: classes36.dex */
public final class SmartSceneReportConfig {
    public Boolean enableUserInner;

    @SerializedName("scenes")
    public JsonObject scenes;

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("user_rate")
    public float userRate = 0.01f;

    @SerializedName("init_rate")
    public float initRate = 1.0f;

    @SerializedName("run_rate")
    public float runRate = 0.05f;

    public final boolean getEnable() {
        return this.enable;
    }

    public final float getInitRate() {
        return this.initRate;
    }

    public final float getRunRate() {
        return this.runRate;
    }

    public final JsonObject getScenes() {
        return this.scenes;
    }

    public final float getUserRate() {
        return this.userRate;
    }

    public String toString() {
        return super.toString();
    }

    public final boolean enableUser() {
        boolean z;
        Boolean bool = this.enableUserInner;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (this.enable && Random.Default.nextFloat() < this.userRate) {
            z = true;
        } else {
            z = false;
        }
        this.enableUserInner = Boolean.valueOf(z);
        return z;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setInitRate(float f) {
        this.initRate = f;
    }

    public final void setRunRate(float f) {
        this.runRate = f;
    }

    public final void setScenes(JsonObject jsonObject) {
        this.scenes = jsonObject;
    }

    public final void setUserRate(float f) {
        this.userRate = f;
    }
}

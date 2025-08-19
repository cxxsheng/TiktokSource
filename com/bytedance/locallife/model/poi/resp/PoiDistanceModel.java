package com.bytedance.locallife.model.poi.resp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class PoiDistanceModel implements Serializable {

    @SerializedName("distance")
    public final float distance;

    @SerializedName("navi_bar")
    public final float naviBar;

    @SerializedName("screen_height")
    public final float screenHeight;

    @SerializedName("screen_width")
    public final float screenWidth;

    @SerializedName("status_bar")
    public final float statusBar;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.statusBar), Float.valueOf(this.naviBar), Float.valueOf(this.screenWidth), Float.valueOf(this.screenHeight), Float.valueOf(this.distance)};
    }

    public final PoiDistanceModel copy(float f, float f2, float f3, float f4, float f5) {
        return new PoiDistanceModel(f, f2, f3, f4, f5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiDistanceModel) {
            return CheckNpe.checkEqual(((PoiDistanceModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiDistanceModel:%s,%s,%s,%s,%s", LIZ());
    }

    public final float getDistance() {
        return this.distance;
    }

    public final float getNaviBar() {
        return this.naviBar;
    }

    public final float getScreenHeight() {
        return this.screenHeight;
    }

    public final float getScreenWidth() {
        return this.screenWidth;
    }

    public final float getStatusBar() {
        return this.statusBar;
    }

    public PoiDistanceModel() {
        this(0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    public PoiDistanceModel(float f, float f2, float f3, float f4, float f5) {
        this.statusBar = f;
        this.naviBar = f2;
        this.screenWidth = f3;
        this.screenHeight = f4;
        this.distance = f5;
    }
}

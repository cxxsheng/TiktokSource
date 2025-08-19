package com.ss.android.ugc.aweme.basic.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2SwipeUpGestureConfig {

    @SerializedName("guide_tips")
    public final String guideTips;

    @SerializedName("show_delay_second")
    public final int showDelaySecond;

    @SerializedName("show_time_second")
    public final int showTimeSecond;

    @SerializedName("text_size")
    public final int tips_font_size;

    @SerializedName("type")
    public final int type;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.type), Integer.valueOf(this.showDelaySecond), Integer.valueOf(this.showTimeSecond), Integer.valueOf(this.tips_font_size), this.guideTips};
    }

    public final NearbyC2SwipeUpGestureConfig copy(int i, int i2, int i3, int i4, String guideTips) {
        Intrinsics.checkNotNullParameter(guideTips, "guideTips");
        return new NearbyC2SwipeUpGestureConfig(i, i2, i3, i4, guideTips);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NearbyC2SwipeUpGestureConfig) {
            return CheckNpe.checkEqual(((NearbyC2SwipeUpGestureConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("NearbyC2SwipeUpGestureConfig:%s,%s,%s,%s,%s", getObjects());
    }

    public final String getGuideTips() {
        return this.guideTips;
    }

    public final int getShowDelaySecond() {
        return this.showDelaySecond;
    }

    public final int getShowTimeSecond() {
        return this.showTimeSecond;
    }

    public final int getTips_font_size() {
        return this.tips_font_size;
    }

    public final int getType() {
        return this.type;
    }

    public NearbyC2SwipeUpGestureConfig() {
        this(0, 3, 5, 14, "上滑查看更多内容");
    }

    public NearbyC2SwipeUpGestureConfig(int i, int i2, int i3, int i4, String guideTips) {
        Intrinsics.checkNotNullParameter(guideTips, "guideTips");
        this.type = i;
        this.showDelaySecond = i2;
        this.showTimeSecond = i3;
        this.tips_font_size = i4;
        this.guideTips = guideTips;
    }
}

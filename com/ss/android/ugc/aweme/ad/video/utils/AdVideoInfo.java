package com.ss.android.ugc.aweme.ad.video.utils;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class AdVideoInfo {

    @SerializedName("all_video_duration_limit")
    public final float all_video_duration_limit;

    @SerializedName("request_time_out_limit")
    public final float request_time_out_limit;

    private Object[] getObjects() {
        return new Object[]{Float.valueOf(this.request_time_out_limit), Float.valueOf(this.all_video_duration_limit)};
    }

    public final AdVideoInfo copy(float f, float f2) {
        return new AdVideoInfo(f, f2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AdVideoInfo) {
            return CheckNpe.checkEqual(((AdVideoInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AdVideoInfo:%s,%s", getObjects());
    }

    public final float getAll_video_duration_limit() {
        return this.all_video_duration_limit;
    }

    public final float getRequest_time_out_limit() {
        return this.request_time_out_limit;
    }

    public AdVideoInfo() {
        this(1.5f, 120.0f);
    }

    public AdVideoInfo(float f, float f2) {
        this.request_time_out_limit = f;
        this.all_video_duration_limit = f2;
    }
}

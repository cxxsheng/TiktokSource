package com.bytedance.minigame.merge.app.minigame.business.social.center.festival;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpFloatBallConfig {

    @SerializedName("center_link")
    public final String centerLink;

    @SerializedName("center_type")
    public final String centerType;

    @SerializedName("end_time")
    public final long endTime;

    @SerializedName("icon_type")
    public final String iconType;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("float_ball_redisplay_config")
    public final int redisplayConfig;

    @SerializedName("start_time")
    public final long startTime;

    /* renamed from: switch, reason: not valid java name */
    @SerializedName("switch")
    public final int f21switch;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.startTime), Long.valueOf(this.endTime), Integer.valueOf(this.f21switch), this.centerType, this.centerLink, this.iconType, this.iconUrl, Integer.valueOf(this.redisplayConfig)};
    }

    public final BdpFloatBallConfig copy(long j, long j2, int i, String centerType, String centerLink, String iconType, String iconUrl, int i2) {
        Intrinsics.checkNotNullParameter(centerType, "centerType");
        Intrinsics.checkNotNullParameter(centerLink, "centerLink");
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        return new BdpFloatBallConfig(j, j2, i, centerType, centerLink, iconType, iconUrl, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpFloatBallConfig) {
            return CheckNpe.checkEqual(((BdpFloatBallConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpFloatBallConfig:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getCenterLink() {
        return this.centerLink;
    }

    public final String getCenterType() {
        return this.centerType;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getIconType() {
        return this.iconType;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final int getRedisplayConfig() {
        return this.redisplayConfig;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getSwitch() {
        return this.f21switch;
    }

    public BdpFloatBallConfig() {
        this(0L, 0L, 0, "", "", "", "", 0);
    }

    public BdpFloatBallConfig(long j, long j2, int i, String centerType, String centerLink, String iconType, String iconUrl, int i2) {
        Intrinsics.checkNotNullParameter(centerType, "centerType");
        Intrinsics.checkNotNullParameter(centerLink, "centerLink");
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.startTime = j;
        this.endTime = j2;
        this.f21switch = i;
        this.centerType = centerType;
        this.centerLink = centerLink;
        this.iconType = iconType;
        this.iconUrl = iconUrl;
        this.redisplayConfig = i2;
    }
}

package com.ss.android.ugc.aweme.shortvideo.edit;

import X.C765410TtY;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class OpenPlatformMicroAppExtraInfo implements Serializable {
    public static final C765410TtY Companion = new C765410TtY();

    @SerializedName("channel")
    public final String channel;

    @SerializedName("experiment_type")
    public final int experimentType;

    @SerializedName("from")
    public final String from;

    @SerializedName("hide_micro_app_anchor_entrance")
    public final boolean hideMicroAppAnchorEntrance;

    @SerializedName("mp_shoot_way")
    public final String mpShootWay;

    @SerializedName("source_app_id")
    public final String sourceAppId;

    private final boolean component3() {
        return this.hideMicroAppAnchorEntrance;
    }

    public final OpenPlatformMicroAppExtraInfo copy(String str, int i, boolean z, String str2, String str3, String mpShootWay) {
        Intrinsics.checkNotNullParameter(mpShootWay, "mpShootWay");
        return new OpenPlatformMicroAppExtraInfo(str, i, z, str2, str3, mpShootWay);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenPlatformMicroAppExtraInfo)) {
            return false;
        }
        OpenPlatformMicroAppExtraInfo openPlatformMicroAppExtraInfo = (OpenPlatformMicroAppExtraInfo) obj;
        return Intrinsics.areEqual(this.sourceAppId, openPlatformMicroAppExtraInfo.sourceAppId) && this.experimentType == openPlatformMicroAppExtraInfo.experimentType && this.hideMicroAppAnchorEntrance == openPlatformMicroAppExtraInfo.hideMicroAppAnchorEntrance && Intrinsics.areEqual(this.channel, openPlatformMicroAppExtraInfo.channel) && Intrinsics.areEqual(this.from, openPlatformMicroAppExtraInfo.from) && Intrinsics.areEqual(this.mpShootWay, openPlatformMicroAppExtraInfo.mpShootWay);
    }

    public int hashCode() {
        String str = this.sourceAppId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.experimentType) * 31) + (this.hideMicroAppAnchorEntrance ? 1231 : 1237)) * 31;
        String str2 = this.channel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.from;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.mpShootWay.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenPlatformMicroAppExtraInfo(sourceAppId=");
        sb.append(this.sourceAppId);
        sb.append(", experimentType=");
        sb.append(this.experimentType);
        sb.append(", hideMicroAppAnchorEntrance=");
        sb.append(this.hideMicroAppAnchorEntrance);
        sb.append(", channel=");
        sb.append(this.channel);
        sb.append(", from=");
        sb.append(this.from);
        sb.append(", mpShootWay=");
        sb.append(this.mpShootWay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getChannel() {
        return this.channel;
    }

    public final int getExperimentType() {
        return this.experimentType;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getMpShootWay() {
        return this.mpShootWay;
    }

    public final String getSourceAppId() {
        return this.sourceAppId;
    }

    public final boolean getHideMicroAppAnchorEntrance(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return false;
        }
        return this.hideMicroAppAnchorEntrance;
    }

    public OpenPlatformMicroAppExtraInfo(String str, int i, boolean z, String str2, String str3, String mpShootWay) {
        Intrinsics.checkNotNullParameter(mpShootWay, "mpShootWay");
        this.sourceAppId = str;
        this.experimentType = i;
        this.hideMicroAppAnchorEntrance = z;
        this.channel = str2;
        this.from = str3;
        this.mpShootWay = mpShootWay;
    }
}

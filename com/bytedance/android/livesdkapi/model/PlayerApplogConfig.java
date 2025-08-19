package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayerApplogConfig {

    @SerializedName("anchor_monitor_log_use_app_log")
    public final boolean anchorLogUseAppLog;

    @SerializedName("audience_monitor_log_use_app_log")
    public final boolean audienceLogUseAppLog;

    @SerializedName("audience_player_internal_use_app_log")
    public boolean audiencePlayerInternalUseAppLog;

    @SerializedName("audience_player_internal_use_app_log_event_mask")
    public long audiencePlayerInternalUseAppLogEventMask;

    @SerializedName("extra_live_player_params_white_list")
    public ArrayList<String> extraLivePlayerParamsWhiteList;

    @SerializedName("player_log_package_info_opt")
    public boolean playerLogPackageInfoOpt;

    @SerializedName("player_log_use_host_app_log")
    public final boolean playerLogUseHostAppLog;

    @SerializedName("stream_log_use_host_app_log")
    public final boolean streamLogUseHostAppLog;

    public final boolean getAnchorLogUseAppLog() {
        return this.anchorLogUseAppLog;
    }

    public final boolean getAudienceLogUseAppLog() {
        return this.audienceLogUseAppLog;
    }

    public final boolean getAudiencePlayerInternalUseAppLog() {
        return this.audiencePlayerInternalUseAppLog;
    }

    public final long getAudiencePlayerInternalUseAppLogEventMask() {
        return this.audiencePlayerInternalUseAppLogEventMask;
    }

    public final ArrayList<String> getExtraLivePlayerParamsWhiteList() {
        return this.extraLivePlayerParamsWhiteList;
    }

    public final boolean getPlayerLogPackageInfoOpt() {
        return this.playerLogPackageInfoOpt;
    }

    public final boolean getPlayerLogUseHostAppLog() {
        return this.playerLogUseHostAppLog;
    }

    public final boolean getStreamLogUseHostAppLog() {
        return this.streamLogUseHostAppLog;
    }

    public PlayerApplogConfig() {
        this(false, false, false, 0L, false, false, false, new ArrayList());
    }

    public final void setAudiencePlayerInternalUseAppLog(boolean z) {
        this.audiencePlayerInternalUseAppLog = z;
    }

    public final void setAudiencePlayerInternalUseAppLogEventMask(long j) {
        this.audiencePlayerInternalUseAppLogEventMask = j;
    }

    public final void setPlayerLogPackageInfoOpt(boolean z) {
        this.playerLogPackageInfoOpt = z;
    }

    public final void setExtraLivePlayerParamsWhiteList(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.extraLivePlayerParamsWhiteList = arrayList;
    }

    public PlayerApplogConfig(boolean z, boolean z2, boolean z3, long j, boolean z4, boolean z5, boolean z6, ArrayList<String> extraLivePlayerParamsWhiteList) {
        Intrinsics.checkNotNullParameter(extraLivePlayerParamsWhiteList, "extraLivePlayerParamsWhiteList");
        this.anchorLogUseAppLog = z;
        this.audienceLogUseAppLog = z2;
        this.audiencePlayerInternalUseAppLog = z3;
        this.audiencePlayerInternalUseAppLogEventMask = j;
        this.streamLogUseHostAppLog = z4;
        this.playerLogUseHostAppLog = z5;
        this.playerLogPackageInfoOpt = z6;
        this.extraLivePlayerParamsWhiteList = extraLivePlayerParamsWhiteList;
    }
}

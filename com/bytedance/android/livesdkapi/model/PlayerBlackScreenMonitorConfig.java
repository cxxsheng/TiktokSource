package com.bytedance.android.livesdkapi.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes16.dex */
public final class PlayerBlackScreenMonitorConfig {

    @SerializedName("black_screen_keep_alive_interval_secs")
    public final long blackScreenKeepAliveInterval;

    @SerializedName("black_screen_max_keep_alive_detect_count")
    public final long blackScreenMaxKeepAliveDetectCount;

    @SerializedName("black_screen_normal_release_check_time_millis")
    public final int blackScreenNormalReleaseCheckTime;

    @SerializedName("check_before_stop_or_release")
    public final boolean checkBeforeStopOrRelease;

    @SerializedName("check_in_stop_or_release")
    public final boolean checkInStopOrRelease;

    @SerializedName("checked_on_scene_changed")
    public final boolean checkedOnSceneChange;

    @SerializedName("no_first_frame_check_threshold")
    public final long noFirstFrameCheckThreshold;

    @SerializedName("skip_check_white_list")
    public final List<String> skipCheckWhiteList;

    public final long getBlackScreenKeepAliveInterval() {
        return this.blackScreenKeepAliveInterval;
    }

    public final long getBlackScreenMaxKeepAliveDetectCount() {
        return this.blackScreenMaxKeepAliveDetectCount;
    }

    public final int getBlackScreenNormalReleaseCheckTime() {
        return this.blackScreenNormalReleaseCheckTime;
    }

    public final boolean getCheckBeforeStopOrRelease() {
        return this.checkBeforeStopOrRelease;
    }

    public final boolean getCheckInStopOrRelease() {
        return this.checkInStopOrRelease;
    }

    public final boolean getCheckedOnSceneChange() {
        return this.checkedOnSceneChange;
    }

    public final long getNoFirstFrameCheckThreshold() {
        return this.noFirstFrameCheckThreshold;
    }

    public final List<String> getSkipCheckWhiteList() {
        return this.skipCheckWhiteList;
    }

    public PlayerBlackScreenMonitorConfig() {
        this(1000, 5L, 60L);
    }

    public PlayerBlackScreenMonitorConfig(int i, long j, long j2) {
        this.blackScreenNormalReleaseCheckTime = i;
        this.blackScreenKeepAliveInterval = j;
        this.blackScreenMaxKeepAliveDetectCount = j2;
        this.checkInStopOrRelease = true;
        this.noFirstFrameCheckThreshold = 1000L;
        this.checkedOnSceneChange = true;
        this.skipCheckWhiteList = new ArrayList();
    }
}

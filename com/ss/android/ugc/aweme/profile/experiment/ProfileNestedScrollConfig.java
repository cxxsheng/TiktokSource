package com.ss.android.ugc.aweme.profile.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes47.dex */
public final class ProfileNestedScrollConfig {

    @SerializedName("nested_scroll_layout_enabled")
    public boolean enabled;

    @SerializedName("nested_scroll_recovery_anim_opt")
    public boolean recoveryAnimationOpt;

    @SerializedName("nested_scroll_pulldown_max_ms")
    public final int pullDownMaxMs = 600;

    @SerializedName("nested_scroll_recovery_max_ms")
    public final int recoveryMaxMs = CameraPositionSearchWaitTime.DEFAULT;

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final int getPullDownMaxMs() {
        return this.pullDownMaxMs;
    }

    public final boolean getRecoveryAnimationOpt() {
        return this.recoveryAnimationOpt;
    }

    public final int getRecoveryMaxMs() {
        return this.recoveryMaxMs;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setRecoveryAnimationOpt(boolean z) {
        this.recoveryAnimationOpt = z;
    }
}

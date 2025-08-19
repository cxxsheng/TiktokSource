package com.ss.android.ugc.aweme.ml.impl.profile;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* loaded from: classes36.dex */
public final class SmartFollowRedDotConfig extends SmartSceneConfig {

    @SerializedName("click_time_delay")
    public long clickTimeDelay;

    @SerializedName("notify_delay")
    public int notifyDelay;

    @SerializedName("notify_limit")
    public long notifyLimit;

    @SerializedName("triggers")
    public List<String> triggers;

    public final long getClickTimeDelay() {
        return this.clickTimeDelay;
    }

    public final int getNotifyDelay() {
        return this.notifyDelay;
    }

    public final long getNotifyLimit() {
        return this.notifyLimit;
    }

    public final List<String> getTriggers() {
        return this.triggers;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig
    public String toString() {
        return super.toString();
    }

    public SmartFollowRedDotConfig() {
        setScene("smart_follow_tab_red_dot_show");
        this.outType = "regression";
        this.threshold = 1.0f;
        this.notifyDelay = LivePhotoEditExperiments.DEFAULT;
        this.clickTimeDelay = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.notifyLimit = 1800000L;
    }

    public final void setClickTimeDelay(long j) {
        this.clickTimeDelay = j;
    }

    public final void setNotifyDelay(int i) {
        this.notifyDelay = i;
    }

    public final void setNotifyLimit(long j) {
        this.notifyLimit = j;
    }

    public final void setTriggers(List<String> list) {
        this.triggers = list;
    }
}

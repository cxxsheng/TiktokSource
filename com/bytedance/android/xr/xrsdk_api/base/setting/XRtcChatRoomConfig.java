package com.bytedance.android.xr.xrsdk_api.base.setting;

import X.AnonymousClass0331;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class XRtcChatRoomConfig {
    public static final AnonymousClass0331 Companion = new Object() { // from class: X.0331
    };

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("enable_float_window")
    public int enableFloatWindow = 1;

    @SerializedName("on_the_call_polling_pull_interval")
    public long onTheCallPollingPullInterval = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("enable_float_window_mininmal_threshold")
    public float chatRoomFloatWindowScoreThreshold = 7.0f;

    @SerializedName("default_session_sub_title")
    public String defaultSessionSubTitle = "";

    @SerializedName("fetch_chat_room_interval")
    public long fetchChatRoomInterval = 60000;

    public final float getChatRoomFloatWindowScoreThreshold() {
        return this.chatRoomFloatWindowScoreThreshold;
    }

    public final String getDefaultSessionSubTitle() {
        return this.defaultSessionSubTitle;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getEnableFloatWindow() {
        return this.enableFloatWindow;
    }

    public final long getFetchChatRoomInterval() {
        return this.fetchChatRoomInterval;
    }

    public final long getOnTheCallPollingPullInterval() {
        return this.onTheCallPollingPullInterval;
    }

    public final boolean isFloatWindowEnableBySetting() {
        if (this.enableFloatWindow == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRtcChatRoomConfig{EnableFloatWindow=");
        sb.append(this.enableFloatWindow);
        sb.append(", onTheCallPollingPullInterval=");
        sb.append(this.onTheCallPollingPullInterval);
        sb.append(", chatRoomFloatWindowScoreThreshold=");
        sb.append(this.chatRoomFloatWindowScoreThreshold);
        return StringBuilderCache.release(sb);
    }

    public final void setChatRoomFloatWindowScoreThreshold(float f) {
        this.chatRoomFloatWindowScoreThreshold = f;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableFloatWindow(int i) {
        this.enableFloatWindow = i;
    }

    public final void setFetchChatRoomInterval(long j) {
        this.fetchChatRoomInterval = j;
    }

    public final void setOnTheCallPollingPullInterval(long j) {
        this.onTheCallPollingPullInterval = j;
    }

    public final void setDefaultSessionSubTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.defaultSessionSubTitle = str;
    }
}

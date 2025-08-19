package com.ss.android.ugc.aweme.im.group.api.exp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ThreadDisplayConfig implements Serializable {

    @SerializedName("auto_open_keyboard")
    public final Boolean autoOpenKeyBoard;

    @SerializedName("bubble_ui_opt")
    public final Boolean bubbleUIOpt;

    @SerializedName("bubble_unified")
    public final Boolean bubbleUnified;

    @SerializedName("display_name")
    public final String displayName;

    @SerializedName("display_root_msg_avatar")
    public final Boolean displayRootMsgAvatar;

    @SerializedName("entrance_guide")
    public final Boolean entranceGuide;

    @SerializedName("msg_elv_config")
    public final ThreadMsgElvConfig msgElvConfig;

    @SerializedName("show_thread_count")
    public final Boolean showThreadCount;

    @SerializedName("user_subscribe")
    public final Boolean userSubscribe;

    public final ThreadDisplayConfig copy(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, ThreadMsgElvConfig threadMsgElvConfig) {
        return new ThreadDisplayConfig(str, bool, bool2, bool3, bool4, bool5, bool6, bool7, threadMsgElvConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThreadDisplayConfig)) {
            return false;
        }
        ThreadDisplayConfig threadDisplayConfig = (ThreadDisplayConfig) obj;
        return Intrinsics.areEqual(this.displayName, threadDisplayConfig.displayName) && Intrinsics.areEqual(this.entranceGuide, threadDisplayConfig.entranceGuide) && Intrinsics.areEqual(this.autoOpenKeyBoard, threadDisplayConfig.autoOpenKeyBoard) && Intrinsics.areEqual(this.bubbleUnified, threadDisplayConfig.bubbleUnified) && Intrinsics.areEqual(this.bubbleUIOpt, threadDisplayConfig.bubbleUIOpt) && Intrinsics.areEqual(this.showThreadCount, threadDisplayConfig.showThreadCount) && Intrinsics.areEqual(this.displayRootMsgAvatar, threadDisplayConfig.displayRootMsgAvatar) && Intrinsics.areEqual(this.userSubscribe, threadDisplayConfig.userSubscribe) && Intrinsics.areEqual(this.msgElvConfig, threadDisplayConfig.msgElvConfig);
    }

    public int hashCode() {
        String str = this.displayName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.entranceGuide;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.autoOpenKeyBoard;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.bubbleUnified;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.bubbleUIOpt;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.showThreadCount;
        int iHashCode6 = (iHashCode5 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.displayRootMsgAvatar;
        int iHashCode7 = (iHashCode6 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.userSubscribe;
        int iHashCode8 = (iHashCode7 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        ThreadMsgElvConfig threadMsgElvConfig = this.msgElvConfig;
        return iHashCode8 + (threadMsgElvConfig != null ? threadMsgElvConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadDisplayConfig(displayName=");
        sb.append(this.displayName);
        sb.append(", entranceGuide=");
        sb.append(this.entranceGuide);
        sb.append(", autoOpenKeyBoard=");
        sb.append(this.autoOpenKeyBoard);
        sb.append(", bubbleUnified=");
        sb.append(this.bubbleUnified);
        sb.append(", bubbleUIOpt=");
        sb.append(this.bubbleUIOpt);
        sb.append(", showThreadCount=");
        sb.append(this.showThreadCount);
        sb.append(", displayRootMsgAvatar=");
        sb.append(this.displayRootMsgAvatar);
        sb.append(", userSubscribe=");
        sb.append(this.userSubscribe);
        sb.append(", msgElvConfig=");
        sb.append(this.msgElvConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getAutoOpenKeyBoard() {
        return this.autoOpenKeyBoard;
    }

    public final Boolean getBubbleUIOpt() {
        return this.bubbleUIOpt;
    }

    public final Boolean getBubbleUnified() {
        return this.bubbleUnified;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Boolean getDisplayRootMsgAvatar() {
        return this.displayRootMsgAvatar;
    }

    public final Boolean getEntranceGuide() {
        return this.entranceGuide;
    }

    public final ThreadMsgElvConfig getMsgElvConfig() {
        return this.msgElvConfig;
    }

    public final Boolean getShowThreadCount() {
        return this.showThreadCount;
    }

    public final Boolean getUserSubscribe() {
        return this.userSubscribe;
    }

    public ThreadDisplayConfig() {
        this(null, null, null, null, null, Boolean.FALSE, null, null, null);
    }

    public ThreadDisplayConfig(String str, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, ThreadMsgElvConfig threadMsgElvConfig) {
        this.displayName = str;
        this.entranceGuide = bool;
        this.autoOpenKeyBoard = bool2;
        this.bubbleUnified = bool3;
        this.bubbleUIOpt = bool4;
        this.showThreadCount = bool5;
        this.displayRootMsgAvatar = bool6;
        this.userSubscribe = bool7;
        this.msgElvConfig = threadMsgElvConfig;
    }
}

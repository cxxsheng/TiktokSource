package com.ss.android.ugc.aweme.shortvideo.videosync.data.model;

import X.C747720TEp;
import X.C747820TEz;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncV1V2Mutex;
import com.ss.ttm.player.MediaPlayer;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoSyncData implements Serializable {
    public static final C747820TEz Companion = new Object() { // from class: X.0TEz
    };

    @SerializedName("enable_new_video_sync")
    public final boolean enableNewVideoSync;

    @SerializedName("limit_app_groups")
    public final List<C747720TEp> limitAppGroups;

    @SerializedName("old_version_keys_need_remove")
    public final List<String> oldVersionKeysNeedRemove;

    @SerializedName("remember_choice")
    public final boolean rememberChoice;

    @SerializedName("sync_auth_text")
    public final String syncAuthText;

    @SerializedName("sync_auth_title")
    public final String syncAuthTitle;

    @SerializedName("sync_hint_text")
    public final String syncHintText;

    @SerializedName("sync_auth_text_alignment")
    public final String textAlignment;

    @SerializedName("tip_message")
    public final String tipMessage;

    public VideoSyncData() {
        this(false, null, null, null, false, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
    }

    public final VideoSyncData copy(boolean z, List<C747720TEp> list, String str, List<String> list2, boolean z2, String str2, String str3, String str4, String str5) {
        return new VideoSyncData(z, list, str, list2, z2, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSyncData)) {
            return false;
        }
        VideoSyncData videoSyncData = (VideoSyncData) obj;
        return this.enableNewVideoSync == videoSyncData.enableNewVideoSync && Intrinsics.areEqual(this.limitAppGroups, videoSyncData.limitAppGroups) && Intrinsics.areEqual(this.tipMessage, videoSyncData.tipMessage) && Intrinsics.areEqual(this.oldVersionKeysNeedRemove, videoSyncData.oldVersionKeysNeedRemove) && this.rememberChoice == videoSyncData.rememberChoice && Intrinsics.areEqual(this.syncHintText, videoSyncData.syncHintText) && Intrinsics.areEqual(this.syncAuthText, videoSyncData.syncAuthText) && Intrinsics.areEqual(this.syncAuthTitle, videoSyncData.syncAuthTitle) && Intrinsics.areEqual(this.textAlignment, videoSyncData.textAlignment);
    }

    public int hashCode() {
        int i = (this.enableNewVideoSync ? 1231 : 1237) * 31;
        List<C747720TEp> list = this.limitAppGroups;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.tipMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.oldVersionKeysNeedRemove;
        int iHashCode3 = (((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.rememberChoice ? 1231 : 1237)) * 31;
        String str2 = this.syncHintText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.syncAuthText;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.syncAuthTitle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.textAlignment;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSyncData(enableNewVideoSync=");
        sb.append(this.enableNewVideoSync);
        sb.append(", limitAppGroups=");
        sb.append(this.limitAppGroups);
        sb.append(", tipMessage=");
        sb.append(this.tipMessage);
        sb.append(", oldVersionKeysNeedRemove=");
        sb.append(this.oldVersionKeysNeedRemove);
        sb.append(", rememberChoice=");
        sb.append(this.rememberChoice);
        sb.append(", syncHintText=");
        sb.append(this.syncHintText);
        sb.append(", syncAuthText=");
        sb.append(this.syncAuthText);
        sb.append(", syncAuthTitle=");
        sb.append(this.syncAuthTitle);
        sb.append(", textAlignment=");
        sb.append(this.textAlignment);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnableNewVideoSync() {
        return this.enableNewVideoSync;
    }

    public final List<C747720TEp> getLimitAppGroups() {
        return this.limitAppGroups;
    }

    public final List<String> getOldVersionKeysNeedRemove() {
        return this.oldVersionKeysNeedRemove;
    }

    public final boolean getRememberChoice() {
        return this.rememberChoice;
    }

    public final String getSyncAuthText() {
        return this.syncAuthText;
    }

    public final String getSyncAuthTitle() {
        return this.syncAuthTitle;
    }

    public final String getSyncHintText() {
        return this.syncHintText;
    }

    public final String getTextAlignment() {
        return this.textAlignment;
    }

    public final String getTipMessage() {
        return this.tipMessage;
    }

    public VideoSyncData(boolean z, List<C747720TEp> list, String str, List<String> list2, boolean z2, String str2, String str3, String str4, String str5) {
        this.enableNewVideoSync = z;
        this.limitAppGroups = list;
        this.tipMessage = str;
        this.oldVersionKeysNeedRemove = list2;
        this.rememberChoice = z2;
        this.syncHintText = str2;
        this.syncAuthText = str3;
        this.syncAuthTitle = str4;
        this.textAlignment = str5;
    }

    public VideoSyncData(boolean z, List list, String str, List list2, boolean z2, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? ((Boolean) VideoSyncV1V2Mutex.LIZ.getValue()).booleanValue() : z, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) == 0 ? str5 : null);
    }
}

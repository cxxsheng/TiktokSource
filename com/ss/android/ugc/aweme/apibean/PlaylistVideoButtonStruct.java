package com.ss.android.ugc.aweme.apibean;

import X.C2190771Ahs;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlaylistVideoButtonStruct implements Serializable {
    public static final C2190771Ahs Companion = new Object() { // from class: X.1Ahs
    };

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public String reason;

    @SerializedName("playlist_video_button_switch")
    public int status;

    public final PlaylistVideoButtonStruct copy(int i, String str) {
        return new PlaylistVideoButtonStruct(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaylistVideoButtonStruct)) {
            return false;
        }
        PlaylistVideoButtonStruct playlistVideoButtonStruct = (PlaylistVideoButtonStruct) obj;
        return this.status == playlistVideoButtonStruct.status && Intrinsics.areEqual(this.reason, playlistVideoButtonStruct.reason);
    }

    public int hashCode() {
        int i = this.status * 31;
        String str = this.reason;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaylistVideoButtonStruct(status=");
        sb.append(this.status);
        sb.append(", reason=");
        sb.append(this.reason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getReason() {
        return this.reason;
    }

    public final int getStatus() {
        return this.status;
    }

    public PlaylistVideoButtonStruct() {
        this(2, null);
    }

    public final boolean couldShow() {
        if (this.status != 0) {
            return true;
        }
        return false;
    }

    public final boolean isDisable() {
        if (this.status == 1) {
            return true;
        }
        return false;
    }

    public final void setReason(String str) {
        this.reason = str;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public PlaylistVideoButtonStruct(int i, String str) {
        this.status = i;
        this.reason = str;
    }
}

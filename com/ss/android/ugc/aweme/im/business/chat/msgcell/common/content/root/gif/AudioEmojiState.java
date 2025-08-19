package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioEmojiContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AudioEmojiState extends C05I4 {
    public final AudioEmojiContent audioEmojiContent;
    public final boolean isAudioEmoji;
    public final boolean isSender;
    public final SessionInfo mSessionInfo;
    public final Message message;
    public final Function3<Boolean, String, Integer, Unit> playCallback;
    public final String playUUid;
    public final Function1<ChatRoomState, Unit> roomStateChangedCallback;
    public final boolean show;
    public final Integer wallpaperRes;
    public final Integer wallpaperResDefault;

    public final AudioEmojiState copy(boolean z, boolean z2, boolean z3, String str, Message message, SessionInfo sessionInfo, AudioEmojiContent audioEmojiContent, Integer num, Integer num2, Function3<? super Boolean, ? super String, ? super Integer, Unit> function3, Function1<? super ChatRoomState, Unit> function1) {
        return new AudioEmojiState(z, z2, z3, str, message, sessionInfo, audioEmojiContent, num, num2, function3, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioEmojiState)) {
            return false;
        }
        AudioEmojiState audioEmojiState = (AudioEmojiState) obj;
        return this.isSender == audioEmojiState.isSender && this.show == audioEmojiState.show && this.isAudioEmoji == audioEmojiState.isAudioEmoji && Intrinsics.areEqual(this.playUUid, audioEmojiState.playUUid) && Intrinsics.areEqual(this.message, audioEmojiState.message) && Intrinsics.areEqual(this.mSessionInfo, audioEmojiState.mSessionInfo) && Intrinsics.areEqual(this.audioEmojiContent, audioEmojiState.audioEmojiContent) && Intrinsics.areEqual(this.wallpaperRes, audioEmojiState.wallpaperRes) && Intrinsics.areEqual(this.wallpaperResDefault, audioEmojiState.wallpaperResDefault) && Intrinsics.areEqual(this.playCallback, audioEmojiState.playCallback) && Intrinsics.areEqual(this.roomStateChangedCallback, audioEmojiState.roomStateChangedCallback);
    }

    public int hashCode() {
        int i = (((((this.isSender ? 1231 : 1237) * 31) + (this.show ? 1231 : 1237)) * 31) + (this.isAudioEmoji ? 1231 : 1237)) * 31;
        String str = this.playUUid;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        SessionInfo sessionInfo = this.mSessionInfo;
        int iHashCode3 = (iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        AudioEmojiContent audioEmojiContent = this.audioEmojiContent;
        int iHashCode4 = (iHashCode3 + (audioEmojiContent == null ? 0 : audioEmojiContent.hashCode())) * 31;
        Integer num = this.wallpaperRes;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.wallpaperResDefault;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Function3<Boolean, String, Integer, Unit> function3 = this.playCallback;
        int iHashCode7 = (iHashCode6 + (function3 == null ? 0 : function3.hashCode())) * 31;
        Function1<ChatRoomState, Unit> function1 = this.roomStateChangedCallback;
        return iHashCode7 + (function1 != null ? function1.hashCode() : 0);
    }

    public String toString() {
        return "AudioEmojiState(isSender=" + this.isSender + ", show=" + this.show + ", isAudioEmoji=" + this.isAudioEmoji + ", playUUid=" + this.playUUid + ", message=" + this.message + ", mSessionInfo=" + this.mSessionInfo + ", audioEmojiContent=" + this.audioEmojiContent + ", wallpaperRes=" + this.wallpaperRes + ", wallpaperResDefault=" + this.wallpaperResDefault + ", playCallback=" + this.playCallback + ", roomStateChangedCallback=" + this.roomStateChangedCallback + ')';
    }

    public final AudioEmojiContent getAudioEmojiContent() {
        return this.audioEmojiContent;
    }

    public final SessionInfo getMSessionInfo() {
        return this.mSessionInfo;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final Function3<Boolean, String, Integer, Unit> getPlayCallback() {
        return this.playCallback;
    }

    public final String getPlayUUid() {
        return this.playUUid;
    }

    public final Function1<ChatRoomState, Unit> getRoomStateChangedCallback() {
        return this.roomStateChangedCallback;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final Integer getWallpaperRes() {
        return this.wallpaperRes;
    }

    public final Integer getWallpaperResDefault() {
        return this.wallpaperResDefault;
    }

    public final boolean isAudioEmoji() {
        return this.isAudioEmoji;
    }

    public final boolean isSender() {
        return this.isSender;
    }

    public AudioEmojiState() {
        this(false, false, false, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AudioEmojiState(boolean z, boolean z2, boolean z3, String str, Message message, SessionInfo sessionInfo, AudioEmojiContent audioEmojiContent, Integer num, Integer num2, Function3<? super Boolean, ? super String, ? super Integer, Unit> function3, Function1<? super ChatRoomState, Unit> function1) {
        this.isSender = z;
        this.show = z2;
        this.isAudioEmoji = z3;
        this.playUUid = str;
        this.message = message;
        this.mSessionInfo = sessionInfo;
        this.audioEmojiContent = audioEmojiContent;
        this.wallpaperRes = num;
        this.wallpaperResDefault = num2;
        this.playCallback = function3;
        this.roomStateChangedCallback = function1;
    }
}

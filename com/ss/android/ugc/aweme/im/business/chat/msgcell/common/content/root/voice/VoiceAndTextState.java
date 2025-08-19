package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.voice;

import X.C05I4;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class VoiceAndTextState extends C05I4 {
    public final AudioContent content;
    public final Boolean isSelf;
    public final Integer lineColor;
    public final Message msg;
    public final Function1<Boolean, Unit> notifyVisibleCallback;
    public final Integer pauseIcon;
    public final Integer playIcon;
    public final Boolean showMsgBubble;
    public final Function1<View, Unit> textClickSelectAllListener;
    public final Integer textColor;
    public final Boolean textHide;
    public final SessionInfo voiceSessionInfo;
    public final String voiceTimeText;
    public final int voiceWaveSize;

    public final VoiceAndTextState copy(Message message, SessionInfo sessionInfo, AudioContent audioContent, Boolean bool, Boolean bool2, Integer num, Integer num2, int i, String str, Integer num3, Integer num4, Boolean bool3, Function1<? super Boolean, Unit> function1, Function1<? super View, Unit> function12) {
        return new VoiceAndTextState(message, sessionInfo, audioContent, bool, bool2, num, num2, i, str, num3, num4, bool3, function1, function12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceAndTextState)) {
            return false;
        }
        VoiceAndTextState voiceAndTextState = (VoiceAndTextState) obj;
        return Intrinsics.areEqual(this.msg, voiceAndTextState.msg) && Intrinsics.areEqual(this.voiceSessionInfo, voiceAndTextState.voiceSessionInfo) && Intrinsics.areEqual(this.content, voiceAndTextState.content) && Intrinsics.areEqual(this.isSelf, voiceAndTextState.isSelf) && Intrinsics.areEqual(this.textHide, voiceAndTextState.textHide) && Intrinsics.areEqual(this.playIcon, voiceAndTextState.playIcon) && Intrinsics.areEqual(this.pauseIcon, voiceAndTextState.pauseIcon) && this.voiceWaveSize == voiceAndTextState.voiceWaveSize && Intrinsics.areEqual(this.voiceTimeText, voiceAndTextState.voiceTimeText) && Intrinsics.areEqual(this.textColor, voiceAndTextState.textColor) && Intrinsics.areEqual(this.lineColor, voiceAndTextState.lineColor) && Intrinsics.areEqual(this.showMsgBubble, voiceAndTextState.showMsgBubble) && Intrinsics.areEqual(this.notifyVisibleCallback, voiceAndTextState.notifyVisibleCallback) && Intrinsics.areEqual(this.textClickSelectAllListener, voiceAndTextState.textClickSelectAllListener);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        SessionInfo sessionInfo = this.voiceSessionInfo;
        int iHashCode2 = (iHashCode + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31;
        AudioContent audioContent = this.content;
        int iHashCode3 = (iHashCode2 + (audioContent == null ? 0 : audioContent.hashCode())) * 31;
        Boolean bool = this.isSelf;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.textHide;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.playIcon;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.pauseIcon;
        int iHashCode7 = (((iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.voiceWaveSize) * 31;
        String str = this.voiceTimeText;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.textColor;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.lineColor;
        int iHashCode10 = (iHashCode9 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool3 = this.showMsgBubble;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Function1<Boolean, Unit> function1 = this.notifyVisibleCallback;
        int iHashCode12 = (iHashCode11 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<View, Unit> function12 = this.textClickSelectAllListener;
        return iHashCode12 + (function12 != null ? function12.hashCode() : 0);
    }

    public String toString() {
        return "VoiceAndTextState(msg=" + this.msg + ", voiceSessionInfo=" + this.voiceSessionInfo + ", content=" + this.content + ", isSelf=" + this.isSelf + ", textHide=" + this.textHide + ", playIcon=" + this.playIcon + ", pauseIcon=" + this.pauseIcon + ", voiceWaveSize=" + this.voiceWaveSize + ", voiceTimeText=" + this.voiceTimeText + ", textColor=" + this.textColor + ", lineColor=" + this.lineColor + ", showMsgBubble=" + this.showMsgBubble + ", notifyVisibleCallback=" + this.notifyVisibleCallback + ", textClickSelectAllListener=" + this.textClickSelectAllListener + ')';
    }

    public final AudioContent getContent() {
        return this.content;
    }

    public final Integer getLineColor() {
        return this.lineColor;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final Function1<Boolean, Unit> getNotifyVisibleCallback() {
        return this.notifyVisibleCallback;
    }

    public final Integer getPauseIcon() {
        return this.pauseIcon;
    }

    public final Integer getPlayIcon() {
        return this.playIcon;
    }

    public final Boolean getShowMsgBubble() {
        return this.showMsgBubble;
    }

    public final Function1<View, Unit> getTextClickSelectAllListener() {
        return this.textClickSelectAllListener;
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public final Boolean getTextHide() {
        return this.textHide;
    }

    public final SessionInfo getVoiceSessionInfo() {
        return this.voiceSessionInfo;
    }

    public final String getVoiceTimeText() {
        return this.voiceTimeText;
    }

    public final int getVoiceWaveSize() {
        return this.voiceWaveSize;
    }

    public final Boolean isSelf() {
        return this.isSelf;
    }

    public VoiceAndTextState() {
        this(null, null, null, null, null, null, null, UserPublishActiveness.INVALID_VALUE, null, null, null, Boolean.FALSE, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VoiceAndTextState(Message message, SessionInfo sessionInfo, AudioContent audioContent, Boolean bool, Boolean bool2, Integer num, Integer num2, int i, String str, Integer num3, Integer num4, Boolean bool3, Function1<? super Boolean, Unit> function1, Function1<? super View, Unit> function12) {
        this.msg = message;
        this.voiceSessionInfo = sessionInfo;
        this.content = audioContent;
        this.isSelf = bool;
        this.textHide = bool2;
        this.playIcon = num;
        this.pauseIcon = num2;
        this.voiceWaveSize = i;
        this.voiceTimeText = str;
        this.textColor = num3;
        this.lineColor = num4;
        this.showMsgBubble = bool3;
        this.notifyVisibleCallback = function1;
        this.textClickSelectAllListener = function12;
    }
}

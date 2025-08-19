package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AIPlogState extends C05I4 {
    public final AIPlogMsgContent content;
    public final Function0<Unit> contentUpdateCallBack;
    public final Function0<Unit> finishCallCallback;
    public final Function0<Unit> interruptCallCallback;
    public final boolean isChatRoomStateNormal;
    public final boolean isLastMessage;
    public final boolean isSelfMessage;
    public final Message msg;
    public final SessionInfo sessionInfo;
    public final Integer textColor;
    public final Function0<Unit> typeWriterFinishCallback;

    public final AIPlogState copy(Message message, AIPlogMsgContent aIPlogMsgContent, boolean z, boolean z2, SessionInfo sessionInfo, boolean z3, Integer num, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
        return new AIPlogState(message, aIPlogMsgContent, z, z2, sessionInfo, z3, num, function0, function02, function03, function04);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIPlogState)) {
            return false;
        }
        AIPlogState aIPlogState = (AIPlogState) obj;
        return Intrinsics.areEqual(this.msg, aIPlogState.msg) && Intrinsics.areEqual(this.content, aIPlogState.content) && this.isSelfMessage == aIPlogState.isSelfMessage && this.isLastMessage == aIPlogState.isLastMessage && Intrinsics.areEqual(this.sessionInfo, aIPlogState.sessionInfo) && this.isChatRoomStateNormal == aIPlogState.isChatRoomStateNormal && Intrinsics.areEqual(this.textColor, aIPlogState.textColor) && Intrinsics.areEqual(this.contentUpdateCallBack, aIPlogState.contentUpdateCallBack) && Intrinsics.areEqual(this.finishCallCallback, aIPlogState.finishCallCallback) && Intrinsics.areEqual(this.interruptCallCallback, aIPlogState.interruptCallCallback) && Intrinsics.areEqual(this.typeWriterFinishCallback, aIPlogState.typeWriterFinishCallback);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        AIPlogMsgContent aIPlogMsgContent = this.content;
        int iHashCode2 = (((((iHashCode + (aIPlogMsgContent == null ? 0 : aIPlogMsgContent.hashCode())) * 31) + (this.isSelfMessage ? 1231 : 1237)) * 31) + (this.isLastMessage ? 1231 : 1237)) * 31;
        SessionInfo sessionInfo = this.sessionInfo;
        int iHashCode3 = (((iHashCode2 + (sessionInfo == null ? 0 : sessionInfo.hashCode())) * 31) + (this.isChatRoomStateNormal ? 1231 : 1237)) * 31;
        Integer num = this.textColor;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Function0<Unit> function0 = this.contentUpdateCallBack;
        int iHashCode5 = (iHashCode4 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.finishCallCallback;
        int iHashCode6 = (iHashCode5 + (function02 == null ? 0 : function02.hashCode())) * 31;
        Function0<Unit> function03 = this.interruptCallCallback;
        int iHashCode7 = (iHashCode6 + (function03 == null ? 0 : function03.hashCode())) * 31;
        Function0<Unit> function04 = this.typeWriterFinishCallback;
        return iHashCode7 + (function04 != null ? function04.hashCode() : 0);
    }

    public String toString() {
        return "AIPlogState(msg=" + this.msg + ", content=" + this.content + ", isSelfMessage=" + this.isSelfMessage + ", isLastMessage=" + this.isLastMessage + ", sessionInfo=" + this.sessionInfo + ", isChatRoomStateNormal=" + this.isChatRoomStateNormal + ", textColor=" + this.textColor + ", contentUpdateCallBack=" + this.contentUpdateCallBack + ", finishCallCallback=" + this.finishCallCallback + ", interruptCallCallback=" + this.interruptCallCallback + ", typeWriterFinishCallback=" + this.typeWriterFinishCallback + ')';
    }

    public final AIPlogMsgContent getContent() {
        return this.content;
    }

    public final Function0<Unit> getContentUpdateCallBack() {
        return this.contentUpdateCallBack;
    }

    public final Function0<Unit> getFinishCallCallback() {
        return this.finishCallCallback;
    }

    public final Function0<Unit> getInterruptCallCallback() {
        return this.interruptCallCallback;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final Integer getTextColor() {
        return this.textColor;
    }

    public final Function0<Unit> getTypeWriterFinishCallback() {
        return this.typeWriterFinishCallback;
    }

    public final boolean isChatRoomStateNormal() {
        return this.isChatRoomStateNormal;
    }

    public final boolean isLastMessage() {
        return this.isLastMessage;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    public AIPlogState() {
        this(null, null, false, false, null, true, null, null, null, null, null);
    }

    public AIPlogState(Message message, AIPlogMsgContent aIPlogMsgContent, boolean z, boolean z2, SessionInfo sessionInfo, boolean z3, Integer num, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04) {
        this.msg = message;
        this.content = aIPlogMsgContent;
        this.isSelfMessage = z;
        this.isLastMessage = z2;
        this.sessionInfo = sessionInfo;
        this.isChatRoomStateNormal = z3;
        this.textColor = num;
        this.contentUpdateCallBack = function0;
        this.finishCallCallback = function02;
        this.interruptCallCallback = function03;
        this.typeWriterFinishCallback = function04;
    }
}

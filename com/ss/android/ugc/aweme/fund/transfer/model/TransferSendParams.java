package com.ss.android.ugc.aweme.fund.transfer.model;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TransferSendParams implements Serializable {
    public String avatar;
    public final String conversationId;
    public final long conversationShortId;
    public String entrance;
    public final boolean isGroupChat;
    public String maskName;
    public String nickname;
    public long receiverUid;
    public String riskHint;
    public String teaSource;

    public final String getAvatar() {
        return this.avatar;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final long getConversationShortId() {
        return this.conversationShortId;
    }

    public final String getEntrance() {
        return this.entrance;
    }

    public final String getMaskName() {
        return this.maskName;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final long getReceiverUid() {
        return this.receiverUid;
    }

    public final String getRiskHint() {
        return this.riskHint;
    }

    public final String getTeaSource() {
        return this.teaSource;
    }

    public final boolean isGroupChat() {
        return this.isGroupChat;
    }

    public final boolean isValid() {
        if (this.conversationShortId > 0 && this.receiverUid > 0) {
            return true;
        }
        return false;
    }

    public final void setReceiverUid(long j) {
        this.receiverUid = j;
    }

    public final void setAvatar(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.avatar = str;
    }

    public final void setEntrance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entrance = str;
    }

    public final void setMaskName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maskName = str;
    }

    public final void setNickname(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nickname = str;
    }

    public final void setRiskHint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.riskHint = str;
    }

    public final void setTeaSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.teaSource = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TransferSendParams(java.lang.String r3, long r4) {
        /*
            r2 = this;
            java.lang.String r0 = "conversationId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r2.<init>()
            r2.conversationId = r3
            r2.conversationShortId = r4
            java.lang.String r0 = ""
            r2.avatar = r0
            r2.nickname = r0
            r2.teaSource = r0
            r2.entrance = r0
            r2.maskName = r0
            r2.riskHint = r0
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r3)
            if (r0 == 0) goto L2e
            boolean r1 = r0.isGroupChat()
            r0 = 1
            if (r1 != r0) goto L2e
        L2b:
            r2.isGroupChat = r0
            return
        L2e:
            r0 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams.<init>(java.lang.String, long):void");
    }
}

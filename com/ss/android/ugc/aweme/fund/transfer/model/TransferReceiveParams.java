package com.ss.android.ugc.aweme.fund.transfer.model;

import X.C1AX5;
import X.C568800MCl;
import com.bytedance.im.core.model.Message;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class TransferReceiveParams implements Serializable {
    public static final C1AX5 Companion = new Object() { // from class: X.1AX5
    };
    public Message chatMessage;
    public final String conversationId;
    public final Lazy conversationShortId$delegate;
    public TransferDetailResponse detailResponse;
    public String entrance;
    public final String orderNo;
    public String secUid;
    public String teaSource;

    public final Message getChatMessage() {
        return this.chatMessage;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final TransferDetailResponse getDetailResponse() {
        return this.detailResponse;
    }

    public final String getEntrance() {
        return this.entrance;
    }

    public final String getOrderNo() {
        return this.orderNo;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getTeaSource() {
        return this.teaSource;
    }

    public final long getConversationShortId() {
        return ((Number) this.conversationShortId$delegate.getValue()).longValue();
    }

    public final boolean isGroupChat() {
        TransferDetailResponse transferDetailResponse = this.detailResponse;
        if (transferDetailResponse != null) {
            return transferDetailResponse.isGroup();
        }
        return false;
    }

    public final boolean isValid() {
        if (this.detailResponse == null || this.orderNo.length() <= 0) {
            return false;
        }
        TransferDetailResponse transferDetailResponse = this.detailResponse;
        Intrinsics.checkNotNull(transferDetailResponse);
        if (!transferDetailResponse.isValid()) {
            return false;
        }
        return true;
    }

    public final void setChatMessage(Message message) {
        this.chatMessage = message;
    }

    public final void setDetailResponse(TransferDetailResponse transferDetailResponse) {
        this.detailResponse = transferDetailResponse;
    }

    public final void setEntrance(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.entrance = str;
    }

    public final void setSecUid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.secUid = str;
    }

    public final void setTeaSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.teaSource = str;
    }

    public final int getUserType(boolean z) {
        Long lValueOf;
        Long lValueOf2 = null;
        if (z) {
            TransferDetailResponse transferDetailResponse = this.detailResponse;
            if (transferDetailResponse != null) {
                lValueOf = Long.valueOf(transferDetailResponse.getTargetUid());
            } else {
                lValueOf = null;
            }
            if (!C568800MCl.LJII(String.valueOf(lValueOf))) {
                TransferDetailResponse transferDetailResponse2 = this.detailResponse;
                if (transferDetailResponse2 != null) {
                    lValueOf2 = Long.valueOf(transferDetailResponse2.getCreateUid());
                }
                if (C568800MCl.LJII(String.valueOf(lValueOf2))) {
                    return 1;
                }
                return 2;
            }
            return 0;
        }
        TransferDetailResponse transferDetailResponse3 = this.detailResponse;
        if (transferDetailResponse3 != null) {
            lValueOf2 = Long.valueOf(transferDetailResponse3.getCreateUid());
        }
        if (C568800MCl.LJII(String.valueOf(lValueOf2))) {
            return 1;
        }
        return 0;
    }

    public TransferReceiveParams(String conversationId, String orderNo) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        this.conversationId = conversationId;
        this.orderNo = orderNo;
        this.secUid = "";
        this.teaSource = "";
        this.conversationShortId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 692));
        this.entrance = "";
    }
}

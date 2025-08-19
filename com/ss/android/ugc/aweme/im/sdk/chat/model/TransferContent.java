package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1723450uqC;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes6.dex */
public class TransferContent extends BaseContent {

    @SerializedName("amount")
    public int amount;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String hint;

    @SerializedName("order_no")
    public String orderNo;

    @SerializedName("push_detail")
    public String pushHint;

    @SerializedName("receiver_hint")
    public String receiverHint;

    @SerializedName("sender_hint")
    public String senderHint;

    @SerializedName("trans_type")
    public int transferType;

    public final int getAmount() {
        return this.amount;
    }

    public final String getHint() {
        return this.hint;
    }

    public final String getOrderNo() {
        return this.orderNo;
    }

    public final String getPushHint() {
        return this.pushHint;
    }

    public final String getReceiverHint() {
        return this.receiverHint;
    }

    public final String getSenderHint() {
        return this.senderHint;
    }

    public final int getTransferType() {
        return this.transferType;
    }

    public final void setAmount(int i) {
        this.amount = i;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final void setOrderNo(String str) {
        this.orderNo = str;
    }

    public final void setPushHint(String str) {
        this.pushHint = str;
    }

    public final void setReceiverHint(String str) {
        this.receiverHint = str;
    }

    public final void setSenderHint(String str) {
        this.senderHint = str;
    }

    public final void setTransferType(int i) {
        this.transferType = i;
    }

    public final String getReceiverHint(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return cutHint(message, this.receiverHint);
    }

    public final String getSenderHint(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return cutHint(message, this.senderHint);
    }

    private final String cutHint(Message message, String str) {
        boolean z;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        if (conversationLJII != null && message.getIndex() > conversationLJII.getReadIndex()) {
            z = true;
        } else {
            z = false;
        }
        String strLJIIJJI = CommonExtKt.LJIIJJI(R.string.__res_0x7f113cf3);
        if (!z || this.transferType != 0 || str == null || !StringsKt__StringsJVMKt.startsWith$default(str, strLJIIJJI, false, 2, null)) {
            return str;
        }
        return StringsKt__StringsJVMKt.replaceFirst$default(str, strLJIIJJI, "", false, 4, (Object) null);
    }
}

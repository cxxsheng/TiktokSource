package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FQE;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.NumberFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS220S1100000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes42.dex */
public final class GroupSplitBillContent extends BaseContent {

    @SerializedName("amount_info")
    public String amountInfo;

    @SerializedName("order_no")
    public String orderNo;

    @SerializedName("push_detail")
    public String pushHint;

    @SerializedName("sender_uid")
    public String senderUid;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "活动收款";

    public final String getAmountInfo() {
        return this.amountInfo;
    }

    public final String getOrderNo() {
        return this.orderNo;
    }

    public final String getPushHint() {
        return this.pushHint;
    }

    public final String getSenderUid() {
        return this.senderUid;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isSender() {
        return TextUtils.equals(this.senderUid, C0FQE.LIZIZ().getUid());
    }

    public final boolean isThirdParty() {
        if (!isSender() && !isPayer()) {
            return true;
        }
        return false;
    }

    public final int getPayAmount() {
        Integer num;
        String uid = C0FQE.LIZIZ().getUid();
        if (uid == null || (num = (Integer) IMExtKt.LJIJJLI(new ALambdaS220S1100000_46(this, uid, 7), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        })) == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int getTotalPayCount() {
        Integer num = (Integer) IMExtKt.LJIJJLI(new ALambdaS877S0100000_46(this, 823), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        });
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    public final int getUserState() {
        if (isSender()) {
            return 1;
        }
        if (isPayer()) {
            return 0;
        }
        return 2;
    }

    public final boolean isPayer() {
        if (C0FQE.LIZIZ().getUid() == null || getPayAmount() <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (TextUtils.equals(this.senderUid, C0FQE.LIZIZ().getUid())) {
            return CommonExtKt.LJIIL(R.string.__res_0x7f1141bd, this.title);
        }
        if (isPayer()) {
            return CommonExtKt.LJIIL(R.string.__res_0x7f1141be, clipUnitYuanString(Double.valueOf(getPayAmount())));
        }
        return CommonExtKt.LJIIJJI(R.string.__res_0x7f1141bf);
    }

    public final void setAmountInfo(String str) {
        this.amountInfo = str;
    }

    public final void setOrderNo(String str) {
        this.orderNo = str;
    }

    public final void setPushHint(String str) {
        this.pushHint = str;
    }

    public final void setSenderUid(String str) {
        this.senderUid = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    private final String clipUnitYuanString(Double d) {
        if (d != null && d.doubleValue() > 0.0d) {
            NumberFormat numberFormat = NumberFormat.getInstance();
            numberFormat.setGroupingUsed(false);
            numberFormat.setMaximumFractionDigits(2);
            String str = numberFormat.format(d.doubleValue() / 100);
            Intrinsics.checkNotNull(str);
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null);
            if (iIndexOf$default < 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(".00");
                return StringBuilderCache.release(sb);
            }
            String strSubstring = str.substring(iIndexOf$default + 1, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (strSubstring.length() < 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append('0');
                return StringBuilderCache.release(sb2);
            }
            return str;
        }
        return "0.00";
    }

    public final String getBillStatus(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String str = message.getExt().get("a:group_split_bill_status");
        if (str == null) {
            return "";
        }
        switch (str.hashCode()) {
            case 48:
                if (!str.equals("0")) {
                    return "";
                }
                return "valid";
            case 49:
                if (!str.equals(ProfileManager.VERSION)) {
                    return "";
                }
                return "done";
            case 50:
                if (!str.equals("2")) {
                    return "";
                }
                return "over";
            default:
                return "";
        }
    }
}

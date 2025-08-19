package com.ss.android.ugc.aweme.fund.transfer.model;

import X.C1AX8;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;

/* loaded from: classes42.dex */
public final class TransferSendResponse extends BaseResponse {

    @SerializedName("transfer_order_no")
    public final String a;

    @SerializedName("biz_code")
    public final String b;

    @SerializedName("biz_msg")
    public final String c;

    @SerializedName("pay_cash_desk_info")
    public final String d;

    @SerializedName("verification_info")
    public String e;

    @SerializedName("pay_mode")
    public final String f;

    @SerializedName("pay_manage_url")
    public final String g;
    public C1AX8 h;

    public final String LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final String LJJLIIJ() {
        return this.g;
    }

    public final String LJJLJLI() {
        return this.e;
    }

    public final String getBizCode() {
        return this.b;
    }

    public final String getBizMsg() {
        return this.c;
    }

    public final String getTransferOrderNo() {
        return this.a;
    }

    public final void LJJLIIIJLJLI() {
        this.e = "";
        this.h = null;
    }

    public final boolean isValid() {
        return StringUtilsKt.isNonNullOrEmpty(this.b);
    }

    public final C1AX8 LJJLJ() {
        C1AX8 c1ax8 = this.h;
        if (c1ax8 == null) {
            try {
                return (C1AX8) GsonUtil.fromJson(this.e, C1AX8.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.mo.tra61", "gver4i", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                return null;
            }
        }
        return c1ax8;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferSendResponse(transferOrderNo=");
        sb.append(this.a);
        sb.append(", bizCode=");
        sb.append(this.b);
        sb.append(", bizMsg=");
        sb.append(this.c);
        sb.append(", cashDeskInfo=");
        sb.append(this.d);
        sb.append(", verificationInfo=");
        sb.append(this.e);
        sb.append(", payMode=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}

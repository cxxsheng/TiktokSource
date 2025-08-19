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
public final class TransferOpenResponse extends BaseResponse {

    @SerializedName("status")
    public final int a;

    @SerializedName("transfer_order_no")
    public final String b;

    @SerializedName("recv_result_page_info")
    public final String c;

    @SerializedName("biz_code")
    public final String d;

    @SerializedName("biz_msg")
    public final String e;

    @SerializedName("pay_manage_url")
    public final String f;

    @SerializedName("verification_info")
    public String g;

    @SerializedName("amount")
    public final long h;

    @SerializedName("transfer_time")
    public final long i;

    @SerializedName("refund_time")
    public final long j;

    @SerializedName("recv_time")
    public final long k;

    @SerializedName("refund_desc")
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public C1AX8 f10312m;

    public final String LJJLIIIJLLLLLLLZ() {
        return this.f;
    }

    public final long LJJLIIJ() {
        return this.k;
    }

    public final long LJJLJ() {
        return this.j;
    }

    public final String LJJLL() {
        return this.g;
    }

    public final long getAmount() {
        return this.h;
    }

    public final String getBizCode() {
        return this.d;
    }

    public final String getBizMsg() {
        return this.e;
    }

    public final String getTransferOrderNo() {
        return this.b;
    }

    public final void LJJLIIIJLJLI() {
        this.g = "";
        this.f10312m = null;
    }

    public final boolean isValid() {
        return StringUtilsKt.isNonNullOrEmpty(this.d);
    }

    public final C1AX8 LJJLJLI() {
        C1AX8 c1ax8 = this.f10312m;
        if (c1ax8 == null) {
            try {
                return (C1AX8) GsonUtil.fromJson(this.g, C1AX8.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.mo.tra51", "gver4i", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                return null;
            }
        }
        return c1ax8;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferOpenResponse(status=");
        sb.append(this.a);
        sb.append(", transferOrderNo=");
        sb.append(this.b);
        sb.append(", resultPageInfo=");
        sb.append(this.c);
        sb.append(", bizCode=");
        sb.append(this.d);
        sb.append(", bizMsg=");
        sb.append(this.e);
        sb.append(", payManageUrl=");
        sb.append(this.f);
        sb.append(", verificationInfoStr=");
        sb.append(this.g);
        sb.append(", amount=");
        sb.append(this.h);
        sb.append(", transferTime=");
        sb.append(this.i);
        sb.append(", refundTime=");
        sb.append(this.j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}

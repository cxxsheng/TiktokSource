package com.ss.android.ugc.aweme.fund.redpacket.model;

import X.C2185271AXq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes42.dex */
public final class RedPacketInfoResponse extends BaseResponse {
    public static final /* synthetic */ int f = 0;

    @SerializedName("info")
    public RedPacketInfo a;

    @SerializedName("user")
    public C2185271AXq b;

    @SerializedName("biz_code")
    public int c;

    @SerializedName("biz_msg")
    public String d;

    @SerializedName("tea_source")
    public String e;

    public final int LJJLIIIJLJLI() {
        return this.c;
    }

    public final RedPacketInfo LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final C2185271AXq LJJLIIJ() {
        return this.b;
    }

    public final String getBizMsg() {
        return this.d;
    }

    public final boolean isValid() {
        RedPacketInfo redPacketInfo = this.a;
        if (redPacketInfo != null && redPacketInfo.isValid() && this.b != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        String debugString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketInfoResponse{redPacketInfo=");
        RedPacketInfo redPacketInfo = this.a;
        String str = null;
        if (redPacketInfo != null) {
            debugString = redPacketInfo.toDebugString();
        } else {
            debugString = null;
        }
        sb.append(debugString);
        sb.append(", redPacketUserInfo=");
        sb.append(this.b);
        sb.append(", bizCode=");
        sb.append(this.c);
        sb.append(", bizMsg=");
        sb.append(this.d);
        sb.append(", status=");
        sb.append(this.status_code);
        sb.append(", message=");
        sb.append(this.status_msg);
        sb.append(", logId=");
        BaseResponse.ServerTimeExtra serverTimeExtra = this.extra;
        if (serverTimeExtra != null) {
            str = serverTimeExtra.logid;
        }
        sb.append(str);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJJLJ(RedPacketInfo redPacketInfo) {
        this.a = redPacketInfo;
    }

    public final void LJJLJLI(C2185271AXq c2185271AXq) {
        this.b = c2185271AXq;
    }
}

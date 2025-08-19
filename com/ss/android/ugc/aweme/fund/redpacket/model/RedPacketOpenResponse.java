package com.ss.android.ugc.aweme.fund.redpacket.model;

import X.C2185261AXp;
import X.C2185271AXq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes42.dex */
public final class RedPacketOpenResponse extends BaseResponse {

    @SerializedName("info")
    public RedPacketInfo a;

    @SerializedName("user")
    public C2185271AXq b;

    @SerializedName("open_status")
    public int c;

    @SerializedName("biz_code")
    public int d;

    @SerializedName("biz_msg")
    public String e;

    @SerializedName("auth_url")
    public String f;

    @SerializedName("users")
    public List<C2185261AXp> g;

    @SerializedName("min_time")
    public long h;

    @SerializedName("has_more")
    public boolean i;

    @SerializedName("merchant_id")
    public String j;

    @SerializedName("record_url")
    public String k;

    @SerializedName("emoji_info")
    public RedPacketEmojiInfo l = new RedPacketEmojiInfo(null, null, null, "300", "300");

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("emojis")
    public List<RedPacketEmojiInfo> f10274m;

    @SerializedName("detail_promotion_info")
    public RedPacketPromotionInfo n;

    @SerializedName("query_lottery_result")
    public QueryLotteryResult o;

    public final String LJJLIIIJLJLI() {
        return this.f;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final RedPacketPromotionInfo LJJLIIJ() {
        return this.n;
    }

    public final RedPacketEmojiInfo LJJLJ() {
        return this.l;
    }

    public final List<RedPacketEmojiInfo> LJJLJLI() {
        return this.f10274m;
    }

    public final String LJJLL() {
        return this.j;
    }

    public final long LJJZ() {
        return this.h;
    }

    public final int LJJZZI() {
        return this.c;
    }

    public final QueryLotteryResult LJJZZIII() {
        return this.o;
    }

    public final List<C2185261AXp> LJLI() {
        return this.g;
    }

    public final String LJLIIL() {
        return this.k;
    }

    public final RedPacketInfo LJLIL() {
        return this.a;
    }

    public final C2185271AXq LJLILLLLZI() {
        return this.b;
    }

    public final String getBizMsg() {
        return this.e;
    }

    public final boolean getHasMore() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        String debugString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketOpenResponse{redPacketInfo=");
        RedPacketInfo redPacketInfo = this.a;
        Integer numValueOf = null;
        if (redPacketInfo != null) {
            debugString = redPacketInfo.toDebugString();
        } else {
            debugString = null;
        }
        sb.append(debugString);
        sb.append(", redPacketUserInfo=");
        sb.append(this.b);
        sb.append(", openStatus=");
        sb.append(this.c);
        sb.append(", bizCode=");
        sb.append(this.d);
        sb.append(", bizMsg=");
        sb.append(this.e);
        sb.append(", list=");
        List<C2185261AXp> list = this.g;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}

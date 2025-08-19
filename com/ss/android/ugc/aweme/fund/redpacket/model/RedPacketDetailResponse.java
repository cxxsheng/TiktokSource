package com.ss.android.ugc.aweme.fund.redpacket.model;

import X.C2185261AXp;
import X.C2185271AXq;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes42.dex */
public final class RedPacketDetailResponse extends BaseResponse {
    public static final /* synthetic */ int n = 0;

    @SerializedName("users")
    public List<C2185261AXp> a;

    @SerializedName("info")
    public RedPacketInfo b;

    @SerializedName("user_info")
    public C2185271AXq c;

    @SerializedName("merchant_id")
    public String d;

    @SerializedName("record_url")
    public String e;

    @SerializedName("min_time")
    public long f;

    @SerializedName("has_more")
    public boolean g;

    @SerializedName("emoji_info")
    public RedPacketEmojiInfo h = new RedPacketEmojiInfo(null, null, null, "300", "300");

    @SerializedName("emojis")
    public List<RedPacketEmojiInfo> i;

    @SerializedName("biz_code")
    public int j;

    @SerializedName("biz_msg")
    public String k;

    @SerializedName("detail_promotion_info")
    public RedPacketPromotionInfo l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("query_lottery_result")
    public QueryLotteryResult f10273m;

    public final int LJJLIIIJLJLI() {
        return this.j;
    }

    public final RedPacketPromotionInfo LJJLIIIJLLLLLLLZ() {
        return this.l;
    }

    public final RedPacketEmojiInfo LJJLIIJ() {
        return this.h;
    }

    public final List<RedPacketEmojiInfo> LJJLJ() {
        return this.i;
    }

    public final long LJJLJLI() {
        return this.f;
    }

    public final QueryLotteryResult LJJLL() {
        return this.f10273m;
    }

    public final List<C2185261AXp> LJJZ() {
        return this.a;
    }

    public final RedPacketInfo LJJZZI() {
        return this.b;
    }

    public final C2185271AXq LJJZZIII() {
        return this.c;
    }

    public final String getBizMsg() {
        return this.k;
    }

    public final boolean getHasMore() {
        return this.g;
    }

    public final boolean isValid() {
        RedPacketInfo redPacketInfo = this.b;
        if (redPacketInfo != null && redPacketInfo.isValid() && this.c != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        String debugString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketDetailResponse{redPacketInfo=");
        RedPacketInfo redPacketInfo = this.b;
        Integer numValueOf = null;
        if (redPacketInfo != null) {
            debugString = redPacketInfo.toDebugString();
        } else {
            debugString = null;
        }
        sb.append(debugString);
        sb.append(", redPacketUserInfo=");
        sb.append(this.c);
        sb.append(", list=");
        List<C2185261AXp> list = this.a;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        sb.append(numValueOf);
        sb.append(", hasMore=");
        sb.append(this.g);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJLI(RedPacketPromotionInfo redPacketPromotionInfo) {
        this.l = redPacketPromotionInfo;
    }

    public final void LJLIIL(RedPacketEmojiInfo redPacketEmojiInfo) {
        this.h = redPacketEmojiInfo;
    }

    public final void LJLIL(List<RedPacketEmojiInfo> list) {
        this.i = list;
    }

    public final void LJLILLLLZI(String str) {
        this.d = str;
    }

    public final void LJLJJI(long j) {
        this.f = j;
    }

    public final void LJLJJL(QueryLotteryResult queryLotteryResult) {
        this.f10273m = queryLotteryResult;
    }

    public final void LJLJJLL(List<C2185261AXp> list) {
        this.a = list;
    }

    public final void LJLJL(String str) {
        this.e = str;
    }

    public final void LJLJLJ(RedPacketInfo redPacketInfo) {
        this.b = redPacketInfo;
    }

    public final void LJLJLLL(C2185271AXq c2185271AXq) {
        this.c = c2185271AXq;
    }

    public final void setHasMore(boolean z) {
        this.g = z;
    }
}

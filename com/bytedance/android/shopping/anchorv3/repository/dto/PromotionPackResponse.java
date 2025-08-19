package com.bytedance.android.shopping.anchorv3.repository.dto;

import android.os.SystemClock;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLogPbData;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes53.dex */
public class PromotionPackResponse extends CommerceBaseResponse {

    @SerializedName("bdturing")
    public String bdturing;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public InflowRespExtra extra;

    @SerializedName("fallback_page")
    public FallbackPage fallbackPage;

    @SerializedName("inner_flow_page_style")
    public InnerFlowPageStyleDTO innerFlowPageStyle;
    public long lastUpdateTime = SystemClock.elapsedRealtime();

    @SerializedName("log_pb")
    public final PromotionLogPbData logPb;

    @SerializedName("page_style")
    public PromotionPageStyleDTO pageStyle;

    @SerializedName("promotions")
    public List<? extends PromotionProductStruct> promotions;

    public final String getBdturing() {
        return this.bdturing;
    }

    public final InflowRespExtra getExtra() {
        return this.extra;
    }

    public final FallbackPage getFallbackPage() {
        return this.fallbackPage;
    }

    public final InnerFlowPageStyleDTO getInnerFlowPageStyle() {
        return this.innerFlowPageStyle;
    }

    public final long getLastUpdateTime() {
        return this.lastUpdateTime;
    }

    public final PromotionLogPbData getLogPb() {
        return this.logPb;
    }

    public final PromotionPageStyleDTO getPageStyle() {
        return this.pageStyle;
    }

    public final List<PromotionProductStruct> getPromotions() {
        return this.promotions;
    }

    public final boolean isValid() {
        List<? extends PromotionProductStruct> list;
        if (getStatusCode() != 0 || (list = this.promotions) == null || list.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void setBdturing(String str) {
        this.bdturing = str;
    }

    public final void setExtra(InflowRespExtra inflowRespExtra) {
        this.extra = inflowRespExtra;
    }

    public final void setFallbackPage(FallbackPage fallbackPage) {
        this.fallbackPage = fallbackPage;
    }

    public final void setInnerFlowPageStyle(InnerFlowPageStyleDTO innerFlowPageStyleDTO) {
        this.innerFlowPageStyle = innerFlowPageStyleDTO;
    }

    public final void setLastUpdateTime(long j) {
        this.lastUpdateTime = j;
    }

    public final void setPageStyle(PromotionPageStyleDTO promotionPageStyleDTO) {
        this.pageStyle = promotionPageStyleDTO;
    }

    public final void setPromotions(List<? extends PromotionProductStruct> list) {
        this.promotions = list;
    }
}

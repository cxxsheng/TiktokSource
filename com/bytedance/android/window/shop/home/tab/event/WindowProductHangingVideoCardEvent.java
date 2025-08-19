package com.bytedance.android.window.shop.home.tab.event;

import X.AbstractC611300NrZ;
import X.C611310Nra;
import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.shopping.api.window.AwemeInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowProductHangingVideoCardEvent extends BaseMetricsEvent2 {

    @EventKey("commodity_id")
    public String commodityId;

    @EventKey("commodity_type")
    public String commodityType;

    @EventKey("group_id")
    public String groupId;

    @EventKey("product_id")
    public String productId;

    @EventKey("request_id")
    public String requestId;

    public final String getCommodityId() {
        return this.commodityId;
    }

    public final String getCommodityType() {
        return this.commodityType;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final void setCommodityId(String str) {
        this.commodityId = str;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setCommodityType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.commodityType = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowProductHangingVideoCardEvent(String actionName) {
        super(actionName);
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        this.commodityType = "outflow_order";
    }

    public final WindowProductHangingVideoCardEvent fillWith(AbstractC611300NrZ videoVo) {
        String awemeId;
        String str;
        C611310Nra c611310Nra;
        AwemeInfo awemeInfoLIZLLL;
        Intrinsics.checkNotNullParameter(videoVo, "videoVo");
        String str2 = null;
        if ((videoVo instanceof C611310Nra) && (c611310Nra = (C611310Nra) videoVo) != null && (awemeInfoLIZLLL = c611310Nra.LIZLLL()) != null) {
            awemeId = awemeInfoLIZLLL.getAwemeId();
        } else {
            awemeId = null;
        }
        this.groupId = awemeId;
        WindowV2ProductItemVO windowV2ProductItemVO = videoVo.k;
        if (windowV2ProductItemVO != null) {
            str = windowV2ProductItemVO.a;
        } else {
            str = null;
        }
        this.productId = str;
        if (windowV2ProductItemVO != null && ((str2 = windowV2ProductItemVO.b) == null || str2.length() <= 0)) {
            str2 = windowV2ProductItemVO.a;
        }
        this.commodityId = str2;
        return this;
    }
}

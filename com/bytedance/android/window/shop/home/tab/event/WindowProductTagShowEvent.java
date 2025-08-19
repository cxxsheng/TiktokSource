package com.bytedance.android.window.shop.home.tab.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowProductTagShowEvent extends BaseMetricsEvent2 {

    @EventKey("ecom_entrance_form")
    public final String ecomEntranceForm;

    @EventKey("ecom_group_type")
    public final String ecomGroupType;

    @EventKey("EVENT_ORIGIN_FEATURE")
    public final String feature;

    @EventKey("page_name")
    public final String pageName;

    @EventKey("product_id")
    public final String productId;

    @EventKey("product_tag")
    public final String productTag;

    @EventKey("promotion_id")
    public final String promotionId;

    @EventKey("tag_show_scene")
    public final String scene;

    @EventKey("tag_show_page_position")
    public final String tagShowPagePosition;

    public final String getEcomEntranceForm() {
        return this.ecomEntranceForm;
    }

    public final String getEcomGroupType() {
        return this.ecomGroupType;
    }

    public final String getFeature() {
        return this.feature;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductTag() {
        return this.productTag;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getTagShowPagePosition() {
        return this.tagShowPagePosition;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowProductTagShowEvent(boolean z, String str, String entranceForm, WindowV2ProductItemVO product) {
        String str2;
        super("product_tag_show");
        Intrinsics.checkNotNullParameter(entranceForm, "entranceForm");
        Intrinsics.checkNotNullParameter(product, "product");
        this.feature = "TEMAI";
        this.pageName = "store_page";
        this.scene = "window";
        this.ecomGroupType = "product";
        this.productId = product.a;
        this.promotionId = product.b;
        this.ecomEntranceForm = entranceForm;
        if (z) {
            str2 = "window_video_card";
        } else {
            str2 = "window_product_card";
        }
        this.tagShowPagePosition = str2;
        this.productTag = str;
    }
}

package com.bytedance.android.shopping.anchorv3.repository.dto;

import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductDetailRequestParam implements Serializable {
    public final String channelId;
    public final Integer channelType;
    public final String enterFrom;
    public final Map<String, String> imageConstraintsMap;
    public final int isShortScreen;
    public final String metaParam;
    public final int pdpNewEdition;
    public final String promotionId;
    public final String tagGuaranteeHeader;

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Map<String, String> getImageConstraintsMap() {
        return this.imageConstraintsMap;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final int getPdpNewEdition() {
        return this.pdpNewEdition;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getTagGuaranteeHeader() {
        return this.tagGuaranteeHeader;
    }

    public final int isShortScreen() {
        return this.isShortScreen;
    }

    public ProductDetailRequestParam(String promotionId, String str, String str2, Map<String, String> map, String tagGuaranteeHeader, int i, int i2, String str3, Integer num) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(tagGuaranteeHeader, "tagGuaranteeHeader");
        this.promotionId = promotionId;
        this.enterFrom = str;
        this.metaParam = str2;
        this.imageConstraintsMap = map;
        this.tagGuaranteeHeader = tagGuaranteeHeader;
        this.pdpNewEdition = i;
        this.isShortScreen = i2;
        this.channelId = str3;
        this.channelType = num;
    }
}

package com.bytedance.android.shopping.anchorv3.sku;

import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECBoltParam;
import com.bytedance.android.ec.model.sku.DefaultSelect;
import com.bytedance.android.ec.model.sku.SkuExtraData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuParam implements Serializable {
    public final ECAdLogExtra adLogExtra;
    public final int addToastType;
    public final String attachParentId;
    public final String authorId;
    public final String authorOpenId;
    public final String bizIdentifier;
    public final ECBoltParam boltParam;
    public final String cashRebate;
    public final String channelId;
    public final Integer channelType;
    public final String cpsTrack;
    public final DefaultSelect defaultSelect;
    public final String eComEntranceFrom;
    public final String enterFrom;
    public final String enterMethod;
    public final String entranceInfo;
    public final Integer followStatus;
    public final Integer forceYataSku;
    public final Integer heightPercent;
    public final boolean isGroupingBuy;
    public final boolean isLuban;
    public final boolean isUserJoinActivity;
    public final String itemId;
    public final String marqueePV;
    public final String metaParam;
    public final String originId;
    public final String originType;
    public final String pageId;
    public final String pageSource;
    public final String pageType;
    public final String passThroughEventData;
    public final String productId;
    public final String promotionId;
    public final Integer promotionSource;
    public final String receiveAddressId;
    public final String recommendInfo;
    public final long resumeTime;
    public final String roomId;
    public final String secAuthorId;
    public final String selectCarId;
    public final String shopId;
    public final boolean shouldScrollToDouInstallment;
    public final SkuExtraData skuExtraData;
    public final String sourceMethod;
    public final String sourcePage;
    public final Long spellGroupId;
    public final Long tag;
    public final Integer termCount;
    public final String trackExtra;
    public final String v3EventAdditions;
    public final String whichAccount;

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final int getAddToastType() {
        return this.addToastType;
    }

    public final String getAttachParentId() {
        return this.attachParentId;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAuthorOpenId() {
        return this.authorOpenId;
    }

    public final String getBizIdentifier() {
        return this.bizIdentifier;
    }

    public final ECBoltParam getBoltParam() {
        return this.boltParam;
    }

    public final String getCashRebate() {
        return this.cashRebate;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getCpsTrack() {
        return this.cpsTrack;
    }

    public final DefaultSelect getDefaultSelect() {
        return this.defaultSelect;
    }

    public final String getEComEntranceFrom() {
        return this.eComEntranceFrom;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final Integer getForceYataSku() {
        return this.forceYataSku;
    }

    public final Integer getHeightPercent() {
        return this.heightPercent;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getMarqueePV() {
        return this.marqueePV;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final String getOriginId() {
        return this.originId;
    }

    public final String getOriginType() {
        return this.originType;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPageSource() {
        return this.pageSource;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getPassThroughEventData() {
        return this.passThroughEventData;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final Integer getPromotionSource() {
        return this.promotionSource;
    }

    public final String getReceiveAddressId() {
        return this.receiveAddressId;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final long getResumeTime() {
        return this.resumeTime;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSelectCarId() {
        return this.selectCarId;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final boolean getShouldScrollToDouInstallment() {
        return this.shouldScrollToDouInstallment;
    }

    public final SkuExtraData getSkuExtraData() {
        return this.skuExtraData;
    }

    public final String getSourceMethod() {
        return this.sourceMethod;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final Long getSpellGroupId() {
        return this.spellGroupId;
    }

    public final Long getTag() {
        return this.tag;
    }

    public final Integer getTermCount() {
        return this.termCount;
    }

    public final String getTrackExtra() {
        return this.trackExtra;
    }

    public final String getV3EventAdditions() {
        return this.v3EventAdditions;
    }

    public final String getWhichAccount() {
        return this.whichAccount;
    }

    public final boolean isGroupingBuy() {
        return this.isGroupingBuy;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public final boolean isUserJoinActivity() {
        return this.isUserJoinActivity;
    }

    public SkuParam(String str, String str2, Integer num, long j, String pageSource, String str3, String str4, String str5, Integer num2, String str6, String str7, String str8, String str9, ECAdLogExtra eCAdLogExtra, ECBoltParam eCBoltParam, boolean z, String str10, String marqueePV, String pageType, String str11, String str12, String originType, String originId, String str13, String cashRebate, String str14, String str15, String str16, String roomId, String str17, Long l, boolean z2, SkuExtraData skuExtraData, String str18, int i, boolean z3, String str19, Long l2, boolean z4, DefaultSelect defaultSelect, String str20, String str21, String attachParentId, String str22, Integer num3, String str23, Integer num4, Integer num5, String str24, Integer num6, String str25) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        Intrinsics.checkNotNullParameter(marqueePV, "marqueePV");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(originType, "originType");
        Intrinsics.checkNotNullParameter(originId, "originId");
        Intrinsics.checkNotNullParameter(cashRebate, "cashRebate");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(attachParentId, "attachParentId");
        this.promotionId = str;
        this.productId = str2;
        this.promotionSource = num;
        this.resumeTime = j;
        this.pageSource = pageSource;
        this.authorId = str3;
        this.secAuthorId = str4;
        this.itemId = str5;
        this.followStatus = num2;
        this.sourcePage = str6;
        this.sourceMethod = str7;
        this.enterMethod = str8;
        this.entranceInfo = str9;
        this.adLogExtra = eCAdLogExtra;
        this.boltParam = eCBoltParam;
        this.isLuban = z;
        this.pageId = str10;
        this.marqueePV = marqueePV;
        this.pageType = pageType;
        this.metaParam = str11;
        this.v3EventAdditions = str12;
        this.originType = originType;
        this.originId = originId;
        this.shopId = str13;
        this.cashRebate = cashRebate;
        this.whichAccount = str14;
        this.eComEntranceFrom = str15;
        this.trackExtra = str16;
        this.roomId = roomId;
        this.recommendInfo = str17;
        this.spellGroupId = l;
        this.isGroupingBuy = z2;
        this.skuExtraData = skuExtraData;
        this.receiveAddressId = str18;
        this.addToastType = i;
        this.isUserJoinActivity = z3;
        this.passThroughEventData = str19;
        this.tag = l2;
        this.shouldScrollToDouInstallment = z4;
        this.defaultSelect = defaultSelect;
        this.selectCarId = str20;
        this.enterFrom = str21;
        this.attachParentId = attachParentId;
        this.channelId = str22;
        this.channelType = num3;
        this.cpsTrack = str23;
        this.heightPercent = num4;
        this.termCount = num5;
        this.authorOpenId = str24;
        this.forceYataSku = num6;
        this.bizIdentifier = str25;
    }
}

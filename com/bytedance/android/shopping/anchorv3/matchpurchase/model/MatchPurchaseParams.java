package com.bytedance.android.shopping.anchorv3.matchpurchase.model;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class MatchPurchaseParams implements QModel, Serializable {
    public final String combinationIds;
    public final String combinationPromotionList;
    public final String cpsTrack;
    public final int curPageIndex;
    public final String enterFrom;
    public final String entranceInfo;
    public final Integer heightPercent;
    public final boolean isFullScreen;
    public final boolean isPicMatching;
    public final String kolId;
    public final String marketingChannel;
    public final String metaParam;
    public final String newSourceType;
    public final String productId;
    public final String promotionId;
    public final String requestAdditions;
    public final String sourceBtmToken;
    public final String sourcePage;
    public final int tag;

    public final MatchPurchaseParams copy(String productId, String str, String combinationIds, int i, int i2, String enterFrom, String sourcePage, String kolId, String metaParam, String requestAdditions, String entranceInfo, String cpsTrack, String marketingChannel, String newSourceType, Integer num, boolean z, boolean z2, String sourceBtmToken, String combinationPromotionList) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(combinationIds, "combinationIds");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(kolId, "kolId");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        Intrinsics.checkNotNullParameter(requestAdditions, "requestAdditions");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(cpsTrack, "cpsTrack");
        Intrinsics.checkNotNullParameter(marketingChannel, "marketingChannel");
        Intrinsics.checkNotNullParameter(newSourceType, "newSourceType");
        Intrinsics.checkNotNullParameter(sourceBtmToken, "sourceBtmToken");
        Intrinsics.checkNotNullParameter(combinationPromotionList, "combinationPromotionList");
        return new MatchPurchaseParams(productId, str, combinationIds, i, i2, enterFrom, sourcePage, kolId, metaParam, requestAdditions, entranceInfo, cpsTrack, marketingChannel, newSourceType, num, z, z2, sourceBtmToken, combinationPromotionList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchPurchaseParams)) {
            return false;
        }
        MatchPurchaseParams matchPurchaseParams = (MatchPurchaseParams) obj;
        return Intrinsics.areEqual(this.productId, matchPurchaseParams.productId) && Intrinsics.areEqual(this.promotionId, matchPurchaseParams.promotionId) && Intrinsics.areEqual(this.combinationIds, matchPurchaseParams.combinationIds) && this.tag == matchPurchaseParams.tag && this.curPageIndex == matchPurchaseParams.curPageIndex && Intrinsics.areEqual(this.enterFrom, matchPurchaseParams.enterFrom) && Intrinsics.areEqual(this.sourcePage, matchPurchaseParams.sourcePage) && Intrinsics.areEqual(this.kolId, matchPurchaseParams.kolId) && Intrinsics.areEqual(this.metaParam, matchPurchaseParams.metaParam) && Intrinsics.areEqual(this.requestAdditions, matchPurchaseParams.requestAdditions) && Intrinsics.areEqual(this.entranceInfo, matchPurchaseParams.entranceInfo) && Intrinsics.areEqual(this.cpsTrack, matchPurchaseParams.cpsTrack) && Intrinsics.areEqual(this.marketingChannel, matchPurchaseParams.marketingChannel) && Intrinsics.areEqual(this.newSourceType, matchPurchaseParams.newSourceType) && Intrinsics.areEqual(this.heightPercent, matchPurchaseParams.heightPercent) && this.isPicMatching == matchPurchaseParams.isPicMatching && this.isFullScreen == matchPurchaseParams.isFullScreen && Intrinsics.areEqual(this.sourceBtmToken, matchPurchaseParams.sourceBtmToken) && Intrinsics.areEqual(this.combinationPromotionList, matchPurchaseParams.combinationPromotionList);
    }

    public int hashCode() {
        int iHashCode = this.productId.hashCode() * 31;
        String str = this.promotionId;
        int iHashCode2 = (((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.combinationIds.hashCode()) * 31) + this.tag) * 31) + this.curPageIndex) * 31) + this.enterFrom.hashCode()) * 31) + this.sourcePage.hashCode()) * 31) + this.kolId.hashCode()) * 31) + this.metaParam.hashCode()) * 31) + this.requestAdditions.hashCode()) * 31) + this.entranceInfo.hashCode()) * 31) + this.cpsTrack.hashCode()) * 31) + this.marketingChannel.hashCode()) * 31) + this.newSourceType.hashCode()) * 31;
        Integer num = this.heightPercent;
        return ((((((((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + (this.isPicMatching ? 1231 : 1237)) * 31) + (this.isFullScreen ? 1231 : 1237)) * 31) + this.sourceBtmToken.hashCode()) * 31) + this.combinationPromotionList.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    public String toString() {
        return "MatchPurchaseParams(productId=" + this.productId + ", promotionId=" + this.promotionId + ", combinationIds=" + this.combinationIds + ", tag=" + this.tag + ", curPageIndex=" + this.curPageIndex + ", enterFrom=" + this.enterFrom + ", sourcePage=" + this.sourcePage + ", kolId=" + this.kolId + ", metaParam=" + this.metaParam + ", requestAdditions=" + this.requestAdditions + ", entranceInfo=" + this.entranceInfo + ", cpsTrack=" + this.cpsTrack + ", marketingChannel=" + this.marketingChannel + ", newSourceType=" + this.newSourceType + ", heightPercent=" + this.heightPercent + ", isPicMatching=" + this.isPicMatching + ", isFullScreen=" + this.isFullScreen + ", sourceBtmToken=" + this.sourceBtmToken + ", combinationPromotionList=" + this.combinationPromotionList + ')';
    }

    public final String getCombinationIds() {
        return this.combinationIds;
    }

    public final String getCombinationPromotionList() {
        return this.combinationPromotionList;
    }

    public final String getCpsTrack() {
        return this.cpsTrack;
    }

    public final int getCurPageIndex() {
        return this.curPageIndex;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final Integer getHeightPercent() {
        return this.heightPercent;
    }

    public final String getKolId() {
        return this.kolId;
    }

    public final String getMarketingChannel() {
        return this.marketingChannel;
    }

    public final String getMetaParam() {
        return this.metaParam;
    }

    public final String getNewSourceType() {
        return this.newSourceType;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getRequestAdditions() {
        return this.requestAdditions;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final int getTag() {
        return this.tag;
    }

    public final boolean isFullScreen() {
        return this.isFullScreen;
    }

    public final boolean isPicMatching() {
        return this.isPicMatching;
    }

    public final String getCurPageCombinationId() {
        return (String) CollectionsKt___CollectionsKt.getOrNull(StringsKt__StringsKt.split$default((CharSequence) this.combinationIds, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null), this.curPageIndex);
    }

    public MatchPurchaseParams(String productId, String str, String combinationIds, int i, int i2, String enterFrom, String sourcePage, String kolId, String metaParam, String requestAdditions, String entranceInfo, String cpsTrack, String marketingChannel, String newSourceType, Integer num, boolean z, boolean z2, String sourceBtmToken, String combinationPromotionList) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(combinationIds, "combinationIds");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(kolId, "kolId");
        Intrinsics.checkNotNullParameter(metaParam, "metaParam");
        Intrinsics.checkNotNullParameter(requestAdditions, "requestAdditions");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Intrinsics.checkNotNullParameter(cpsTrack, "cpsTrack");
        Intrinsics.checkNotNullParameter(marketingChannel, "marketingChannel");
        Intrinsics.checkNotNullParameter(newSourceType, "newSourceType");
        Intrinsics.checkNotNullParameter(sourceBtmToken, "sourceBtmToken");
        Intrinsics.checkNotNullParameter(combinationPromotionList, "combinationPromotionList");
        this.productId = productId;
        this.promotionId = str;
        this.combinationIds = combinationIds;
        this.tag = i;
        this.curPageIndex = i2;
        this.enterFrom = enterFrom;
        this.sourcePage = sourcePage;
        this.kolId = kolId;
        this.metaParam = metaParam;
        this.requestAdditions = requestAdditions;
        this.entranceInfo = entranceInfo;
        this.cpsTrack = cpsTrack;
        this.marketingChannel = marketingChannel;
        this.newSourceType = newSourceType;
        this.heightPercent = num;
        this.isPicMatching = z;
        this.isFullScreen = z2;
        this.sourceBtmToken = sourceBtmToken;
        this.combinationPromotionList = combinationPromotionList;
    }
}

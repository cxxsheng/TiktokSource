package com.bytedance.android.shopping.feed.viewmodel;

import X.C0DE8;
import X.C0DHV;
import X.C338750D9q;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.jedi.arch.State;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductFeedState implements State {
    public final ActivityVO activityVO;
    public final List<C0DE8> cardList;
    public final List<C0DE8> firstLoadGuessULikeResourceCardList;
    public final List<C0DE8> goodPriceCards;
    public final List<C0DE8> goodPriceStrips;
    public final List<C0DE8> guessULikeList;
    public final boolean hasMore;
    public final List<Object> headerList;
    public final boolean isFloatMallIconVisible;
    public final boolean isLoadingMore;
    public final boolean isRecommendUpdateRequest;
    public final boolean isResourceCardLoaded;
    public final C0DHV mallDivertResourceCard;
    public final C338750D9q navBtnVO;
    public final String removeGoodPriceCardByProdId;
    public final C0DHV searchCard;
    public final int topicCardPosition;

    public final ProductFeedState copy(C338750D9q c338750D9q, ActivityVO activityVO, boolean z, boolean z2, List<? extends Object> headerList, List<C0DE8> guessULikeList, List<C0DE8> firstLoadGuessULikeResourceCardList, boolean z3, boolean z4, List<C0DE8> cardList, int i, C0DHV c0dhv, boolean z5, C0DHV c0dhv2, List<C0DE8> list, List<C0DE8> list2, String str) {
        Intrinsics.checkNotNullParameter(headerList, "headerList");
        Intrinsics.checkNotNullParameter(guessULikeList, "guessULikeList");
        Intrinsics.checkNotNullParameter(firstLoadGuessULikeResourceCardList, "firstLoadGuessULikeResourceCardList");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        return new ProductFeedState(c338750D9q, activityVO, z, z2, headerList, guessULikeList, firstLoadGuessULikeResourceCardList, z3, z4, cardList, i, c0dhv, z5, c0dhv2, list, list2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductFeedState)) {
            return false;
        }
        ProductFeedState productFeedState = (ProductFeedState) obj;
        return Intrinsics.areEqual(this.navBtnVO, productFeedState.navBtnVO) && Intrinsics.areEqual(this.activityVO, productFeedState.activityVO) && this.isLoadingMore == productFeedState.isLoadingMore && this.hasMore == productFeedState.hasMore && Intrinsics.areEqual(this.headerList, productFeedState.headerList) && Intrinsics.areEqual(this.guessULikeList, productFeedState.guessULikeList) && Intrinsics.areEqual(this.firstLoadGuessULikeResourceCardList, productFeedState.firstLoadGuessULikeResourceCardList) && this.isRecommendUpdateRequest == productFeedState.isRecommendUpdateRequest && this.isResourceCardLoaded == productFeedState.isResourceCardLoaded && Intrinsics.areEqual(this.cardList, productFeedState.cardList) && this.topicCardPosition == productFeedState.topicCardPosition && Intrinsics.areEqual(this.mallDivertResourceCard, productFeedState.mallDivertResourceCard) && this.isFloatMallIconVisible == productFeedState.isFloatMallIconVisible && Intrinsics.areEqual(this.searchCard, productFeedState.searchCard) && Intrinsics.areEqual(this.goodPriceCards, productFeedState.goodPriceCards) && Intrinsics.areEqual(this.goodPriceStrips, productFeedState.goodPriceStrips) && Intrinsics.areEqual(this.removeGoodPriceCardByProdId, productFeedState.removeGoodPriceCardByProdId);
    }

    public int hashCode() {
        C338750D9q c338750D9q = this.navBtnVO;
        int iHashCode = (c338750D9q == null ? 0 : c338750D9q.hashCode()) * 31;
        ActivityVO activityVO = this.activityVO;
        int iHashCode2 = (((((((((((((((((((iHashCode + (activityVO == null ? 0 : activityVO.hashCode())) * 31) + (this.isLoadingMore ? 1231 : 1237)) * 31) + (this.hasMore ? 1231 : 1237)) * 31) + this.headerList.hashCode()) * 31) + this.guessULikeList.hashCode()) * 31) + this.firstLoadGuessULikeResourceCardList.hashCode()) * 31) + (this.isRecommendUpdateRequest ? 1231 : 1237)) * 31) + (this.isResourceCardLoaded ? 1231 : 1237)) * 31) + this.cardList.hashCode()) * 31) + this.topicCardPosition) * 31;
        C0DHV c0dhv = this.mallDivertResourceCard;
        int iHashCode3 = (((iHashCode2 + (c0dhv == null ? 0 : c0dhv.hashCode())) * 31) + (this.isFloatMallIconVisible ? 1231 : 1237)) * 31;
        C0DHV c0dhv2 = this.searchCard;
        int iHashCode4 = (iHashCode3 + (c0dhv2 == null ? 0 : c0dhv2.hashCode())) * 31;
        List<C0DE8> list = this.goodPriceCards;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<C0DE8> list2 = this.goodPriceStrips;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.removeGoodPriceCardByProdId;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ProductFeedState(navBtnVO=" + this.navBtnVO + ", activityVO=" + this.activityVO + ", isLoadingMore=" + this.isLoadingMore + ", hasMore=" + this.hasMore + ", headerList=" + this.headerList + ", guessULikeList=" + this.guessULikeList + ", firstLoadGuessULikeResourceCardList=" + this.firstLoadGuessULikeResourceCardList + ", isRecommendUpdateRequest=" + this.isRecommendUpdateRequest + ", isResourceCardLoaded=" + this.isResourceCardLoaded + ", cardList=" + this.cardList + ", topicCardPosition=" + this.topicCardPosition + ", mallDivertResourceCard=" + this.mallDivertResourceCard + ", isFloatMallIconVisible=" + this.isFloatMallIconVisible + ", searchCard=" + this.searchCard + ", goodPriceCards=" + this.goodPriceCards + ", goodPriceStrips=" + this.goodPriceStrips + ", removeGoodPriceCardByProdId=" + this.removeGoodPriceCardByProdId + ')';
    }

    public final ActivityVO getActivityVO() {
        return this.activityVO;
    }

    public final List<C0DE8> getCardList() {
        return this.cardList;
    }

    public final List<C0DE8> getFirstLoadGuessULikeResourceCardList() {
        return this.firstLoadGuessULikeResourceCardList;
    }

    public final List<C0DE8> getGoodPriceCards() {
        return this.goodPriceCards;
    }

    public final List<C0DE8> getGoodPriceStrips() {
        return this.goodPriceStrips;
    }

    public final List<C0DE8> getGuessULikeList() {
        return this.guessULikeList;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<Object> getHeaderList() {
        return this.headerList;
    }

    public final C0DHV getMallDivertResourceCard() {
        return this.mallDivertResourceCard;
    }

    public final C338750D9q getNavBtnVO() {
        return this.navBtnVO;
    }

    public final String getRemoveGoodPriceCardByProdId() {
        return this.removeGoodPriceCardByProdId;
    }

    public final C0DHV getSearchCard() {
        return this.searchCard;
    }

    public final int getTopicCardPosition() {
        return this.topicCardPosition;
    }

    public final boolean isFloatMallIconVisible() {
        return this.isFloatMallIconVisible;
    }

    public final boolean isLoadingMore() {
        return this.isLoadingMore;
    }

    public final boolean isRecommendUpdateRequest() {
        return this.isRecommendUpdateRequest;
    }

    public final boolean isResourceCardLoaded() {
        return this.isResourceCardLoaded;
    }

    public ProductFeedState() {
        this(null, null, false, true, CollectionsKt__CollectionsKt.emptyList(), new ArrayList(), new ArrayList(), false, false, new ArrayList(), -1, null, false, null, null, null, null);
    }

    public ProductFeedState(C338750D9q c338750D9q, ActivityVO activityVO, boolean z, boolean z2, List<? extends Object> headerList, List<C0DE8> guessULikeList, List<C0DE8> firstLoadGuessULikeResourceCardList, boolean z3, boolean z4, List<C0DE8> cardList, int i, C0DHV c0dhv, boolean z5, C0DHV c0dhv2, List<C0DE8> list, List<C0DE8> list2, String str) {
        Intrinsics.checkNotNullParameter(headerList, "headerList");
        Intrinsics.checkNotNullParameter(guessULikeList, "guessULikeList");
        Intrinsics.checkNotNullParameter(firstLoadGuessULikeResourceCardList, "firstLoadGuessULikeResourceCardList");
        Intrinsics.checkNotNullParameter(cardList, "cardList");
        this.navBtnVO = c338750D9q;
        this.activityVO = activityVO;
        this.isLoadingMore = z;
        this.hasMore = z2;
        this.headerList = headerList;
        this.guessULikeList = guessULikeList;
        this.firstLoadGuessULikeResourceCardList = firstLoadGuessULikeResourceCardList;
        this.isRecommendUpdateRequest = z3;
        this.isResourceCardLoaded = z4;
        this.cardList = cardList;
        this.topicCardPosition = i;
        this.mallDivertResourceCard = c0dhv;
        this.isFloatMallIconVisible = z5;
        this.searchCard = c0dhv2;
        this.goodPriceCards = list;
        this.goodPriceStrips = list2;
        this.removeGoodPriceCardByProdId = str;
    }
}

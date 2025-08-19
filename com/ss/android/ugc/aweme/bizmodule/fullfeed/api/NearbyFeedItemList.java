package com.ss.android.ugc.aweme.bizmodule.fullfeed.api;

import X.C976610bPc;
import X.C976630bPe;
import X.C976640bPf;
import X.C978060bRx;
import X.InterfaceC975820bOL;
import android.util.SparseArray;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyLifeExp;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.ItemComments;
import com.ss.android.ugc.aweme.feed.model.ad.AdNearbyCardStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLocalRecommendCard;
import com.ss.android.ugc.aweme.poi.model.NearbyPoiLynxCardStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedItemList extends FeedItemList implements InterfaceC975820bOL {

    @SerializedName("ad_card")
    public AdNearbyCardStruct adNearbyCardStruct;
    public AtomicTaskConfig atomicTaskConfig;

    @SerializedName("comments_list_on_cover")
    public final List<ItemComments> commentsListOnCover;

    @SerializedName("delivery_info")
    public String deliveryInfo;

    @SerializedName("diamond_card_list")
    public List<C976630bPe> diamondCardList;

    @SerializedName("card_info")
    public List<NearbyC2DynamicCard> dynamicCardList;

    @SerializedName("end_toast")
    public final String endToast;
    public C976610bPc feedConfig;
    public C978060bRx feedControlInfo;

    @SerializedName("feed_debug_filter")
    public String feedDebugFilterText;

    @SerializedName("feed_tab_config")
    public FeedTabConfig feedTabConfig;

    @SerializedName("nearby_life_exp")
    public NearbyLifeExp mNearbyLifeExp;

    @SerializedName("mob")
    public String mobData;

    @SerializedName("recommend_card")
    public final NearbyLocalRecommendCard recommendCards;

    @SerializedName("server_latency")
    public String serverLatency;

    @SerializedName("nearby_type")
    public Integer nearbyFeedType = 0;

    @SerializedName("poi_lynx_card_list")
    public final List<NearbyPoiLynxCardStruct> poiLynxCards = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("card_list")
    public List<C976630bPe> cardList = new ArrayList();
    public final SparseArray<CardFrameAttr> cardFrameAttrsList = new SparseArray<>();
    public final SparseArray<CardFrameAttr> feedFrameAttrsList = new SparseArray<>();
    public final Map<Integer, C976640bPf> feedShowStyleList = new LinkedHashMap();
    public final SparseArray<CardFrameAttr> dynamicCardFrameAttrsList = new SparseArray<>();
    public final Map<String, String> mParameters = new HashMap();

    public final List<ItemComments> commentsListOnCover() {
        return this.commentsListOnCover;
    }

    public final AdNearbyCardStruct getAdNearbyCardStruct() {
        return this.adNearbyCardStruct;
    }

    public final AtomicTaskConfig getAtomicTaskConfig() {
        return this.atomicTaskConfig;
    }

    public final SparseArray<CardFrameAttr> getCardFrameAttrsList() {
        return this.cardFrameAttrsList;
    }

    public final List<C976630bPe> getCardList() {
        return this.cardList;
    }

    public final List<ItemComments> getCommentsListOnCover() {
        return this.commentsListOnCover;
    }

    public final String getDeliveryInfo() {
        return this.deliveryInfo;
    }

    public final List<C976630bPe> getDiamondCardList() {
        return this.diamondCardList;
    }

    public final SparseArray<CardFrameAttr> getDynamicCardFrameAttrsList() {
        return this.dynamicCardFrameAttrsList;
    }

    public final List<NearbyC2DynamicCard> getDynamicCardList() {
        return this.dynamicCardList;
    }

    public final C976610bPc getFeedConfig() {
        return this.feedConfig;
    }

    public final C978060bRx getFeedControlInfo() {
        return this.feedControlInfo;
    }

    public final String getFeedDebugFilterText() {
        return this.feedDebugFilterText;
    }

    public final String getFeedEndToast() {
        return this.endToast;
    }

    public final SparseArray<CardFrameAttr> getFeedFrameAttrsList() {
        return this.feedFrameAttrsList;
    }

    public final Map<Integer, C976640bPf> getFeedShowStyleList() {
        return this.feedShowStyleList;
    }

    public final FeedTabConfig getFeedTabConfig() {
        return this.feedTabConfig;
    }

    public final NearbyLocalRecommendCard getLocalRecommendCard() {
        return this.recommendCards;
    }

    public final NearbyLifeExp getMNearbyLifeExp() {
        return this.mNearbyLifeExp;
    }

    public final Map<String, String> getMParameters() {
        return this.mParameters;
    }

    public final String getMobData() {
        return this.mobData;
    }

    public final List<NearbyC2DynamicCard> getNearbyC2DynamicCardList() {
        return this.dynamicCardList;
    }

    public final List<NearbyPoiLynxCardStruct> getPoiLynxCard() {
        return this.poiLynxCards;
    }

    public final String getServerLatency() {
        return this.serverLatency;
    }

    public final void setAtomicTaskConfig(AtomicTaskConfig atomicTaskConfig) {
        this.atomicTaskConfig = atomicTaskConfig;
    }

    public final void setCardList(List<C976630bPe> list) {
        this.cardList = list;
    }

    public final void setDeliveryInfo(String str) {
        this.deliveryInfo = str;
    }

    public final void setDiamondCardList(List<C976630bPe> list) {
        this.diamondCardList = list;
    }

    public final void setDynamicCardList(List<NearbyC2DynamicCard> list) {
        this.dynamicCardList = list;
    }

    public final void setFeedConfig(C976610bPc c976610bPc) {
        this.feedConfig = c976610bPc;
    }

    public final void setFeedControlInfo(C978060bRx c978060bRx) {
        this.feedControlInfo = c978060bRx;
    }

    public final void setFeedDebugFilterText(String str) {
        this.feedDebugFilterText = str;
    }

    public final void setFeedTabConfig(FeedTabConfig feedTabConfig) {
        this.feedTabConfig = feedTabConfig;
    }

    public final void setMNearbyLifeExp(NearbyLifeExp nearbyLifeExp) {
        this.mNearbyLifeExp = nearbyLifeExp;
    }

    public final void setMobData(String str) {
        this.mobData = str;
    }

    public final void setServerLatency(String str) {
        this.serverLatency = str;
    }

    @Override // X.InterfaceC975820bOL
    public void setParameters(Map<String, String> parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.mParameters.clear();
        this.mParameters.putAll(parameters);
    }
}

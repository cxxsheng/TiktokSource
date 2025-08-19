package com.ss.android.ugc.aweme.discover.model;

import android.view.View;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.model.commodity.aladdin.AladdinInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponIndustry;
import com.ss.android.ugc.aweme.discover.model.commodity.coupon.CouponInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.UpdateSelect;
import com.ss.android.ugc.aweme.discover.model.commodity.selects.SelectsInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchAggregateCommodity implements Serializable, Cloneable {
    public static final Companion Companion = new Companion();
    public transient CommodityJumpParams a;

    @SerializedName("ad_goods_list")
    public List<SearchCommodityAdGoodsInfo> adGoodsList;

    @SerializedName("ad_image_list")
    public List<SearchCommodityAdGraphics> adImageList;

    @SerializedName("aladdin_info")
    public AladdinInfo aladdinInfo;

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("raw_ad_data")
    public AwemeRawAd awemeRawAd;
    public transient String b;
    public boolean bannerNeedAnim;

    @SerializedName("btm_source_token")
    public String btmSourceToken;
    public transient String c;

    @SerializedName("card_biz_info")
    public Map<String, ? extends Object> cardBizInfo;

    @SerializedName("card_protocol_type")
    public CardProtocolType cardProtocolType;

    @SerializedName("card_title")
    public CardTitle cardTitle;

    @SerializedName("product_info")
    public Commodity commodity;

    @SerializedName("common_card_info")
    public String commonCardInfo;

    @SerializedName("common_raw_data")
    public String commonRawData;

    @SerializedName("content_tag")
    public VideoTag contentTag;

    @SerializedName("control_info")
    public SearchShopWindowControlInfo controlInfo;

    @SerializedName("corrected_query")
    public String correctQuery;

    @SerializedName("coupon_industry")
    public CouponIndustry couponIndustry;

    @SerializedName("coupon_info")
    public CouponInfo couponInfo;
    public transient Function1<? super View, Unit> d;

    @SerializedName("doc_id")
    public long docId;

    @SerializedName("doc_type")
    public int docType;
    public DynamicCardData dynamicCardData;

    @SerializedName("dynamic_patch")
    public SearchCommodityDynamicPatch dynamicPatch;
    public transient String e;
    public transient String f;

    @SerializedName("feed_box_banner")
    public FeedBoxBanner feedBanner;

    @SerializedName("feedback_info")
    public SearchClickLinkConfig feedbackConfig;

    @SerializedName("floor_header_style")
    public Integer floorHeaderStyle;
    public transient int g;
    public GoodsCardFrameStruct goodsCardFrameStruct;
    public String groupId;

    @SerializedName("guide_search_wordsv2")
    public GuideSearchWordsV2 guideSearchWordsV2;
    public transient boolean h;

    @SerializedName("ignore_rank")
    public boolean ignoreRank;

    @SerializedName("instant_location_card")
    public final InstantAddressInfo instantLocationCard;

    @SerializedName("is_jump_to_product_detail")
    public boolean isJumpToProductDetail;
    public Boolean isPreBindData;
    public boolean isReportShow;
    public String keyId;

    @SerializedName("level")
    public String level;

    @SerializedName("live_inner_shop_card_type")
    public final int liveInnerShopCardType;

    @SerializedName("live_inner_shop_info")
    public final LiveInnerShopInfo liveInnerShopInfo;

    @SerializedName("live_inner_window_info")
    public final LiveInnerWindowInfo liveInnerWindowInfo;

    @SerializedName("log_info")
    public Map<String, ? extends Object> logInfo;
    public LogPbBean logPbBean;

    @SerializedName("order_info")
    public OrderInfo orderInfo;
    public String rawPic;

    @SerializedName("words_query_record")
    public RecommendWordMob recommendWordMob;

    @SerializedName("ref_id")
    public String refId;

    @SerializedName("related_word_list")
    public List<? extends RelatedSearchWordItem> relatedWordList;

    @SerializedName("result_type")
    public Integer resultType;

    @SerializedName("rs_card_business_type")
    public String rsCardBusinessType;
    public String searchCoord;
    public String searchKeyword;

    @SerializedName("seed_info")
    public SeedInfo seedInfo;

    @SerializedName("select_info")
    public SelectInfo selectInfo;
    public SelectsInfo selectsInfo;

    @SerializedName("style_type")
    public int styleType;

    @SerializedName("tag_info")
    public HashTag tagInfo;

    @SerializedName("text_info")
    public CommodityText textInfo;

    @SerializedName("ui_info")
    public CommodityUIInfo uiInfo;

    @SerializedName("update_select")
    public UpdateSelect updateSelect;

    @SerializedName("users")
    public List<? extends SearchUser> users;

    @SerializedName("version")
    public int version;

    @SerializedName("event_log")
    public String eventLog = "";

    @SerializedName("is_auto_play")
    public Boolean isAutoPlay = Boolean.TRUE;

    @SerializedName("need_play_finish")
    public Boolean needPlayFinish = Boolean.FALSE;

    @SerializedName("should_show_sku_panel")
    public boolean shouldShowSkuPanel = true;
    public String buttonType = "";
    public String enterMethod = "";

    @SerializedName("show_on_style")
    public List<String> supporTypes = CollectionsKt__CollectionsKt.mutableListOf("double");

    @SerializedName("show_format_lynx")
    public Integer showFormat = 0;
    public int rankInSubList = -1;
    public int totalCountInParent = -1;
    public int parentRank = -1;
    public int rank = -1;

    @SerializedName("correct_level")
    public int correctLevel = 2;

    public static final class Companion {
    }

    @Deprecated(message = "旧版筛选的结构，已废弃。实验的对照组，所以暂时还保留")
    public static /* synthetic */ void getSelectsInfo$annotations() {
    }

    public final List<SearchCommodityAdGoodsInfo> getAdGoodsList() {
        return this.adGoodsList;
    }

    public final List<SearchCommodityAdGraphics> getAdImageList() {
        return this.adImageList;
    }

    public final AladdinInfo getAladdinInfo() {
        return this.aladdinInfo;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final AwemeRawAd getAwemeRawAd() {
        return this.awemeRawAd;
    }

    public final boolean getBannerNeedAnim() {
        return this.bannerNeedAnim;
    }

    public final String getBtmSourceToken() {
        return this.btmSourceToken;
    }

    public final String getButtonType() {
        return this.buttonType;
    }

    public final Map<String, Object> getCardBizInfo() {
        return this.cardBizInfo;
    }

    public final CardProtocolType getCardProtocolType() {
        return this.cardProtocolType;
    }

    public final CardTitle getCardTitle() {
        return this.cardTitle;
    }

    public final Commodity getCommodity() {
        return this.commodity;
    }

    public final CommodityJumpParams getCommodityJumpParams() {
        return this.a;
    }

    public final String getCommonCardInfo() {
        return this.commonCardInfo;
    }

    public final String getCommonRawData() {
        return this.commonRawData;
    }

    public final VideoTag getContentTag() {
        return this.contentTag;
    }

    public final SearchShopWindowControlInfo getControlInfo() {
        return this.controlInfo;
    }

    public final int getCorrectLevel() {
        return this.correctLevel;
    }

    public final String getCorrectQuery() {
        return this.correctQuery;
    }

    public final CouponIndustry getCouponIndustry() {
        return this.couponIndustry;
    }

    public final CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public final String getCurrentSearchId() {
        return this.b;
    }

    public final long getDocId() {
        return this.docId;
    }

    public final int getDocType() {
        return this.docType;
    }

    public final DynamicCardData getDynamicCardData() {
        return this.dynamicCardData;
    }

    public final SearchCommodityDynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEventLog() {
        return this.eventLog;
    }

    public final FeedBoxBanner getFeedBanner() {
        return this.feedBanner;
    }

    public final SearchClickLinkConfig getFeedbackConfig() {
        return this.feedbackConfig;
    }

    public final Integer getFloorHeaderStyle() {
        return this.floorHeaderStyle;
    }

    public final GoodsCardFrameStruct getGoodsCardFrameStruct() {
        return this.goodsCardFrameStruct;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final GuideSearchWordsV2 getGuideSearchWordsV2() {
        return this.guideSearchWordsV2;
    }

    public final boolean getHasSideBar() {
        return this.h;
    }

    public final boolean getIgnoreRank() {
        return this.ignoreRank;
    }

    public final InstantAddressInfo getInstantLocationCard() {
        return this.instantLocationCard;
    }

    public final String getKeyId() {
        return this.keyId;
    }

    public final String getLevel() {
        return this.level;
    }

    public final int getLiveInnerShopCardType() {
        return this.liveInnerShopCardType;
    }

    public final LiveInnerShopInfo getLiveInnerShopInfo() {
        return this.liveInnerShopInfo;
    }

    public final LiveInnerWindowInfo getLiveInnerWindowInfo() {
        return this.liveInnerWindowInfo;
    }

    public final Function1<View, Unit> getLoadMoreFunction() {
        return this.d;
    }

    public final Map<String, Object> getLogInfo() {
        return this.logInfo;
    }

    public final LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public final Boolean getNeedPlayFinish() {
        return this.needPlayFinish;
    }

    public final OrderInfo getOrderInfo() {
        return this.orderInfo;
    }

    public final int getParentRank() {
        return this.parentRank;
    }

    public final int getRank() {
        return this.rank;
    }

    public final int getRankInSubList() {
        return this.rankInSubList;
    }

    public final String getRawPic() {
        return this.rawPic;
    }

    public final RecommendWordMob getRecommendWordMob() {
        return this.recommendWordMob;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final List<RelatedSearchWordItem> getRelatedWordList() {
        return this.relatedWordList;
    }

    public final int getResultFrom() {
        return this.g;
    }

    public final Integer getResultType() {
        return this.resultType;
    }

    public final String getRsCardBusinessType() {
        return this.rsCardBusinessType;
    }

    public final String getSearchChannel() {
        return this.e;
    }

    public final String getSearchCoord() {
        return this.searchCoord;
    }

    public final String getSearchEntrance() {
        return this.f;
    }

    public final String getSearchKeyword() {
        return this.searchKeyword;
    }

    public final String getSectionId() {
        return this.c;
    }

    public final SeedInfo getSeedInfo() {
        return this.seedInfo;
    }

    public final SelectInfo getSelectInfo() {
        return this.selectInfo;
    }

    public final SelectsInfo getSelectsInfo() {
        return this.selectsInfo;
    }

    public final boolean getShouldShowSkuPanel() {
        return this.shouldShowSkuPanel;
    }

    public final Integer getShowFormat() {
        return this.showFormat;
    }

    public final int getStyleType() {
        return this.styleType;
    }

    public final List<String> getSupporTypes() {
        return this.supporTypes;
    }

    public final HashTag getTagInfo() {
        return this.tagInfo;
    }

    public final CommodityText getTextInfo() {
        return this.textInfo;
    }

    public final int getTotalCountInParent() {
        return this.totalCountInParent;
    }

    public final CommodityUIInfo getUiInfo() {
        return this.uiInfo;
    }

    public final UpdateSelect getUpdateSelect() {
        return this.updateSelect;
    }

    public final List<SearchUser> getUsers() {
        return this.users;
    }

    public final int getVersion() {
        return this.version;
    }

    public final Boolean isAutoPlay() {
        return this.isAutoPlay;
    }

    public final boolean isJumpToProductDetail() {
        return this.isJumpToProductDetail;
    }

    public final Boolean isPreBindData() {
        return this.isPreBindData;
    }

    public final boolean isReportShow() {
        return this.isReportShow;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public SearchAggregateCommodity m822clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity");
        return (SearchAggregateCommodity) objClone;
    }

    public final void setAdGoodsList(List<SearchCommodityAdGoodsInfo> list) {
        this.adGoodsList = list;
    }

    public final void setAdImageList(List<SearchCommodityAdGraphics> list) {
        this.adImageList = list;
    }

    public final void setAladdinInfo(AladdinInfo aladdinInfo) {
        this.aladdinInfo = aladdinInfo;
    }

    public final void setAutoPlay(Boolean bool) {
        this.isAutoPlay = bool;
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setAwemeRawAd(AwemeRawAd awemeRawAd) {
        this.awemeRawAd = awemeRawAd;
    }

    public final void setBannerNeedAnim(boolean z) {
        this.bannerNeedAnim = z;
    }

    public final void setBtmSourceToken(String str) {
        this.btmSourceToken = str;
    }

    public final void setCardBizInfo(Map<String, ? extends Object> map) {
        this.cardBizInfo = map;
    }

    public final void setCardProtocolType(CardProtocolType cardProtocolType) {
        this.cardProtocolType = cardProtocolType;
    }

    public final void setCardTitle(CardTitle cardTitle) {
        this.cardTitle = cardTitle;
    }

    public final void setCommodity(Commodity commodity) {
        this.commodity = commodity;
    }

    public final void setCommodityJumpParams(CommodityJumpParams commodityJumpParams) {
        this.a = commodityJumpParams;
    }

    public final void setCommonCardInfo(String str) {
        this.commonCardInfo = str;
    }

    public final void setCommonRawData(String str) {
        this.commonRawData = str;
    }

    public final void setContentTag(VideoTag videoTag) {
        this.contentTag = videoTag;
    }

    public final void setControlInfo(SearchShopWindowControlInfo searchShopWindowControlInfo) {
        this.controlInfo = searchShopWindowControlInfo;
    }

    public final void setCorrectLevel(int i) {
        this.correctLevel = i;
    }

    public final void setCorrectQuery(String str) {
        this.correctQuery = str;
    }

    public final void setCouponIndustry(CouponIndustry couponIndustry) {
        this.couponIndustry = couponIndustry;
    }

    public final void setCouponInfo(CouponInfo couponInfo) {
        this.couponInfo = couponInfo;
    }

    public final void setCurrentSearchId(String str) {
        this.b = str;
    }

    public final void setDocId(long j) {
        this.docId = j;
    }

    public final void setDocType(int i) {
        this.docType = i;
    }

    public final void setDynamicCardData(DynamicCardData dynamicCardData) {
        this.dynamicCardData = dynamicCardData;
    }

    public final void setDynamicPatch(SearchCommodityDynamicPatch searchCommodityDynamicPatch) {
        this.dynamicPatch = searchCommodityDynamicPatch;
    }

    public final void setEventLog(String str) {
        this.eventLog = str;
    }

    public final void setFeedBanner(FeedBoxBanner feedBoxBanner) {
        this.feedBanner = feedBoxBanner;
    }

    public final void setFeedbackConfig(SearchClickLinkConfig searchClickLinkConfig) {
        this.feedbackConfig = searchClickLinkConfig;
    }

    public final void setFloorHeaderStyle(Integer num) {
        this.floorHeaderStyle = num;
    }

    public final void setGoodsCardFrameStruct(GoodsCardFrameStruct goodsCardFrameStruct) {
        this.goodsCardFrameStruct = goodsCardFrameStruct;
    }

    public final void setGroupId(String str) {
        this.groupId = str;
    }

    public final void setGuideSearchWordsV2(GuideSearchWordsV2 guideSearchWordsV2) {
        this.guideSearchWordsV2 = guideSearchWordsV2;
    }

    public final void setHasSideBar(boolean z) {
        this.h = z;
    }

    public final void setIgnoreRank(boolean z) {
        this.ignoreRank = z;
    }

    public final void setJumpToProductDetail(boolean z) {
        this.isJumpToProductDetail = z;
    }

    public final void setKeyId(String str) {
        this.keyId = str;
    }

    public final void setLevel(String str) {
        this.level = str;
    }

    public final void setLoadMoreFunction(Function1<? super View, Unit> function1) {
        this.d = function1;
    }

    public final void setLogInfo(Map<String, ? extends Object> map) {
        this.logInfo = map;
    }

    public final void setLogPbBean(LogPbBean logPbBean) {
        this.logPbBean = logPbBean;
    }

    public final void setNeedPlayFinish(Boolean bool) {
        this.needPlayFinish = bool;
    }

    public final void setOrderInfo(OrderInfo orderInfo) {
        this.orderInfo = orderInfo;
    }

    public final void setParentRank(int i) {
        this.parentRank = i;
    }

    public final void setPreBindData(Boolean bool) {
        this.isPreBindData = bool;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setRankInSubList(int i) {
        this.rankInSubList = i;
    }

    public final void setRawPic(String str) {
        this.rawPic = str;
    }

    public final void setRecommendWordMob(RecommendWordMob recommendWordMob) {
        this.recommendWordMob = recommendWordMob;
    }

    public final void setRefId(String str) {
        this.refId = str;
    }

    public final void setRelatedWordList(List<? extends RelatedSearchWordItem> list) {
        this.relatedWordList = list;
    }

    public final void setReportShow(boolean z) {
        this.isReportShow = z;
    }

    public final void setResultFrom(int i) {
        this.g = i;
    }

    public final void setResultType(Integer num) {
        this.resultType = num;
    }

    public final void setRsCardBusinessType(String str) {
        this.rsCardBusinessType = str;
    }

    public final void setSearchChannel(String str) {
        this.e = str;
    }

    public final void setSearchCoord(String str) {
        this.searchCoord = str;
    }

    public final void setSearchEntrance(String str) {
        this.f = str;
    }

    public final void setSearchKeyword(String str) {
        this.searchKeyword = str;
    }

    public final void setSectionId(String str) {
        this.c = str;
    }

    public final void setSeedInfo(SeedInfo seedInfo) {
        this.seedInfo = seedInfo;
    }

    public final void setSelectInfo(SelectInfo selectInfo) {
        this.selectInfo = selectInfo;
    }

    public final void setSelectsInfo(SelectsInfo selectsInfo) {
        this.selectsInfo = selectsInfo;
    }

    public final void setShouldShowSkuPanel(boolean z) {
        this.shouldShowSkuPanel = z;
    }

    public final void setShowFormat(Integer num) {
        this.showFormat = num;
    }

    public final void setStyleType(int i) {
        this.styleType = i;
    }

    public final void setSupporTypes(List<String> list) {
        this.supporTypes = list;
    }

    public final void setTagInfo(HashTag hashTag) {
        this.tagInfo = hashTag;
    }

    public final void setTextInfo(CommodityText commodityText) {
        this.textInfo = commodityText;
    }

    public final void setTotalCountInParent(int i) {
        this.totalCountInParent = i;
    }

    public final void setUiInfo(CommodityUIInfo commodityUIInfo) {
        this.uiInfo = commodityUIInfo;
    }

    public final void setUpdateSelect(UpdateSelect updateSelect) {
        this.updateSelect = updateSelect;
    }

    public final void setUsers(List<? extends SearchUser> list) {
        this.users = list;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public final void setButtonType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.buttonType = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }
}

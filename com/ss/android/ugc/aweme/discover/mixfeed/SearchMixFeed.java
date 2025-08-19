package com.ss.android.ugc.aweme.discover.mixfeed;

import X.AbstractC881080Yad;
import X.AnonymousClass0349;
import X.C01LS;
import X.C0UE3;
import X.C0UE4;
import X.C0Y1F;
import X.C0YOR;
import X.C0YOT;
import X.C0YXZ;
import X.C0YYE;
import X.C1193230h30;
import X.C3264018h;
import X.C709902j8;
import X.C869910Xxi;
import X.C874810YDk;
import X.C877410YNk;
import X.C886900Yk1;
import X.C887700YlJ;
import X.C887710YlK;
import X.C887730YlM;
import X.C887790YlS;
import X.InterfaceC1204960hLv;
import X.InterfaceC869200XwZ;
import X.InterfaceC887750YlO;
import X.InterfaceC888570Ymi;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.patch.PatchElement;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdVideoBrandExperiment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdData;
import com.ss.android.ugc.aweme.commercialize.model.SearchCommerceInfoStruct;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.alading.SearchSpot;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchDslSimplify;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.MixCommentInfo;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.SearchCarBrandAladdin;
import com.ss.android.ugc.aweme.discover.model.SearchCarModelAladdin;
import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchHomeStay;
import com.ss.android.ugc.aweme.discover.model.SearchMixCommodityData;
import com.ss.android.ugc.aweme.discover.model.SearchMovie;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdin;
import com.ss.android.ugc.aweme.discover.model.SearchOperationInfo;
import com.ss.android.ugc.aweme.discover.model.SearchPoi;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.SearchXiGuaVideo;
import com.ss.android.ugc.aweme.discover.model.SubSearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendShowStatus;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.newfollow.model.Article;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.FoldableData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDynamicDividerFixForCdnStatusExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLayoutTypeExp;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.gson.OrgJSONObjectAdapter;
import com.ss.android.ugc.aweme.search.model.CardProtocalStruct;
import com.ss.android.ugc.aweme.search.model.ISearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.SearchCardTypeId;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.search.model.SearchPrefetchResource;
import com.ss.android.ugc.aweme.search.model.SearchWeakLiveAladdin;
import com.ss.android.ugc.aweme.search.model.card.FeedbackData;
import com.ss.android.ugc.aweme.search.model.card.HostData;
import com.ss.android.ugc.aweme.search.model.card.IChannelLogData;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.ss.ugc.android.cachalot.api.ICommonSubBusinessData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class SearchMixFeed extends BaseFlowFeed implements C0UE4, C0UE3, ISearchData, C0YXZ, IChannelLogData, FeedbackData, InterfaceC888570Ymi, C0YYE, ICommonSubBusinessData, ISearchPrefetchResource, InterfaceC1204960hLv {

    @SerializedName("conversation_info")
    public AiConversationSearchInfo _conversationInfo;
    public transient int actualItemCount;

    @SerializedName("ad_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public SearchAdData adData;
    public String adInfoList;

    @SerializedName("ad_module_info")
    public C0YOR adModuleInfo;

    @SerializedName("ala_src")
    public String alaSrc;

    @SerializedName("article_list")
    public List<Article> articleList;

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("aweme_mix_info")
    public SearchAwemeMixStruct awemeMixInfo;

    @SerializedName("business_data")
    public BusinessDataItem businessData;
    public int cardColumnNumber;

    @SerializedName("card_type_id")
    public SearchCardTypeId cardExtra;
    public boolean cardHeightPosted;

    @SerializedName("card_id")
    public String cardId;
    public transient int cardType;

    @SerializedName("challenge_list")
    public List<SearchChallenge> challengeList;
    public ChannelLogData channelLogData;
    public int chunkResultStatus;

    @SerializedName("comment_list")
    public List<Comment> commentList;

    @SerializedName("commerce_info")
    public List<SearchCommerceInfoStruct> commerceInfoList;
    public List<SearchCommodityAwemeExtra> commodityList;

    @SerializedName("common_aladdin")
    public CommonAladdin commonAladdin;
    public ReadableMap commonData;
    public Task<SearchMixFeedList> completedDataRequestTask;
    public String customContent;

    @SerializedName("data")
    public Data data;

    @Expose(deserialize = false, serialize = false)
    public transient Map<Object, Set<String>> dirtyFields;

    @SerializedName("doc_id")
    public String docId;

    @SerializedName("doc_type")
    public int docType;
    public transient int doubleColumnLayoutType;

    @SerializedName("double_column_search_query")
    public String doubleColumnSearchQuery;
    public transient C886900Yk1 doublePopularRecommendData;

    @SerializedName("dynamic_patch")
    public SearchDynamicPatch dynamicPatch;

    @SerializedName("extra_info")
    public ExtraInfo extraInfo;

    @SerializedName("feature_account_title")
    public String featuredAccountTitle;

    @SerializedName("type")
    public int feedType;

    @SerializedName("feedback")
    public C869910Xxi feedback;

    @SerializedName("fold_id")
    public String foldId;

    @SerializedName("foldable_data")
    public FoldableData foldableData;

    @SerializedName("fp")
    public String fp;
    public transient boolean fromChunk;
    public String groupFp;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("has_more_goods")
    public boolean hasMoreCommodity;

    @SerializedName("has_top_user")
    public boolean hasTopUser;
    public HostData hostDataF;

    @SerializedName("hotspot_info")
    public SearchSpot hotSpot;

    @SerializedName("impression_server_log")
    public JsonObject impressionServerLog;
    public String inFeedAwemeId;

    @SerializedName("is_fold")
    public Boolean isFold;
    public boolean isShowContinuePop;

    @SerializedName("view_more")
    public boolean isShowViewMore;

    @SerializedName("is_simple_json")
    public boolean isSimpleJson;

    @SerializedName("item_pitaya_param")
    @JsonAdapter(OrgJSONObjectAdapter.class)
    public JSONObject itemPitayaParam;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String liveTitle;
    public ReadableMap logExtraFromHorizontal;
    public String mCardIdInOut;

    @SerializedName("card_protocal_struct")
    public CardProtocalStruct mCardProtocalStruct;
    public transient AbstractC881080Yad mCardStatusContext;
    public boolean mCommentExpand;

    @SerializedName("deduplication_config")
    public DeduplicationConfig mDeduplicationConfig;

    @SerializedName("hotel_info")
    public SearchHomeStay mHomeStay;
    public boolean mIsFullSpan;
    public int mLayoutType;

    @SerializedName("log_control")
    public LogControl mLogControl;
    public LogPbBean mLogPbBean;

    @SerializedName("comment_info")
    public MixCommentInfo mMixCommentInfo;
    public Map<String, String> mParentLayoutInfo;

    @SerializedName("words_query_record")
    public RecommendWordMob mRecommendWordMob;

    @SerializedName("prefetch_resource")
    public SearchPrefetchResource mSearchPrefetchResource;

    @SerializedName("micro_app_info")
    public MicroAppInfo miniAppInfo;

    @SerializedName("module_list")
    public AnonymousClass0349 moduleList;

    @SerializedName("movie_info")
    public SearchMovie movieInfo;

    @SerializedName("music_list")
    public List<Music> musicLists;
    public boolean needDivider;
    public boolean needDoubleColumnPlayGuide;
    public boolean needDoubleColumnUpperDivider;

    @SerializedName("need_save_history")
    public int needSaveHistory;
    public boolean needSkipRank;
    public transient boolean needToBeSupplied;

    @SerializedName("offset")
    public int offset;

    @SerializedName("activity_info")
    public SearchOperationInfo operation;

    @SerializedName("ops")
    public PatchElement ops;
    public int page;
    public int parentRank;

    @SerializedName("photo_template")
    public C887700YlJ photoTemplateAladdin;

    @SerializedName("pitaya_doc_feature")
    public JsonObject pitayaDocFeature;

    @SerializedName("poi_info_list")
    public List<SearchPoi> poiList;
    public transient PopularRecommendData popularRecommendData;
    public transient PopularRecommendShowStatus popularRecommendShowStatus;

    @SerializedName("props")
    public C887710YlK propsAladdin;

    @SerializedName("provider_doc_id")
    public long providerDocId;

    @SerializedName("questionnaire_info")
    public SearchDynamicPatch questionnaireInfo;
    public int rank;
    public int rankInSubList;

    @SerializedName("recommend_title")
    public String recommendTitle;

    @SerializedName("relate_list")
    public C01LS relateList;

    @SerializedName("related_word_list")
    public List<RelatedSearchWordItem> relatedWordList;

    @SerializedName("car_brand")
    public SearchCarBrandAladdin searchCarBrandAladdin;

    @SerializedName("car_model")
    public SearchCarModelAladdin searchCarModelAladdin;

    @SerializedName("card_info")
    public C887790YlS searchCardInfo;
    public C874810YDk searchExtraInAweme;

    @SerializedName("goods_info")
    public SearchMixCommodityData searchMixCommodity;

    @SerializedName("music")
    public SearchMusicAladdin searchMusicAladdin;
    public String searchSource;

    @SerializedName("send_back")
    public String sendBack;

    @SerializedName("log_data")
    public Map<String, String> serverLogData;
    public int statusHistoryLynxCard;

    @SerializedName("sub_card_list")
    public List<SubSearchMixFeed> subList;

    @SerializedName("subcard_common_data")
    public Map<String, Object> subcardCommonData;
    public int totalCountInParent;
    public int traceIsChunk;
    public int traceIsRefresh;
    public int tracePosition;
    public String traceSource;

    @SerializedName("ui_info")
    public SearchCardUiInfo uiInfo;

    @SerializedName("user_list")
    public List<SearchUser> users;

    @SerializedName("waterfall_layout")
    public SearchMixFeed waterfallLayout;

    @SerializedName("collection_live")
    public SearchWeakLiveAladdin weakLiveAladdin;

    @SerializedName("with_bytesync")
    public boolean withByteSync;

    @SerializedName("xigua_video_list")
    public List<SearchXiGuaVideo> xiGuaVideoList;

    @Override // X.C0YYE
    public boolean enableCardQuality() {
        return true;
    }

    @Override // X.InterfaceC1204960hLv
    public boolean isUseClientStyle() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public boolean needUpdateComment() {
        return true;
    }

    public void setSaveHistory(int i) {
    }

    @Override // X.InterfaceC1204960hLv
    public void setUseClientStyle(boolean z) {
    }

    @Override // X.InterfaceC1204960hLv
    public Boolean checkIsFold() {
        return this.isFold;
    }

    public SearchAdData getAdData() {
        return this.adData;
    }

    public String getAdInfoList() {
        return this.adInfoList;
    }

    public C0YOR getAdModuleInfo() {
        return this.adModuleInfo;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public String getAlaSrc() {
        return this.alaSrc;
    }

    public List<Article> getArticleList() {
        return this.articleList;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public Aweme getAweme() {
        return this.aweme;
    }

    public int getCardColumnNumber() {
        return this.cardColumnNumber;
    }

    public String getCardId() {
        return this.cardId;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public String getCardIdInOut() {
        return this.mCardIdInOut;
    }

    public CardProtocalStruct getCardProtocalStruct() {
        return this.mCardProtocalStruct;
    }

    @Override // X.C0YYE
    public int getCardRankInSubList() {
        return this.rankInSubList;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public AbstractC881080Yad getCardStatusContext() {
        return this.mCardStatusContext;
    }

    @Override // X.C0YYE
    public int getCardTotalCountInParent() {
        return this.totalCountInParent;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public SearchCardTypeId getCardTypeId() {
        return this.cardExtra;
    }

    public SearchCardUiInfo getCardUiInfo() {
        return this.uiInfo;
    }

    public List<SearchChallenge> getChallengeList() {
        return this.challengeList;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public ChannelLogData getChannelLogData() {
        return this.channelLogData;
    }

    public MixCommentInfo getCommentInfo() {
        return this.mMixCommentInfo;
    }

    public List<SearchCommerceInfoStruct> getCommerceInfoList() {
        return this.commerceInfoList;
    }

    public CommonAladdin getCommonAladdin() {
        return this.commonAladdin;
    }

    public ReadableMap getCommonDataMap() {
        return this.commonData;
    }

    @Override // X.InterfaceC1204960hLv
    public AiConversationSearchInfo getConversationInfo() {
        return this._conversationInfo;
    }

    public String getCustomContent() {
        return this.customContent;
    }

    public Data getData() {
        return this.data;
    }

    public DeduplicationConfig getDeduplicationConfig() {
        return this.mDeduplicationConfig;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public int getDocType() {
        return this.docType;
    }

    public int getDoubleColumnLayoutType() {
        return this.doubleColumnLayoutType;
    }

    public SearchDynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    @Override // com.ss.ugc.android.cachalot.api.ICommonSubBusinessData
    public String getFp() {
        return this.fp;
    }

    public SearchHomeStay getHomeStayInfo() {
        return this.mHomeStay;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public HostData getHostData() {
        return this.hostDataF;
    }

    public SearchSpot getHotSpot() {
        return this.hotSpot;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public JsonObject getImpressionJsonObject() {
        return this.impressionServerLog;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public int getLayoutType() {
        return this.mLayoutType;
    }

    public String getLiveTitle() {
        return this.liveTitle;
    }

    public LogPbBean getLobPb() {
        return this.mLogPbBean;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public LogControl getLogControl() {
        return this.mLogControl;
    }

    public ReadableMap getLogExtraMap() {
        return this.logExtraFromHorizontal;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public LogPbBean getLogPbBean() {
        return this.mLogPbBean;
    }

    public MicroAppInfo getMiniAppInfo() {
        return this.miniAppInfo;
    }

    public AnonymousClass0349 getModuleList() {
        return this.moduleList;
    }

    public SearchMovie getMovieInfo() {
        return this.movieInfo;
    }

    public List<Music> getMusicLists() {
        return this.musicLists;
    }

    public boolean getNeedDoubleColumnPlayGuide() {
        return this.needDoubleColumnPlayGuide;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public boolean getNeedDoubleColumnUpperDivider() {
        return this.needDoubleColumnUpperDivider;
    }

    @Override // X.InterfaceC888570Ymi
    public boolean getNeedSkipRank() {
        return this.needSkipRank;
    }

    public SearchOperationInfo getOperationInfo() {
        return this.operation;
    }

    @Override // com.ss.ugc.android.cachalot.api.ICommonSubBusinessData
    public PatchElement getOps() {
        return this.ops;
    }

    public List<Comment> getOriginCommentList() {
        return this.commentList;
    }

    public int getOriginFeedType() {
        return this.feedType;
    }

    public Map<String, String> getParentLayoutInfo() {
        return this.mParentLayoutInfo;
    }

    public List<SearchPoi> getPoiList() {
        return this.poiList;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public PopularRecommendData getPopularRecommendData() {
        return this.popularRecommendData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public PopularRecommendShowStatus getPopularRecommendShowStatus() {
        return this.popularRecommendShowStatus;
    }

    @Override // com.ss.android.ugc.aweme.search.model.ISearchPrefetchResource
    public SearchPrefetchResource getPrefetchResource() {
        return this.mSearchPrefetchResource;
    }

    public SearchDynamicPatch getQuestionnaireInfo() {
        return this.questionnaireInfo;
    }

    public String getRecommendTitle() {
        return this.recommendTitle;
    }

    public RecommendWordMob getRecommendWordMob() {
        return this.mRecommendWordMob;
    }

    public C01LS getRelateList() {
        return this.relateList;
    }

    public List<RelatedSearchWordItem> getRelatedWordList() {
        return this.relatedWordList;
    }

    public SearchAwemeMixStruct getSearchAwemeMix() {
        return this.awemeMixInfo;
    }

    public SearchCarBrandAladdin getSearchCarBrandAladdin() {
        return this.searchCarBrandAladdin;
    }

    public SearchCarModelAladdin getSearchCarModelAladdin() {
        return this.searchCarModelAladdin;
    }

    public C887790YlS getSearchCardInfo() {
        return this.searchCardInfo;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.FeedbackData
    public InterfaceC869200XwZ getSearchCardInfo_() {
        return this.searchCardInfo;
    }

    @Override // X.C0YXZ
    public SearchDynamicPatch getSearchDynamicPatch() {
        return this.dynamicPatch;
    }

    public SearchMixCommodityData getSearchMixCommodityData() {
        return this.searchMixCommodity;
    }

    public SearchMusicAladdin getSearchMusicAladdin() {
        return this.searchMusicAladdin;
    }

    public String getSearchSource() {
        return this.searchSource;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public String getSendBackStr() {
        return this.sendBack;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData, com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public Map<String, String> getServerLogData() {
        return this.serverLogData;
    }

    @Deprecated(message = "SearchDslSimplify实验开启后，服务端将不再返回subList")
    public List<SubSearchMixFeed> getSubCard() {
        return this.subList;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public Map<String, Object> getSubcardCommonData() {
        return this.subcardCommonData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public SearchCardUiInfo getUIInfo() {
        return this.uiInfo;
    }

    public List<SearchUser> getUsers() {
        return this.users;
    }

    public SearchMixFeed getWaterfallLayout() {
        return this.waterfallLayout;
    }

    public SearchWeakLiveAladdin getWeakLiveAladdin() {
        return this.weakLiveAladdin;
    }

    public List<SearchXiGuaVideo> getXiGuaVideoList() {
        return this.xiGuaVideoList;
    }

    public boolean isCommentExpand() {
        return this.mCommentExpand;
    }

    public boolean isHasMoreCommodity() {
        return this.hasMoreCommodity;
    }

    public boolean isHasTopUser() {
        return this.hasTopUser;
    }

    public boolean isShowContinuePop() {
        return this.isShowContinuePop;
    }

    public boolean isShowViewMore() {
        return this.isShowViewMore;
    }

    @Override // X.InterfaceC1204960hLv
    public String obtainFoldId() {
        return this.foldId;
    }

    public String getGroupFp() {
        String str = this.groupFp;
        if (str == null) {
            return this.fp;
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.FeedbackData
    public SearchCardUiInfo getSearchCardUiInfo() {
        return getCardUiInfo();
    }

    public boolean isAweme() {
        if (this.feedType == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1204960hLv
    public boolean needSaveHistory() {
        if (this.needSaveHistory == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0YYE
    public SearchCardUiInfo obtainUiInfo() {
        return getCardUiInfo();
    }

    @Override // X.InterfaceC1204960hLv
    public String getConversationId() {
        AiConversationSearchInfo aiConversationSearchInfo = this._conversationInfo;
        if (aiConversationSearchInfo == null) {
            return null;
        }
        return aiConversationSearchInfo.getConversationId();
    }

    public String getFeaturedAccountTitle() {
        if (TextUtils.isEmpty(this.featuredAccountTitle)) {
            return "";
        }
        return this.featuredAccountTitle;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.FeedbackData
    public String getFeedbackUrl() {
        C869910Xxi c869910Xxi = this.feedback;
        if (c869910Xxi != null) {
            return c869910Xxi.LIZ();
        }
        return null;
    }

    public String getGeneralCardName() {
        SearchCardTypeId searchCardTypeId = this.cardExtra;
        if (searchCardTypeId == null) {
            return "";
        }
        return searchCardTypeId.getCardName();
    }

    public JSONObject getRawDataJsonInDynamicPatch() {
        SearchDynamicPatch searchDynamicPatch = this.dynamicPatch;
        if (searchDynamicPatch != null) {
            return searchDynamicPatch.getRawDataJson();
        }
        return null;
    }

    public boolean isFullScreenWidth() {
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo != null && searchCardUiInfo.getFullScreenWidth() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0YXZ
    public boolean isLynx() {
        if (this.feedType == 999) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public List<Comment> getCommentList() {
        Aweme aweme;
        if (this.commentList == null || (aweme = this.aweme) == null || !aweme.getAwemeControl().canShowComment()) {
            this.commentList = new ArrayList();
        }
        return this.commentList;
    }

    public Aweme getFirstEpisodeOfVideoMix() {
        SearchAwemeMixStruct searchAwemeMixStruct = this.awemeMixInfo;
        if (searchAwemeMixStruct != null && !CollectionUtils.isEmpty(searchAwemeMixStruct.mixItems)) {
            return this.awemeMixInfo.mixItems.get(0);
        }
        return null;
    }

    public InterfaceC887750YlO getSearchEffectAladdin() {
        int i = this.feedType;
        if (i == 24) {
            return this.propsAladdin;
        }
        if (i == 23) {
            return this.photoTemplateAladdin;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public boolean isFullSpan() {
        if (SearchLayoutTypeExp.INSTANCE.isOpen()) {
            if (this.mLayoutType == 1) {
                return true;
            }
            return false;
        }
        return this.mIsFullSpan;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.FeedbackData
    public boolean isShowFeedback() {
        C869910Xxi c869910Xxi = this.feedback;
        if (c869910Xxi != null && !TextUtils.isEmpty(c869910Xxi.LIZ()) && !this.aweme.isAd()) {
            return true;
        }
        return false;
    }

    public void noDivider() {
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo == null) {
            SearchCardUiInfo searchCardUiInfo2 = new SearchCardUiInfo();
            searchCardUiInfo2.setHideDivider(1);
            this.uiInfo = searchCardUiInfo2;
            return;
        }
        searchCardUiInfo.setHideDivider(1);
    }

    private boolean useMixFeedAsBusinessData() {
        Aweme aweme = this.aweme;
        if (aweme != null && aweme.isAd()) {
            return true;
        }
        C0YOR c0yor = this.adModuleInfo;
        if (c0yor != null && c0yor.LIZLLL() != null) {
            if (SearchAdDataUtils.isShortVideoBrandSearchAd(AwemeRawAdExtensions.LIZIZ(this.adModuleInfo.LIZLLL())) || C877410YNk.LJIIZILJ(this.adModuleInfo)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isNeedDivider() {
        int iLIZIZ;
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo != null && searchCardUiInfo.getHideDivider() != null && searchCardUiInfo.getHideDivider().intValue() == 1) {
            return false;
        }
        if (isLynx()) {
            if (C3264018h.LIZ) {
                int i = this.statusHistoryLynxCard;
                if (i == -1 || C887730YlM.LIZ(Integer.valueOf(i))) {
                    this.statusHistoryLynxCard = C1193230h30.LIZIZ(getDynamicPatch(), SearchDynamicDividerFixForCdnStatusExperiment.LIZ());
                }
                iLIZIZ = this.statusHistoryLynxCard;
            } else {
                iLIZIZ = C1193230h30.LIZIZ(getDynamicPatch(), SearchDynamicDividerFixForCdnStatusExperiment.LIZ());
            }
            if (C887730YlM.LIZ(Integer.valueOf(iLIZIZ))) {
                return false;
            }
        }
        return this.needDivider;
    }

    public SearchMixFeed() {
        this.statusHistoryLynxCard = -1;
        this.docId = "";
        this.isShowViewMore = true;
        this.doubleColumnLayoutType = -1;
        this.rankInSubList = -1;
        this.totalCountInParent = -1;
        this.parentRank = -1;
        this.rank = -1;
        this.commodityList = new ArrayList();
        this.questionnaireInfo = null;
        this.page = -1;
        this.needDivider = true;
        this.needSaveHistory = 0;
        this.isFold = Boolean.FALSE;
        this.needToBeSupplied = false;
        this.isSimpleJson = false;
        this.withByteSync = false;
        this.fromChunk = false;
        this.cardType = -1;
        this.cardHeightPosted = false;
        this.needDoubleColumnUpperDivider = false;
        this.needDoubleColumnPlayGuide = false;
        this.needSkipRank = false;
        this.mIsFullSpan = false;
        this.mCardIdInOut = null;
        this.mLayoutType = -1;
        this.isShowContinuePop = false;
        this.mParentLayoutInfo = null;
        this.commonData = null;
        this.logExtraFromHorizontal = null;
        this.cardId = null;
        this.mCardStatusContext = new AbstractC881080Yad() { // from class: X.0YlL
        };
        this.popularRecommendData = null;
        this.popularRecommendShowStatus = null;
        this.doublePopularRecommendData = null;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public int getFeedType() {
        C0YOR c0yor;
        int i = this.feedType;
        switch (i) {
            case 1:
                if (getAweme() == null || !getAweme().isLive()) {
                    return 65280;
                }
                return 100;
            case 9:
                return 65463;
            case 11:
                return 65466;
            case 14:
                if (((Boolean) SearchAdVideoBrandExperiment.LIZ.getValue()).booleanValue() && (c0yor = this.adModuleInfo) != null && c0yor.LIZLLL() != null) {
                    if (SearchAdDataUtils.isShortVideoBrandSearchAd(AwemeRawAdExtensions.LIZIZ(this.adModuleInfo.LIZLLL())) || C877410YNk.LJIIZILJ(this.adModuleInfo)) {
                        return 107;
                    }
                    return 65469;
                }
                return 65469;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return 65510;
            case 26:
                return 65511;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return 65512;
            case 28:
                return 65508;
            case 40:
                SearchWeakLiveAladdin searchWeakLiveAladdin = this.weakLiveAladdin;
                if (searchWeakLiveAladdin == null || searchWeakLiveAladdin.awemeList == null) {
                    return -1;
                }
                return 40;
            case 60:
                return 118;
            case 69:
                return 132;
            case 90:
                return 154;
            case 102:
                return 1048080;
            case 342:
                return 65280;
            case 998:
                C887790YlS c887790YlS = this.searchCardInfo;
                if (c887790YlS != null) {
                    if (c887790YlS.LIZJ() != null && TextUtils.equals(this.searchCardInfo.LIZ(), "douyin_vs_blank_card")) {
                        return 130;
                    }
                    if (this.searchCardInfo.LJIILL() != null && TextUtils.equals(this.searchCardInfo.LIZ(), "douyin_vs_video_player")) {
                        return 131;
                    }
                    if (this.searchCardInfo.LJIILL() == null || !TextUtils.equals(this.searchCardInfo.LIZ(), "douyin_vs_live_player")) {
                        return 998;
                    }
                    return 133;
                }
                CommonAladdin commonAladdin = this.commonAladdin;
                if (commonAladdin == null || commonAladdin.getAlaSrc() != "douyin_vs_live_player") {
                    return -1;
                }
                return 998;
            case 999:
                return 65514;
            case UserPublishActiveness.INVALID_VALUE /* 2147483647 */:
                return 65462;
            default:
                return i;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int iHashCode19;
        int iHashCode20;
        int iHashCode21;
        int iHashCode22;
        int iHashCode23;
        int iHashCode24;
        int iHashCode25;
        int iHashCode26;
        int i = this.feedType * 31;
        Aweme aweme = this.aweme;
        int iHashCode27 = 0;
        if (aweme != null) {
            iHashCode = aweme.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        List<SearchUser> list = this.users;
        if (list != null) {
            iHashCode2 = list.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        List<Music> list2 = this.musicLists;
        if (list2 != null) {
            iHashCode3 = list2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (i3 + iHashCode3) * 31;
        List<SearchChallenge> list3 = this.challengeList;
        if (list3 != null) {
            iHashCode4 = list3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i5 = (i4 + iHashCode4) * 31;
        List<Article> list4 = this.articleList;
        if (list4 != null) {
            iHashCode5 = list4.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i6 = (i5 + iHashCode5) * 31;
        List<RelatedSearchWordItem> list5 = this.relatedWordList;
        if (list5 != null) {
            iHashCode6 = list5.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (i6 + iHashCode6) * 31;
        List<SearchPoi> list6 = this.poiList;
        if (list6 != null) {
            iHashCode7 = list6.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i8 = (i7 + iHashCode7) * 31;
        MicroAppInfo microAppInfo = this.miniAppInfo;
        if (microAppInfo != null) {
            iHashCode8 = microAppInfo.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i9 = (i8 + iHashCode8) * 31;
        SearchMixCommodityData searchMixCommodityData = this.searchMixCommodity;
        if (searchMixCommodityData != null) {
            iHashCode9 = searchMixCommodityData.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i10 = (i9 + iHashCode9) * 31;
        SearchMovie searchMovie = this.movieInfo;
        if (searchMovie != null) {
            iHashCode10 = searchMovie.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i11 = (i10 + iHashCode10) * 31;
        List<SearchXiGuaVideo> list7 = this.xiGuaVideoList;
        if (list7 != null) {
            iHashCode11 = list7.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i12 = (i11 + iHashCode11) * 31;
        SearchAdData searchAdData = this.adData;
        if (searchAdData != null) {
            iHashCode12 = searchAdData.hashCode();
        } else {
            iHashCode12 = 0;
        }
        int i13 = (i12 + iHashCode12) * 31;
        List<SearchCommerceInfoStruct> list8 = this.commerceInfoList;
        if (list8 != null) {
            iHashCode13 = list8.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int i14 = (i13 + iHashCode13) * 31;
        SearchCarBrandAladdin searchCarBrandAladdin = this.searchCarBrandAladdin;
        if (searchCarBrandAladdin != null) {
            iHashCode14 = searchCarBrandAladdin.hashCode();
        } else {
            iHashCode14 = 0;
        }
        int i15 = (i14 + iHashCode14) * 31;
        SearchCarModelAladdin searchCarModelAladdin = this.searchCarModelAladdin;
        if (searchCarModelAladdin != null) {
            iHashCode15 = searchCarModelAladdin.hashCode();
        } else {
            iHashCode15 = 0;
        }
        int i16 = (i15 + iHashCode15) * 31;
        SearchDynamicPatch searchDynamicPatch = this.dynamicPatch;
        if (searchDynamicPatch != null) {
            iHashCode16 = searchDynamicPatch.hashCode();
        } else {
            iHashCode16 = 0;
        }
        int i17 = (i16 + iHashCode16) * 31;
        SearchAwemeMixStruct searchAwemeMixStruct = this.awemeMixInfo;
        if (searchAwemeMixStruct != null) {
            iHashCode17 = searchAwemeMixStruct.hashCode();
        } else {
            iHashCode17 = 0;
        }
        int i18 = (i17 + iHashCode17) * 31;
        SearchWeakLiveAladdin searchWeakLiveAladdin = this.weakLiveAladdin;
        if (searchWeakLiveAladdin != null) {
            iHashCode18 = searchWeakLiveAladdin.hashCode();
        } else {
            iHashCode18 = 0;
        }
        int i19 = (i18 + iHashCode18) * 31;
        String str = this.featuredAccountTitle;
        if (str != null) {
            iHashCode19 = str.hashCode();
        } else {
            iHashCode19 = 0;
        }
        int i20 = (i19 + iHashCode19) * 31;
        C887790YlS c887790YlS = this.searchCardInfo;
        if (c887790YlS != null) {
            iHashCode20 = c887790YlS.hashCode();
        } else {
            iHashCode20 = 0;
        }
        int i21 = (i20 + iHashCode20) * 31;
        SearchSpot searchSpot = this.hotSpot;
        if (searchSpot != null) {
            iHashCode21 = searchSpot.hashCode();
        } else {
            iHashCode21 = 0;
        }
        int i22 = (i21 + iHashCode21) * 31;
        CommonAladdin commonAladdin = this.commonAladdin;
        if (commonAladdin != null) {
            iHashCode22 = commonAladdin.hashCode();
        } else {
            iHashCode22 = 0;
        }
        int i23 = (i22 + iHashCode22) * 31;
        BusinessDataItem businessDataItem = this.businessData;
        if (businessDataItem != null) {
            iHashCode23 = businessDataItem.hashCode();
        } else {
            iHashCode23 = 0;
        }
        int i24 = (i23 + iHashCode23) * 31;
        Map<String, String> map = this.serverLogData;
        if (map != null) {
            iHashCode24 = map.hashCode();
        } else {
            iHashCode24 = 0;
        }
        int i25 = (i24 + iHashCode24) * 31;
        String str2 = this.recommendTitle;
        if (str2 != null) {
            iHashCode25 = str2.hashCode();
        } else {
            iHashCode25 = 0;
        }
        int i26 = (i25 + iHashCode25) * 31;
        ReadableMap readableMap = this.logExtraFromHorizontal;
        if (readableMap != null) {
            iHashCode26 = readableMap.hashCode();
        } else {
            iHashCode26 = 0;
        }
        int i27 = (i26 + iHashCode26) * 31;
        ReadableMap readableMap2 = this.commonData;
        if (readableMap2 != null) {
            iHashCode27 = readableMap2.hashCode();
        }
        return i27 + iHashCode27;
    }

    public void setAdData(SearchAdData searchAdData) {
        this.adData = searchAdData;
    }

    public void setAdInfoList(String str) {
        this.adInfoList = str;
    }

    public void setAlaSrc(String str) {
        this.alaSrc = str;
    }

    public void setArticleList(List<Article> list) {
        this.articleList = list;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public void setCardColumnNumber(int i) {
        this.cardColumnNumber = i;
    }

    public void setCardExtra(SearchCardTypeId searchCardTypeId) {
        this.cardExtra = searchCardTypeId;
    }

    public void setCardId(String str) {
        this.cardId = str;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setCardIdInOut(String str) {
        this.mCardIdInOut = str;
    }

    public void setCardUiInfo(SearchCardUiInfo searchCardUiInfo) {
        this.uiInfo = searchCardUiInfo;
    }

    public void setChallengeList(List<SearchChallenge> list) {
        this.challengeList = list;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public void setChannelLogData(ChannelLogData channelLogData) {
        this.channelLogData = channelLogData;
    }

    public void setCommentExpand(boolean z) {
        this.mCommentExpand = z;
    }

    public void setCommentInfo(MixCommentInfo mixCommentInfo) {
        this.mMixCommentInfo = mixCommentInfo;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setCommentList(List<Comment> list) {
        this.commentList = list;
    }

    public void setCommerceInfoList(List<SearchCommerceInfoStruct> list) {
        this.commerceInfoList = list;
    }

    public void setCommonDataMap(ReadableMap readableMap) {
        this.commonData = readableMap;
    }

    @Override // X.InterfaceC1204960hLv
    public void setConversationInfo(AiConversationSearchInfo aiConversationSearchInfo) {
        this._conversationInfo = aiConversationSearchInfo;
    }

    public void setCustomContent(String str) {
        this.customContent = str;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setDeduplicationConfig(DeduplicationConfig deduplicationConfig) {
        this.mDeduplicationConfig = deduplicationConfig;
    }

    public void setDividerNeed(boolean z) {
        this.needDivider = z;
    }

    public void setDocType(int i) {
        this.docType = i;
    }

    public void setDoubleColumnLayoutType(int i) {
        this.doubleColumnLayoutType = i;
    }

    public void setDynamicPatch(SearchDynamicPatch searchDynamicPatch) {
        this.dynamicPatch = searchDynamicPatch;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setFeedType(int i) {
        this.feedType = i;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setFullSpan(boolean z) {
        this.mIsFullSpan = z;
    }

    public void setGroupFp(String str) {
        this.groupFp = str;
    }

    public void setHasTopUser(boolean z) {
        this.hasTopUser = z;
    }

    public void setHostDataF(HostData hostData) {
        this.hostDataF = hostData;
    }

    public void setHotSpot(SearchSpot searchSpot) {
        this.hotSpot = searchSpot;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setLayoutType(int i) {
        this.mLayoutType = i;
    }

    public void setLogControl(LogControl logControl) {
        this.mLogControl = logControl;
    }

    public void setLogExtraMap(ReadableMap readableMap) {
        this.logExtraFromHorizontal = readableMap;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.mLogPbBean = logPbBean;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setLogPbBean(LogPbBean logPbBean) {
        this.mLogPbBean = logPbBean;
    }

    public void setModuleList(AnonymousClass0349 anonymousClass0349) {
        this.moduleList = anonymousClass0349;
    }

    public void setMovieInfo(SearchMovie searchMovie) {
        this.movieInfo = searchMovie;
    }

    public void setMusicLists(List<Music> list) {
        this.musicLists = list;
    }

    public void setNeedDoubleColumnPlayGuide(boolean z) {
        this.needDoubleColumnPlayGuide = z;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setNeedDoubleColumnUpperDivider(boolean z) {
        this.needDoubleColumnUpperDivider = z;
    }

    @Override // X.InterfaceC888570Ymi
    public void setNeedSkipRank(boolean z) {
        this.needSkipRank = z;
    }

    public void setOperationInfo(SearchOperationInfo searchOperationInfo) {
        this.operation = searchOperationInfo;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setParentLayoutInfo(Map<String, String> map) {
        this.mParentLayoutInfo = map;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setPopularRecommendData(PopularRecommendData popularRecommendData) {
        this.popularRecommendData = popularRecommendData;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public void setPopularRecommendShowStatus(PopularRecommendShowStatus popularRecommendShowStatus) {
        this.popularRecommendShowStatus = popularRecommendShowStatus;
    }

    public void setQuestionnaireInfo(SearchDynamicPatch searchDynamicPatch) {
        this.questionnaireInfo = searchDynamicPatch;
    }

    public void setRelateList(C01LS c01ls) {
        this.relateList = c01ls;
    }

    public void setRelatedWordList(List<RelatedSearchWordItem> list) {
        this.relatedWordList = list;
    }

    public void setSearchAdModel(C0YOR c0yor) {
        this.adModuleInfo = c0yor;
    }

    public void setSearchCarBrandAladdin(SearchCarBrandAladdin searchCarBrandAladdin) {
        this.searchCarBrandAladdin = searchCarBrandAladdin;
    }

    public void setSearchCarModelAladdin(SearchCarModelAladdin searchCarModelAladdin) {
        this.searchCarModelAladdin = searchCarModelAladdin;
    }

    public void setSearchCardInfo(C887790YlS c887790YlS) {
        this.searchCardInfo = c887790YlS;
    }

    public void setSearchMusicAladdin(SearchMusicAladdin searchMusicAladdin) {
        this.searchMusicAladdin = searchMusicAladdin;
    }

    public void setSearchSource(String str) {
        this.searchSource = str;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.IChannelLogData
    public void setSendBackStr(String str) {
        this.sendBack = str;
    }

    public void setServerLogData(Map<String, String> map) {
        this.serverLogData = map;
    }

    public void setShowContinuePop(boolean z) {
        this.isShowContinuePop = z;
    }

    public void setShowViewMore(boolean z) {
        this.isShowViewMore = z;
    }

    public void setSubcardCommonData(Map<String, Object> map) {
        this.subcardCommonData = map;
    }

    public void setType(int i) {
        this.feedType = i;
    }

    public void setUiInfo(SearchCardUiInfo searchCardUiInfo) {
        this.uiInfo = searchCardUiInfo;
    }

    public void setUsers(List<SearchUser> list) {
        this.users = list;
    }

    public void setWaterfallLayout(SearchMixFeed searchMixFeed) {
        this.waterfallLayout = searchMixFeed;
    }

    public void setXiGuaVideoList(List<SearchXiGuaVideo> list) {
        this.xiGuaVideoList = list;
    }

    @Override // X.InterfaceC1204960hLv
    public void setConversationId(String str) {
        AiConversationSearchInfo aiConversationSearchInfo = this._conversationInfo;
        if (aiConversationSearchInfo != null) {
            aiConversationSearchInfo.setConversationId(str);
        }
    }

    @Override // X.InterfaceC1204960hLv
    public void updateIsFold(boolean z) {
        this.isFold = Boolean.valueOf(z);
    }

    public static SearchMixFeed asTitle(String str) {
        SearchMixFeed searchMixFeed = new SearchMixFeed();
        searchMixFeed.customContent = str;
        searchMixFeed.setFeedType(65465);
        return searchMixFeed;
    }

    @Override // X.C0YYE
    public void setAlignStyleLayout(int i) {
        SearchCardUiInfo searchCardUiInfo = this.uiInfo;
        if (searchCardUiInfo == null) {
            searchCardUiInfo = new SearchCardUiInfo();
            this.uiInfo = searchCardUiInfo;
        }
        searchCardUiInfo.setAlignStyleLayout(i);
    }

    public void setLogPb(String str) {
        List<SearchPoi> list = this.poiList;
        if (list == null) {
            return;
        }
        Iterator<SearchPoi> it = list.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(str);
        }
    }

    public SearchMixFeed(SearchMixFeed searchMixFeed) {
        this.statusHistoryLynxCard = -1;
        this.docId = "";
        this.isShowViewMore = true;
        this.doubleColumnLayoutType = -1;
        this.rankInSubList = -1;
        this.totalCountInParent = -1;
        this.parentRank = -1;
        this.rank = -1;
        this.commodityList = new ArrayList();
        this.questionnaireInfo = null;
        this.page = -1;
        this.needDivider = true;
        this.needSaveHistory = 0;
        this.isFold = Boolean.FALSE;
        this.needToBeSupplied = false;
        this.isSimpleJson = false;
        this.withByteSync = false;
        this.fromChunk = false;
        this.cardType = -1;
        this.cardHeightPosted = false;
        this.needDoubleColumnUpperDivider = false;
        this.needDoubleColumnPlayGuide = false;
        this.needSkipRank = false;
        this.mIsFullSpan = false;
        this.mCardIdInOut = null;
        this.mLayoutType = -1;
        this.isShowContinuePop = false;
        this.mParentLayoutInfo = null;
        this.commonData = null;
        this.logExtraFromHorizontal = null;
        this.cardId = null;
        this.mCardStatusContext = new AbstractC881080Yad() { // from class: X.0YlL
        };
        this.popularRecommendData = null;
        this.popularRecommendShowStatus = null;
        this.doublePopularRecommendData = null;
        if (searchMixFeed == null) {
            return;
        }
        this.serverLogData = searchMixFeed.serverLogData;
        this.rank = searchMixFeed.rank;
    }

    @Override // com.ss.android.ugc.aweme.search.model.card.ISearchData
    public String getSchemaCompat(boolean z) {
        SearchDynamicPatch searchDynamicPatch = this.dynamicPatch;
        String waterfallLayoutSingleSchema = null;
        if (searchDynamicPatch == null) {
            return null;
        }
        String schema = searchDynamicPatch.getSchema();
        if (z && C0YOT.LIZ(getSearchCardUiInfo()) && this.dynamicPatch.getWaterfallLayoutSchema() != null) {
            if (C0Y1F.LIZLLL(this.uiInfo)) {
                waterfallLayoutSingleSchema = this.dynamicPatch.getWaterfallLayoutSingleSchema();
            }
            if (!TextUtils.isEmpty(waterfallLayoutSingleSchema)) {
                return waterfallLayoutSingleSchema;
            }
            String waterfallLayoutSchema = this.dynamicPatch.getWaterfallLayoutSchema();
            if (!TextUtils.isEmpty(waterfallLayoutSchema)) {
                return waterfallLayoutSchema;
            }
        }
        return schema;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed, X.InterfaceC1331780keT
    public void setRequestId(String str) {
        super.setRequestId(str);
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aweme.setRequestId(str);
        }
        if (!CollectionUtils.isEmpty(this.articleList)) {
            Iterator<Article> it = this.articleList.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        SearchMovie searchMovie = this.movieInfo;
        if (searchMovie != null && searchMovie.getAweme() != null) {
            this.movieInfo.getAweme().setRequestId(str);
        }
        SearchDynamicPatch searchDynamicPatch = this.dynamicPatch;
        if (searchDynamicPatch != null && searchDynamicPatch.getAwemeList() != null) {
            for (Aweme aweme2 : this.dynamicPatch.getAwemeList()) {
                if (aweme2 != null) {
                    aweme2.setRequestId(str);
                }
            }
        }
        if (!SearchDslSimplify.LIZ() && getSubCard() != null) {
            Iterator<SubSearchMixFeed> it2 = getSubCard().iterator();
            while (it2.hasNext()) {
                it2.next().setRequestId(str);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchMixFeed)) {
            return false;
        }
        SearchMixFeed searchMixFeed = (SearchMixFeed) obj;
        BusinessDataItem businessDataItem = this.businessData;
        if (businessDataItem != null) {
            if (businessDataItem == searchMixFeed.businessData) {
                return true;
            }
            return false;
        }
        if (this.feedType != searchMixFeed.feedType || !C709902j8.LIZ(this.aweme, searchMixFeed.aweme) || !C709902j8.LIZ(this.users, searchMixFeed.users) || !C709902j8.LIZ(this.musicLists, searchMixFeed.musicLists) || !C709902j8.LIZ(this.challengeList, searchMixFeed.challengeList) || !C709902j8.LIZ(this.articleList, searchMixFeed.articleList) || !C709902j8.LIZ(this.relatedWordList, searchMixFeed.relatedWordList) || !C709902j8.LIZ(this.poiList, searchMixFeed.poiList) || !C709902j8.LIZ(this.miniAppInfo, searchMixFeed.miniAppInfo) || !C709902j8.LIZ(this.searchMixCommodity, searchMixFeed.searchMixCommodity) || !C709902j8.LIZ(this.movieInfo, searchMixFeed.movieInfo) || !C709902j8.LIZ(this.xiGuaVideoList, searchMixFeed.xiGuaVideoList) || !C709902j8.LIZ(this.commerceInfoList, searchMixFeed.commerceInfoList) || !C709902j8.LIZ(this.searchCarBrandAladdin, searchMixFeed.searchCarBrandAladdin) || !C709902j8.LIZ(this.searchCarModelAladdin, searchMixFeed.searchCarModelAladdin) || !C709902j8.LIZ(this.dynamicPatch, searchMixFeed.dynamicPatch) || !C709902j8.LIZ(this.awemeMixInfo, searchMixFeed.awemeMixInfo)) {
            return false;
        }
        if (!C709902j8.LIZ(this.weakLiveAladdin, searchMixFeed.weakLiveAladdin)) {
            return true;
        }
        if (!C709902j8.LIZ(this.featuredAccountTitle, searchMixFeed.featuredAccountTitle) || !C709902j8.LIZ(this.hotSpot, searchMixFeed.hotSpot) || !C709902j8.LIZ(this.commonAladdin, searchMixFeed.commonAladdin) || !C709902j8.LIZ(this.serverLogData, searchMixFeed.serverLogData) || !C709902j8.LIZ(this.recommendTitle, searchMixFeed.recommendTitle) || !C709902j8.LIZ(this.commonData, searchMixFeed.commonData) || !C709902j8.LIZ(this.logExtraFromHorizontal, searchMixFeed.logExtraFromHorizontal) || this.doubleColumnLayoutType != searchMixFeed.doubleColumnLayoutType) {
            return false;
        }
        return C709902j8.LIZ(this.adData, searchMixFeed.adData);
    }
}

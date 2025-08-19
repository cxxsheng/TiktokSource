package com.ss.android.ugc.aweme.discover.commodity.holder;

import X.C013M;
import X.C0XNL;
import X.C0YJO;
import X.C0Z1B;
import X.C10838045p;
import X.C1175370gaC;
import X.C1178790gfi;
import X.C1184560gp1;
import X.C8398039t;
import X.C877210YMq;
import X.C882160YcN;
import X.C882200YcR;
import X.InterfaceC1992507kW;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder;
import com.ss.android.ugc.aweme.discover.model.CommodityUIInfo;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.RelatedWordExtraInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchCommodityRelatedWordsViewHolder extends C0YJO {
    public static final /* synthetic */ int E = 0;
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public ECSearchParam D;
    public final Integer w;
    public final boolean x;
    public RecommendWordMob y;
    public final Lazy z;

    public static class RelatedSearchViewHolder extends AbsSearchViewHolder {
        public ECSearchParam h;
        public SearchResultParam i;

        public final String t2() {
            SearchEnterParam searchEnterParamLJJJZ;
            String enterSearchFrom;
            if (C1178790gfi.LIZ(getContext())) {
                ISearchBusinessService.LIZ.getClass();
                ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                if (iSearchBusinessServiceLIZIZ == null || (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(getContext())) == null || (enterSearchFrom = searchEnterParamLJJJZ.getEnterSearchFrom()) == null) {
                    return "";
                }
                return enterSearchFrom;
            }
            return "ecommerce";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ RelatedSearchViewHolder(View view, Integer num, int i) {
            boolean z;
            float f;
            if ((i & 2) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((i & 4) != 0) {
                f = 18.0f;
            } else {
                f = 0.0f;
            }
            this(view, z, f, (i & 8) != 0 ? null : num);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RelatedSearchViewHolder(View itemView, boolean z, float f, Integer num) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            if (z) {
                itemView.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), f)));
                itemView.setClipToOutline(true);
            }
            if (C882160YcN.LIZ()) {
                itemView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08542c));
            }
            if (num != null) {
                int iIntValue = num.intValue();
                itemView.setBackground(C1184560gp1.LIZJ(R.drawable.__res_0x7f08542b, iIntValue, getContext()));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3lo_res_0x7f0ac033)).setTextColor(C1184560gp1.LIZIZ(getContext(), R.color.TextPrimary, iIntValue, false));
            }
            if (C882160YcN.LIZ()) {
                if (num != null) {
                    itemView.setBackground(C1184560gp1.LIZJ(R.drawable.__res_0x7f08542c, num.intValue(), getContext()));
                    num.intValue();
                } else {
                    itemView.setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08542c));
                }
            }
        }

        public void s2(final RelatedSearchWordItem relatedSearchWordItem, final int i, final RecommendWordMob recommendWordMob, final String str) {
            String id;
            String str2;
            Intrinsics.checkNotNullParameter(relatedSearchWordItem, "relatedSearchWordItem");
            Intrinsics.checkNotNullParameter(recommendWordMob, "recommendWordMob");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3lo_res_0x7f0ac033);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(relatedSearchWordItem.getRelatedWord());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1
                public static void LIZ(SearchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1 searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1, View view) {
                    String baseKeyword;
                    List<String> keywordList;
                    SearchEnterParam searchEnterParam;
                    ECSearchParam eCSearchParamCopy;
                    RelatedWordExtraInfo relatedWordExtraInfo;
                    String schema;
                    searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.getClass();
                    TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                    trendingWordsClickMobEvent.LLIIL("related_search");
                    trendingWordsClickMobEvent.LJZI(searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.a.t2());
                    trendingWordsClickMobEvent.LJJIJIIJI(searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.a.t2());
                    Word word = relatedSearchWordItem.getWord();
                    trendingWordsClickMobEvent.LJJIJIL(word != null ? word.getId() : null);
                    trendingWordsClickMobEvent.LJJLIIIJ(searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.a.LJJJIL().LJIILJJIL);
                    trendingWordsClickMobEvent.LJJLIIJ(Integer.valueOf(searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.a.LJJJIL().LJIIZILJ));
                    trendingWordsClickMobEvent.LJZ(searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.a.LJJJIL().LJFF);
                    trendingWordsClickMobEvent.LJJLL(searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.a.LJJJIL().LJIIL);
                    trendingWordsClickMobEvent.LLIIIZ(relatedSearchWordItem.getRelatedWord());
                    trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
                    RecommendWordMob recommendWordMob2 = recommendWordMob;
                    trendingWordsClickMobEvent.LJLLLLLL(recommendWordMob2 != null ? recommendWordMob2.getQueryId() : null);
                    Word word2 = relatedSearchWordItem.getWord();
                    trendingWordsClickMobEvent.LJJIJIIJIL(word2 != null ? word2.getProductId() : null);
                    trendingWordsClickMobEvent.LJLJLJ();
                    ItemMobParam param = searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.a.LJJJIL();
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (param.LJJLIL) {
                        trendingWordsClickMobEvent.LJJJLL(param.LJJLIIIJJI);
                    }
                    String str3 = str;
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    trendingWordsClickMobEvent.LJ("rs_card_business_type", str3, c8398039t);
                    trendingWordsClickMobEvent.LJ("is_new_rs", relatedSearchWordItem.replaceQueryAfterClick ? ProfileManager.VERSION : "0", c8398039t);
                    trendingWordsClickMobEvent.post();
                    RelatedSearchWordItem relatedSearchWordItem2 = relatedSearchWordItem;
                    if (relatedSearchWordItem2 == null || (relatedWordExtraInfo = relatedSearchWordItem2.getRelatedWordExtraInfo()) == null || (schema = relatedWordExtraInfo.getSchema()) == null) {
                        SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder relatedSearchViewHolder = searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.a;
                        RelatedSearchWordItem relatedSearchWordItem3 = relatedSearchWordItem;
                        SearchResultParam searchResultParam = new SearchResultParam();
                        searchResultParam.setSearchFrom(relatedSearchWordItem3.replaceQueryAfterClick ? "related_search_keywords" : "related_search");
                        searchResultParam.setWordType("related_search");
                        if (relatedSearchWordItem3.replaceQueryAfterClick) {
                            searchResultParam.setKeyword(relatedSearchWordItem3.getRelatedWord());
                        } else if (C1178790gfi.LIZ(relatedSearchViewHolder.getContext())) {
                            ArrayList arrayList = new ArrayList();
                            SearchResultParam searchResultParam2 = relatedSearchViewHolder.i;
                            if (searchResultParam2 == null || (keywordList = searchResultParam2.getKeywordList()) == null || keywordList.isEmpty()) {
                                arrayList.add(relatedSearchViewHolder.LJJJIL().LJFF);
                            } else {
                                arrayList.addAll(keywordList);
                            }
                            String relatedWord = relatedSearchWordItem3.getRelatedWord();
                            if (relatedWord == null) {
                                relatedWord = "";
                            }
                            arrayList.add(relatedWord);
                            searchResultParam.setKeywordList(arrayList);
                            SearchResultParam searchResultParam3 = relatedSearchViewHolder.i;
                            if (searchResultParam3 == null || (baseKeyword = searchResultParam3.getBaseKeyword()) == null) {
                                baseKeyword = relatedSearchViewHolder.LJJJIL().LJFF;
                            }
                            searchResultParam.setBaseKeyword(baseKeyword);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(relatedSearchViewHolder.LJJJIL().LJFF);
                            sb.append(' ');
                            sb.append(relatedSearchWordItem3.getRelatedWord());
                            searchResultParam.setKeyword(StringBuilderCache.release(sb));
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(relatedSearchViewHolder.LJJJIL().LJFF);
                            sb2.append(' ');
                            sb2.append(relatedSearchWordItem3.getRelatedWord());
                            searchResultParam.setKeyword(StringBuilderCache.release(sb2));
                        }
                        ECSearchParam eCSearchParam = relatedSearchViewHolder.h;
                        if (eCSearchParam == null || !C013M.LIZ) {
                            ISearchBusinessService.LIZ.getClass();
                            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
                            if (iSearchBusinessServiceLIZIZ == null || (searchEnterParam = iSearchBusinessServiceLIZIZ.LJJJZ(relatedSearchViewHolder.getContext())) == null) {
                                searchEnterParam = new SearchEnterParam(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
                            }
                            SearchEnterParam searchEnterParamCopy = searchEnterParam.copy(searchEnterParam.sugHint, searchEnterParam.enterSearchFrom, searchEnterParam.enterBarFrom, searchEnterParam.enterFromSecond, searchEnterParam.previousPage, searchEnterParam.groupId, searchEnterParam.enterGroupId, searchEnterParam.trendingWordsFrom, searchEnterParam.poiId, searchEnterParam.isAnchor, searchEnterParam.anchorId, searchEnterParam.authorId, searchEnterParam.ruleId, searchEnterParam.authorName, searchEnterParam.showContent, searchEnterParam.showContentGid, searchEnterParam.displayHint, "", searchEnterParam.searchHintIcon, searchEnterParam.hintIconText, searchEnterParam.hintIconTagType, searchEnterParam.hintIconRecommendReason, searchEnterParam.searchHintWordId, searchEnterParam.searchHintWordLogId, searchEnterParam.shouldShowScanView, searchEnterParam.shouldShowSug, true, searchEnterParam.shouldHideSearchTitleBar, searchEnterParam.pageTitle, searchEnterParam.onlyShowTargetTable, searchEnterParam.forceUseOldSearchResultPage, searchEnterParam.shouldHideTabList, searchEnterParam.videoPhWord, searchEnterParam.videoPhWordInfo, searchEnterParam.hotListKeyword, searchEnterParam.hotListParam, searchEnterParam.feedPlayDuration, searchEnterParam.feedPlayDurationForTotal, searchEnterParam.commentSearchId, searchEnterParam.searchStyle, searchEnterParam.passThroughMarketingInfo, searchEnterParam.intermediatePageParams, searchEnterParam.skipHistoryWordStoreEnterMethod, searchEnterParam.showKeyboard, "goods", searchEnterParam.commentText, searchEnterParam.isEntity, searchEnterParam.widgetType, searchEnterParam.widgetId, searchEnterParam.addWidgetType, searchEnterParam.addWidgetFromTokenType, searchEnterParam.widgetFromTokenType, searchEnterParam.widgetToolType, searchEnterParam.widgetInstallType, searchEnterParam.wordsContent, searchEnterParam.widgetSearchExtra, searchEnterParam.tabStatus, searchEnterParam.initialTabStatus, searchEnterParam.closeTransition, searchEnterParam.closeLastActFadeAnim, searchEnterParam.entranceChannelLogData, searchEnterParam.sendPullSearchSuccess, searchEnterParam.extra, searchEnterParam.showLoadingWhenLoadPlugin, searchEnterParam.isChallengeHashtag, searchEnterParam.ecomSceneId, searchEnterParam.homepageMallSearchStyle, searchEnterParam.homepageMallSearchButton, searchEnterParam.ecommercePassThroughParams, searchEnterParam.apiParam, searchEnterParam.searchJson, searchEnterParam.searchConfig, searchEnterParam.entranceTab, searchEnterParam.ecomMarketAddress, searchEnterParam.shouldKeepOneCommodityTab, searchEnterParam.shouldShieldSommodityToolbarFunction, searchEnterParam.searchChannel, null, searchEnterParam.searchCount, searchEnterParam.lastScene, searchEnterParam.commentPanelIsOpened, searchEnterParam.fromGid, searchEnterParam.fromGroupId, searchEnterParam.groupResultId, searchEnterParam.wordSource, searchEnterParam.reason, searchEnterParam.pictureUrl, searchEnterParam.pageName, searchEnterParam.nationalTaskParams, searchEnterParam.mobParamsExtra, searchEnterParam.generalSearchMultiColumnCount, searchEnterParam.videoInfoExtra, searchEnterParam.sugExtra, searchEnterParam.pageType, searchEnterParam.floatScreen, searchEnterParam.shouldSetBackgroundWhenPartShow, searchEnterParam.isLife7Page, searchEnterParam.showLifeFloatingBar, searchEnterParam.customStyle, searchEnterParam.keyword, searchEnterParam.isHalfScreenPhotoSearch, searchEnterParam.spuId, searchEnterParam.awemeLifeChannel, searchEnterParam.richSugPoiId, searchEnterParam.challengeHashtagId, searchEnterParam.awemeId, searchEnterParam.clientEngineExtra, searchEnterParam.clientServerExtra, searchEnterParam.experienceExtra, searchEnterParam.sourceBtmToken, searchEnterParam.preEnterMethod, searchEnterParam.gsTouchPrefetch, searchEnterParam.intermediatePrefetch, searchEnterParam.coinTouchPrefetch, searchEnterParam.hotTouchPrefetch, searchEnterParam.liveStatusTouchPrefetch, searchEnterParam.penetrateParams, searchEnterParam.wordsPosition, searchEnterParam.isFirstOpenContainerPage, searchEnterParam.isHalfScreen, searchEnterParam.lifeHomepageFreshType, searchEnterParam.saleChannel, searchEnterParam.isMoreCompilation, searchEnterParam.lifeHistoryKey, searchEnterParam.isLifeActivity, searchEnterParam.clientServerParams, searchEnterParam.lifeLogConfig, searchEnterParam.lifePageConfigKey, searchEnterParam.defaultLifeTab, searchEnterParam.clickTime, searchEnterParam.routerTime, searchEnterParam.searchFrom, searchEnterParam.enterMethod, searchEnterParam.transitionAnimationType, searchEnterParam.danmuIsShow, searchEnterParam.fixedTabMap, searchEnterParam.productType, searchEnterParam.seriesInfo, searchEnterParam.pageUiConfig, searchEnterParam.passThroughParams, searchEnterParam.coldBack2Feed, searchEnterParam.openVosPanel, searchEnterParam.searchEventParamsExtra, searchEnterParam.searchHybridInfoString, searchEnterParam.aiVoiceString, searchEnterParam.hubbleNewFrameworkParamString, searchEnterParam.lifeLogicExtra, searchEnterParam.lifeMallDiscounts);
                            C0Z1B.LIZJ(searchEnterParamCopy, new ALambdaS494S0200000_21(relatedSearchWordItem3, relatedSearchViewHolder, 6));
                            ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
                            if (iSearchBusinessServiceLIZIZ2 != null) {
                                Context context = relatedSearchViewHolder.getContext();
                                Intrinsics.checkNotNull(searchResultParam);
                                iSearchBusinessServiceLIZIZ2.LJJIJIIJI(context, searchResultParam, searchEnterParamCopy, null, null);
                            }
                        } else {
                            SearchEnterParam searchEnterParam2 = eCSearchParam.getSearchEnterParam();
                            if (searchEnterParam2 == null) {
                                searchEnterParam2 = new SearchEnterParam(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
                            }
                            SearchEnterParam searchEnterParamCopy2 = searchEnterParam2.copy(searchEnterParam2.sugHint, searchEnterParam2.enterSearchFrom, searchEnterParam2.enterBarFrom, searchEnterParam2.enterFromSecond, searchEnterParam2.previousPage, searchEnterParam2.groupId, searchEnterParam2.enterGroupId, searchEnterParam2.trendingWordsFrom, searchEnterParam2.poiId, searchEnterParam2.isAnchor, searchEnterParam2.anchorId, searchEnterParam2.authorId, searchEnterParam2.ruleId, searchEnterParam2.authorName, searchEnterParam2.showContent, searchEnterParam2.showContentGid, searchEnterParam2.displayHint, "", searchEnterParam2.searchHintIcon, searchEnterParam2.hintIconText, searchEnterParam2.hintIconTagType, searchEnterParam2.hintIconRecommendReason, searchEnterParam2.searchHintWordId, searchEnterParam2.searchHintWordLogId, searchEnterParam2.shouldShowScanView, searchEnterParam2.shouldShowSug, true, searchEnterParam2.shouldHideSearchTitleBar, searchEnterParam2.pageTitle, searchEnterParam2.onlyShowTargetTable, searchEnterParam2.forceUseOldSearchResultPage, searchEnterParam2.shouldHideTabList, searchEnterParam2.videoPhWord, searchEnterParam2.videoPhWordInfo, searchEnterParam2.hotListKeyword, searchEnterParam2.hotListParam, searchEnterParam2.feedPlayDuration, searchEnterParam2.feedPlayDurationForTotal, searchEnterParam2.commentSearchId, searchEnterParam2.searchStyle, searchEnterParam2.passThroughMarketingInfo, searchEnterParam2.intermediatePageParams, searchEnterParam2.skipHistoryWordStoreEnterMethod, searchEnterParam2.showKeyboard, "goods", searchEnterParam2.commentText, searchEnterParam2.isEntity, searchEnterParam2.widgetType, searchEnterParam2.widgetId, searchEnterParam2.addWidgetType, searchEnterParam2.addWidgetFromTokenType, searchEnterParam2.widgetFromTokenType, searchEnterParam2.widgetToolType, searchEnterParam2.widgetInstallType, searchEnterParam2.wordsContent, searchEnterParam2.widgetSearchExtra, searchEnterParam2.tabStatus, searchEnterParam2.initialTabStatus, searchEnterParam2.closeTransition, searchEnterParam2.closeLastActFadeAnim, searchEnterParam2.entranceChannelLogData, searchEnterParam2.sendPullSearchSuccess, searchEnterParam2.extra, searchEnterParam2.showLoadingWhenLoadPlugin, searchEnterParam2.isChallengeHashtag, searchEnterParam2.ecomSceneId, searchEnterParam2.homepageMallSearchStyle, searchEnterParam2.homepageMallSearchButton, searchEnterParam2.ecommercePassThroughParams, searchEnterParam2.apiParam, searchEnterParam2.searchJson, searchEnterParam2.searchConfig, searchEnterParam2.entranceTab, searchEnterParam2.ecomMarketAddress, searchEnterParam2.shouldKeepOneCommodityTab, searchEnterParam2.shouldShieldSommodityToolbarFunction, searchEnterParam2.searchChannel, null, searchEnterParam2.searchCount, searchEnterParam2.lastScene, searchEnterParam2.commentPanelIsOpened, searchEnterParam2.fromGid, searchEnterParam2.fromGroupId, searchEnterParam2.groupResultId, searchEnterParam2.wordSource, searchEnterParam2.reason, searchEnterParam2.pictureUrl, searchEnterParam2.pageName, searchEnterParam2.nationalTaskParams, searchEnterParam2.mobParamsExtra, searchEnterParam2.generalSearchMultiColumnCount, searchEnterParam2.videoInfoExtra, searchEnterParam2.sugExtra, 1, 0.0f, searchEnterParam2.shouldSetBackgroundWhenPartShow, searchEnterParam2.isLife7Page, searchEnterParam2.showLifeFloatingBar, searchEnterParam2.customStyle, searchEnterParam2.keyword, searchEnterParam2.isHalfScreenPhotoSearch, searchEnterParam2.spuId, searchEnterParam2.awemeLifeChannel, searchEnterParam2.richSugPoiId, searchEnterParam2.challengeHashtagId, searchEnterParam2.awemeId, searchEnterParam2.clientEngineExtra, searchEnterParam2.clientServerExtra, searchEnterParam2.experienceExtra, searchEnterParam2.sourceBtmToken, searchEnterParam2.preEnterMethod, searchEnterParam2.gsTouchPrefetch, searchEnterParam2.intermediatePrefetch, searchEnterParam2.coinTouchPrefetch, searchEnterParam2.hotTouchPrefetch, searchEnterParam2.liveStatusTouchPrefetch, searchEnterParam2.penetrateParams, searchEnterParam2.wordsPosition, searchEnterParam2.isFirstOpenContainerPage, searchEnterParam2.isHalfScreen, searchEnterParam2.lifeHomepageFreshType, searchEnterParam2.saleChannel, searchEnterParam2.isMoreCompilation, searchEnterParam2.lifeHistoryKey, searchEnterParam2.isLifeActivity, searchEnterParam2.clientServerParams, searchEnterParam2.lifeLogConfig, searchEnterParam2.lifePageConfigKey, searchEnterParam2.defaultLifeTab, searchEnterParam2.clickTime, searchEnterParam2.routerTime, searchEnterParam2.searchFrom, searchEnterParam2.enterMethod, searchEnterParam2.transitionAnimationType, searchEnterParam2.danmuIsShow, searchEnterParam2.fixedTabMap, searchEnterParam2.productType, searchEnterParam2.seriesInfo, searchEnterParam2.pageUiConfig, searchEnterParam2.passThroughParams, searchEnterParam2.coldBack2Feed, searchEnterParam2.openVosPanel, searchEnterParam2.searchEventParamsExtra, searchEnterParam2.searchHybridInfoString, searchEnterParam2.aiVoiceString, searchEnterParam2.hubbleNewFrameworkParamString, searchEnterParam2.lifeLogicExtra, searchEnterParam2.lifeMallDiscounts);
                            C0Z1B.LIZJ(searchEnterParamCopy2, new ALambdaS905S0100000_21(relatedSearchWordItem3, 30));
                            ECSearchParam eCSearchParam2 = relatedSearchViewHolder.h;
                            if (eCSearchParam2 != null) {
                                String keyword = searchResultParam.getKeyword();
                                String baseKeyword2 = searchResultParam.getBaseKeyword();
                                List<String> keywordList2 = searchResultParam.getKeywordList();
                                String searchFrom = searchResultParam.getSearchFrom();
                                Intrinsics.checkNotNullExpressionValue(searchFrom, "getSearchFrom(...)");
                                Map<String, String> pendantParams = searchEnterParamCopy2.getPendantParams();
                                String targetTabName = searchEnterParamCopy2.getTargetTabName();
                                String enterSearchFrom = searchEnterParamCopy2.getEnterSearchFrom();
                                if (enterSearchFrom == null) {
                                    enterSearchFrom = "search_order_center";
                                }
                                eCSearchParamCopy = eCSearchParam2.copy(searchEnterParamCopy2.getPageType(), eCSearchParam2.enablePullToFullPage, keyword, enterSearchFrom, eCSearchParam2.enterFromSecond, eCSearchParam2.enterFromMethod, searchFrom, eCSearchParam2.groupId, eCSearchParam2.showContent, eCSearchParam2.showContentGid, eCSearchParam2.displayHint, "", eCSearchParam2.searchHintWordId, eCSearchParam2.searchHintWordLogId, eCSearchParam2.searchHintIcon, eCSearchParam2.hintIconText, eCSearchParam2.hintIconTagType, eCSearchParam2.hintIconRecommendReason, eCSearchParam2.trendingWordsFrom, eCSearchParam2.wordReason, eCSearchParam2.mobParamsExtra, eCSearchParam2.passThroughParams, eCSearchParam2.entranceTab, eCSearchParam2.ecomMarketAddress, eCSearchParam2.lastScene, pendantParams, eCSearchParam2.enterGroupId, eCSearchParam2.hideKeyboard, eCSearchParam2.extra, eCSearchParam2.searchChannel, eCSearchParam2.enterMethod, eCSearchParam2.isHitABPageAnimationCrowd, eCSearchParam2.clientEngineExtra, eCSearchParam2.passThroughMarketingInfo, eCSearchParam2.commonSearchInfo, eCSearchParam2.roomId, eCSearchParam2.authorId, eCSearchParam2.authorName, eCSearchParam2.searchSource, eCSearchParam2.secAuthorId, eCSearchParam2.ecomSceneId, eCSearchParam2.searchEntranceStyle, eCSearchParam2.isSearchButton, eCSearchParam2.searchStyle, eCSearchParam2.middlePageParams, eCSearchParam2.videoPhWord, eCSearchParam2.videoPhWordInfo, eCSearchParam2.videoInfoExtra, eCSearchParam2.previousPage, eCSearchParam2.shouldHideToolbarFunction, eCSearchParam2.hideSug, eCSearchParam2.sugHint, eCSearchParam2.sugExtra, searchEnterParamCopy2.getShouldDismissSearchResultPageWhenBack(), eCSearchParam2.showKeyboard, eCSearchParam2.sourceBtmToken, eCSearchParam2.nonFullConfig, searchEnterParamCopy2.getFloatScreen(), eCSearchParam2.needSendCloseMessage, eCSearchParam2.transEventExtra, targetTabName, eCSearchParam2.shouldKeepOneCommodityTab, eCSearchParam2.needSendCloseExtra, eCSearchParam2.mallExtra, eCSearchParam2.gdLabel, eCSearchParam2.searchConfig, keywordList2, baseKeyword2, eCSearchParam2.transitionAnimationType, eCSearchParam2.fromGroupId, eCSearchParam2.awemeId, eCSearchParam2.feedPlayDuration, eCSearchParam2.showSugPage, eCSearchParam2.promotionExtra, eCSearchParam2.originAiProductInfo, eCSearchParam2.extraRequestParams);
                                if (eCSearchParamCopy != null) {
                                    eCSearchParamCopy.setSearchEnterParam(searchEnterParamCopy2);
                                    eCSearchParamCopy.setSearchResultParam(searchResultParam);
                                }
                            } else {
                                eCSearchParamCopy = null;
                            }
                            List<String> list = C1175370gaC.LIZ;
                            C1175370gaC.LIZJ(relatedSearchViewHolder.getContext(), eCSearchParamCopy, false, true);
                        }
                    } else {
                        SmartRouter.buildRoute(searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.a.itemView.getContext(), schema).open();
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(searchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.toString());
                            sb3.append(',');
                            sb3.append(view != null ? view.getClass().getSimpleName() : null);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.SearchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1", "com_ss_android_ugc_aweme_discover_commodity_holder_SearchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, SearchCommodityRelatedWordsViewHolder$RelatedSearchViewHolder$bindWord$1.class.getName());
                        LIZ(this, view);
                    }
                }
            });
            TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
            trendingWordsShowMobEvent.LLIIL("related_search");
            trendingWordsShowMobEvent.LJZI(t2());
            trendingWordsShowMobEvent.LJJIJIIJI(t2());
            Word word = relatedSearchWordItem.getWord();
            String productId = null;
            if (word != null) {
                id = word.getId();
            } else {
                id = null;
            }
            trendingWordsShowMobEvent.LJJIJIL(id);
            trendingWordsShowMobEvent.LJJLIIIJ(LJJJIL().LJIILJJIL);
            trendingWordsShowMobEvent.LJJLIIJ(Integer.valueOf(LJJJIL().LJIIZILJ));
            trendingWordsShowMobEvent.LJZ(LJJJIL().LJFF);
            trendingWordsShowMobEvent.LJJLL(LJJJIL().LJIIL);
            trendingWordsShowMobEvent.LLIIIZ(relatedSearchWordItem.getRelatedWord());
            trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i));
            ItemMobParam param = LJJJIL();
            Intrinsics.checkNotNullParameter(param, "param");
            if (param.LJJLIL) {
                trendingWordsShowMobEvent.LJJJLL(param.LJJLIIIJJI);
            }
            trendingWordsShowMobEvent.LJLJLJ();
            trendingWordsShowMobEvent.LJLLLLLL(recommendWordMob.getQueryId());
            Word word2 = relatedSearchWordItem.getWord();
            if (word2 != null) {
                productId = word2.getProductId();
            }
            trendingWordsShowMobEvent.LJJIJIIJIL(productId);
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            trendingWordsShowMobEvent.LJ("rs_card_business_type", str, c8398039t);
            if (relatedSearchWordItem.replaceQueryAfterClick) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            trendingWordsShowMobEvent.LJ("is_new_rs", str2, c8398039t);
            trendingWordsShowMobEvent.post();
        }
    }

    private final String K2() {
        SearchEnterParam searchEnterParamLJJJZ;
        String enterSearchFrom;
        if (C1178790gfi.LIZ(getContext())) {
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ == null || (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(getContext())) == null || (enterSearchFrom = searchEnterParamLJJJZ.getEnterSearchFrom()) == null) {
                return "";
            }
            return enterSearchFrom;
        }
        return "ecommerce";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SearchCommodityRelatedWordsViewHolder(android.view.View r7, java.lang.Integer r8) {
        /*
            r6 = this;
            java.lang.String r0 = "itemView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r1 = 0
            r0 = 254(0xfe, float:3.56E-43)
            r6.<init>(r7, r1, r0)
            r6.w = r8
            X.045p r4 = new X.045p
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r3 = r0.getApplicationContext()
            r2 = 1
            if (r8 != 0) goto Lbd
            int r1 = X.C882180YcP.LIZ
            if (r1 == r2) goto Lb9
            r0 = 2
            if (r1 == r0) goto Lc1
        L1f:
            r0 = 1094713344(0x41400000, float:12.0)
        L21:
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r3, r0)
            int r0 = (int) r0
            r4.<init>(r0)
            r7.setOutlineProvider(r4)
            r7.setClipToOutline(r2)
            boolean r0 = X.C882160YcN.LIZ()
            r6.x = r0
            if (r8 == 0) goto L80
            int r5 = r8.intValue()
            android.content.Context r1 = r7.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            r0 = 2131099881(0x7f0600e9, float:1.7812128E38)
            r3 = 0
            int r0 = X.C1184560gp1.LIZIZ(r1, r0, r5, r3)
            r7.setBackgroundColor(r0)
            r0 = 2131398470(0x7f0a8f46, float:1.8417738E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            android.content.Context r0 = r7.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r2 = 2131100056(0x7f060198, float:1.7812483E38)
            int r0 = X.C1184560gp1.LIZIZ(r0, r2, r5, r3)
            r1.setTextColor(r0)
            r0 = 2131396128(0x7f0a8620, float:1.8412988E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r7, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            android.content.Context r0 = r7.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            int r0 = X.C1184560gp1.LIZIZ(r0, r2, r5, r3)
            r1.setTextColor(r0)
        L80:
            r0 = 188(0xbc, float:2.63E-43)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = kotlin.jvm.internal.AFLambdaS319S0000000_21.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = (kotlin.jvm.internal.AFLambdaS319S0000000_21) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r6.z = r0
            r0 = 189(0xbd, float:2.65E-43)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = kotlin.jvm.internal.AFLambdaS319S0000000_21.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = (kotlin.jvm.internal.AFLambdaS319S0000000_21) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r6.A = r0
            r0 = 191(0xbf, float:2.68E-43)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = kotlin.jvm.internal.AFLambdaS319S0000000_21.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = (kotlin.jvm.internal.AFLambdaS319S0000000_21) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r6.B = r0
            r0 = 190(0xbe, float:2.66E-43)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = kotlin.jvm.internal.AFLambdaS319S0000000_21.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS319S0000000_21 r0 = (kotlin.jvm.internal.AFLambdaS319S0000000_21) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r6.C = r0
            return
        Lb9:
            r0 = 1082130432(0x40800000, float:4.0)
            goto L21
        Lbd:
            int r0 = X.C882170YcO.LIZ
            if (r0 != r2) goto L1f
        Lc1:
            r0 = 1084227584(0x40a00000, float:5.0)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder.<init>(android.view.View, java.lang.Integer):void");
    }

    public final void L2(String str, List list) {
        String queryId;
        String str2;
        CommodityUIInfo uiInfo;
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        trendingShowMobEvent.LLIIL("related_search");
        trendingShowMobEvent.LJZI(K2());
        trendingShowMobEvent.LJJIJIIJI(K2());
        trendingShowMobEvent.LJJLIIIJ(LJJJIL().LJIILJJIL);
        trendingShowMobEvent.LJJLIIJ(Integer.valueOf(LJJJIL().LJIIZILJ));
        trendingShowMobEvent.LJZ(LJJJIL().LJFF);
        trendingShowMobEvent.LJJLL(LJJJIL().LJIIL);
        trendingShowMobEvent.LJJLIIIJL(LJJJIL().LJIILLIIL);
        trendingShowMobEvent.LLIIJI(Integer.valueOf(list.size()));
        trendingShowMobEvent.LJLJLJ();
        ItemMobParam param = LJJJIL();
        Intrinsics.checkNotNullParameter(param, "param");
        if (param.LJJLIL) {
            trendingShowMobEvent.LJJJLL(param.LJJLIIIJJI);
        }
        RecommendWordMob recommendWordMob = this.y;
        if (recommendWordMob != null) {
            queryId = recommendWordMob.getQueryId();
        } else {
            queryId = null;
        }
        trendingShowMobEvent.LJLLLLLL(queryId);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        trendingShowMobEvent.LJ("rs_card_business_type", str, c8398039t);
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null && (uiInfo = searchAggregateCommodity.getUiInfo()) != null && uiInfo.getReplaceQueryAfterClick()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        trendingShowMobEvent.LJ("is_new_rs", str2, c8398039t);
        trendingShowMobEvent.post();
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0406  */
    @Override // X.C0YJO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r18, int r19) {
        /*
            Method dump skipped, instructions count: 1064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder.s2(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity, int):void");
    }

    public final void J2(int i, String str, List data) {
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        RecommendWordMob recommendWordMob = this.y;
        Intrinsics.checkNotNull(recommendWordMob);
        C882200YcR c882200YcR = new C882200YcR(itemMobParamLJJJIL, recommendWordMob, this.v, this.D, this.w);
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).setAdapter(c882200YcR);
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).removeItemDecoration((RecyclerView.ItemDecoration) this.z.getValue());
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).removeItemDecoration((RecyclerView.ItemDecoration) this.B.getValue());
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).removeItemDecoration((RecyclerView.ItemDecoration) this.A.getValue());
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).removeItemDecoration((RecyclerView.ItemDecoration) this.C.getValue());
        if (i == 1 || i == 3 || i == 4 || i == 5 || i == 7 || (i == 2 && ScreenUtils.getScreenHeight(GlobalContext.getContext()) < 360)) {
            ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).setLayoutManager(new LinearLayoutManager(getContext()));
        } else {
            ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).setLayoutManager(new GridLayoutManager(getContext(), 2));
        }
        if (i != 4 && i != 5) {
            if (i == 6) {
                ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).addItemDecoration((RecyclerView.ItemDecoration) this.C.getValue());
            } else {
                int screenHeight = ScreenUtils.getScreenHeight(GlobalContext.getContext());
                if (i == 1 || i == 3 || i == 7 || (i == 2 && screenHeight < 360)) {
                    ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).addItemDecoration((RecyclerView.ItemDecoration) this.z.getValue());
                } else {
                    ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).addItemDecoration((RecyclerView.ItemDecoration) this.B.getValue());
                }
            }
        } else {
            ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._4_1_res_0x7f0acafa)).addItemDecoration((RecyclerView.ItemDecoration) this.A.getValue());
        }
        Intrinsics.checkNotNullParameter(data, "data");
        c882200YcR.f = data;
        c882200YcR.g = i;
        c882200YcR.h = str;
        c882200YcR.notifyDataSetChanged();
    }
}

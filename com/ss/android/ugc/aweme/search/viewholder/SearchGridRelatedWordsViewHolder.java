package com.ss.android.ugc.aweme.search.viewholder;

import X.C0G0D;
import X.C0XNL;
import X.C0Z1B;
import X.C1168140gOX;
import X.C1170490gSK;
import X.C1170520gSN;
import X.C1181130gjU;
import X.C864730XpM;
import X.C882260YcX;
import X.C938603ev;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.DoubleColumnRSOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.RsStyleOptEnableExperiment;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes15.dex */
public final class SearchGridRelatedWordsViewHolder extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int o = 0;
    public final LinearLayout a;
    public final View b;
    public final LinearLayout c;
    public final LinearLayout d;
    public RecommendWordMob e;
    public ItemMobParam f;
    public List<? extends RelatedSearchWordItem> g;
    public final Lazy h;
    public final Lazy i;
    public final float j;
    public final float k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f12154m;
    public Integer n;

    public final float i2() {
        return ((Number) this.h.getValue()).floatValue();
    }

    public final int j2() {
        Integer num = this.n;
        if (num != null) {
            return num.intValue();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) i2(), 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        View view = this.c;
        if (view == null) {
            view = this.b;
        }
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt((((((((Number) this.i.getValue()).intValue() - view.getMeasuredHeight()) - this.j) - this.k) - (this.l * (DoubleColumnRSOptExperiment.LIZ() - 1))) - this.f12154m) / DoubleColumnRSOptExperiment.LIZ());
        this.n = Integer.valueOf(iRoundToInt);
        return iRoundToInt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchGridRelatedWordsViewHolder(View itemView) {
        float fLIZ;
        float fLIZ2;
        float fLIZ3;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4_2_res_0x7f0acafb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4iv_res_0x7f0ac60e);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4iu_res_0x7f0ac60d);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_0);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(itemView, 687));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(itemView, this, 91));
        Boolean boolLIZ = DoubleColumnRSOptExperiment.LIZIZ().LIZ();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolLIZ, bool)) {
            fLIZ = C938603ev.LIZ(16);
        } else {
            fLIZ = C938603ev.LIZ(12);
        }
        this.j = fLIZ;
        if (((Boolean) DoubleColumnRSOptExperiment.LIZLLL.getValue()).booleanValue()) {
            fLIZ2 = C938603ev.LIZ(12);
        } else {
            fLIZ2 = C938603ev.LIZ(8);
        }
        this.k = fLIZ2;
        this.l = C938603ev.LIZ(8);
        if (Intrinsics.areEqual(DoubleColumnRSOptExperiment.LIZIZ().LIZ(), bool)) {
            fLIZ3 = C938603ev.LIZ(16);
        } else {
            fLIZ3 = C938603ev.LIZ(12);
        }
        this.f12154m = fLIZ3;
        if (Intrinsics.areEqual(DoubleColumnRSOptExperiment.LIZIZ().LIZJ(), bool) && imageView != null) {
            DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.TextPrimary));
        }
    }

    public final void h2(ItemMobParam itemMobParam, RecommendWordMob recommendWordMob, List list) throws Throwable {
        String queryId;
        String queryId2;
        String id;
        Integer numValueOf;
        float f;
        LinearLayout linearLayout;
        TextView textView;
        String str;
        this.e = recommendWordMob;
        this.f = itemMobParam;
        if (!RsStyleOptEnableExperiment.LIZ() || (list != null && list.size() >= DoubleColumnRSOptExperiment.LIZ())) {
            List listLIZ = C0G0D.LIZ(list);
            if (RsStyleOptEnableExperiment.LIZ()) {
                this.g = listLIZ.subList(0, Math.min(DoubleColumnRSOptExperiment.LIZ(), listLIZ.size()));
                View view = this.c;
                if (view == null) {
                    view = this.b;
                }
                C864730XpM.LJI(view, (int) this.j, 0, (int) this.k);
                View view2 = this.b;
                if ((view2 instanceof DmtTextView) && (textView = (TextView) view2) != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.TextPrimary));
                }
                if (((Boolean) DoubleColumnRSOptExperiment.LIZLLL.getValue()).booleanValue() && (linearLayout = this.d) != null) {
                    linearLayout.setPadding((int) C938603ev.LIZ(8), 0, (int) C938603ev.LIZ(8), 0);
                }
            } else {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iLIZ = C882260YcX.LIZ(context);
                if (iLIZ > 0) {
                    this.g = listLIZ.subList(0, Math.min(iLIZ, listLIZ.size()));
                }
                int i = C882260YcX.LIZIZ;
                ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i;
                ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i;
            }
            List<? extends RelatedSearchWordItem> list2 = this.g;
            Intrinsics.checkNotNull(list2);
            final int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final RelatedSearchWordItem relatedSearchWordItem = (RelatedSearchWordItem) obj;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.itemView.getContext()), R.layout.__res_0x7f0d31c6, this.a, false);
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id._3lo_res_0x7f0ac033);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setTag(textView2);
                    Integer numLIZLLL = DoubleColumnRSOptExperiment.LIZIZ().LIZLLL();
                    if (numLIZLLL != null) {
                        int iIntValue = numLIZLLL.intValue();
                        if (textView2 != null && Math.floor(j2() / textView2.getLineHeight()) >= iIntValue) {
                            textView2.setMaxLines(iIntValue);
                        }
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    if (RsStyleOptEnableExperiment.LIZ()) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setBackgroundResource(R.drawable.__res_0x7f085436);
                        IMExtKt.setHeight(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, j2());
                        Intrinsics.checkNotNull(this.g);
                        if (i2 == r0.size() - 1) {
                            f = this.f12154m;
                        } else {
                            f = this.l;
                        }
                        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams3).setMargins(0, 0, 0, (int) f);
                    } else {
                        ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams4).setMargins(0, 0, 0, (int) C938603ev.LIZ(12));
                    }
                    this.a.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(0);
                Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type android.widget.TextView");
                TextView textView3 = (TextView) tag;
                textView3.setText(relatedSearchWordItem.getRelatedWord());
                textView3.setText(relatedSearchWordItem.getRelatedWord());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.search.viewholder.SearchGridRelatedWordsViewHolder$bindWord$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) throws JSONException {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, SearchGridRelatedWordsViewHolder$bindWord$1.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(SearchGridRelatedWordsViewHolder$bindWord$1 searchGridRelatedWordsViewHolder$bindWord$1, View view3) throws JSONException {
                        String queryId3;
                        String id2;
                        FragmentActivity fragmentActivity;
                        String searchStyle;
                        SearchEnterParam searchEnterParam;
                        String str2;
                        searchGridRelatedWordsViewHolder$bindWord$1.getClass();
                        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
                        RecommendWordMob recommendWordMob2 = searchGridRelatedWordsViewHolder$bindWord$1.a.e;
                        String simpleName = null;
                        if (recommendWordMob2 != null) {
                            queryId3 = recommendWordMob2.getQueryId();
                        } else {
                            queryId3 = null;
                        }
                        trendingWordsClickMobEvent.LJLLLLLL(queryId3);
                        trendingWordsClickMobEvent.LLIIL("related_search");
                        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i2));
                        trendingWordsClickMobEvent.LLIIIZ(relatedSearchWordItem.getRelatedWord());
                        ItemMobParam itemMobParam2 = searchGridRelatedWordsViewHolder$bindWord$1.a.f;
                        Intrinsics.checkNotNull(itemMobParam2);
                        trendingWordsClickMobEvent.LJJLL(itemMobParam2.LJIIL);
                        ItemMobParam itemMobParam3 = searchGridRelatedWordsViewHolder$bindWord$1.a.f;
                        Intrinsics.checkNotNull(itemMobParam3);
                        trendingWordsClickMobEvent.LJJLIIIJ(itemMobParam3.LJIILJJIL);
                        ItemMobParam itemMobParam4 = searchGridRelatedWordsViewHolder$bindWord$1.a.f;
                        Intrinsics.checkNotNull(itemMobParam4);
                        trendingWordsClickMobEvent.LJZ(itemMobParam4.LJFF);
                        trendingWordsClickMobEvent.LJZI(UGCMonitor.TYPE_VIDEO);
                        Word word = relatedSearchWordItem.getWord();
                        if (word != null) {
                            id2 = word.getId();
                        } else {
                            id2 = null;
                        }
                        trendingWordsClickMobEvent.LJJIJIL(id2);
                        trendingWordsClickMobEvent.LJLJLJ();
                        trendingWordsClickMobEvent.post();
                        SearchResultParam searchResultParam = new SearchResultParam();
                        searchResultParam.setSearchFrom("related_search_keywords");
                        searchResultParam.setKeyword(relatedSearchWordItem.getRelatedWord());
                        Context context2 = searchGridRelatedWordsViewHolder$bindWord$1.a.itemView.getContext();
                        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                            RelatedSearchWordItem relatedSearchWordItem2 = relatedSearchWordItem;
                            SearchGridRelatedWordsViewHolder searchGridRelatedWordsViewHolder = searchGridRelatedWordsViewHolder$bindWord$1.a;
                            SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
                            if (searchEnterParamLJIJJLI != null) {
                                searchStyle = searchEnterParamLJIJJLI.getSearchStyle();
                            } else {
                                searchStyle = null;
                            }
                            if (C1168140gOX.LJII(searchEnterParamLJIJJLI)) {
                                searchStyle = null;
                            }
                            if (searchEnterParamLJIJJLI == null) {
                                searchEnterParam = new SearchEnterParam(null, null, "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, false, false, null, false, false, false, null, null, null, null, 0L, 0L, null, null, null, "", null, 1, "general", null, -1, null, null, null, null, null, null, null, null, null, -1, -1, -1, false, new ChannelLogData(null, null, null), false, null, -1, false, null, null, null, null, "", "", null, null, null, null, null, "", null, 0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, 1, 0.7f, 0, 0, 0, null, null, false, null, null, null, null, null, null, null, null, null, null, false, false, false, false, false, null, 0, true, false, null, null, null, null, null, null, null, null, null, 0L, 0L, null, null, 0, null, null, null, null, null, null, false, false, null, null, null, null, null, null);
                            } else {
                                searchEnterParam = searchEnterParamLJIJJLI;
                            }
                            String relatedWord = relatedSearchWordItem2.getRelatedWord();
                            ItemMobParam itemMobParam5 = searchGridRelatedWordsViewHolder.f;
                            if (itemMobParam5 == null || (str2 = itemMobParam5.LIZLLL) == null) {
                                str2 = "";
                            }
                            SearchEnterParam searchEnterParamCopy = searchEnterParam.copy(searchEnterParam.sugHint, searchEnterParam.enterSearchFrom, searchEnterParam.enterBarFrom, searchEnterParam.enterFromSecond, searchEnterParam.previousPage, searchEnterParam.groupId, searchEnterParam.enterGroupId, searchEnterParam.trendingWordsFrom, searchEnterParam.poiId, searchEnterParam.isAnchor, searchEnterParam.anchorId, searchEnterParam.authorId, searchEnterParam.ruleId, searchEnterParam.authorName, searchEnterParam.showContent, searchEnterParam.showContentGid, searchEnterParam.displayHint, "", searchEnterParam.searchHintIcon, searchEnterParam.hintIconText, searchEnterParam.hintIconTagType, searchEnterParam.hintIconRecommendReason, searchEnterParam.searchHintWordId, searchEnterParam.searchHintWordLogId, searchEnterParam.shouldShowScanView, searchEnterParam.shouldShowSug, true, searchEnterParam.shouldHideSearchTitleBar, searchEnterParam.pageTitle, searchEnterParam.onlyShowTargetTable, searchEnterParam.forceUseOldSearchResultPage, searchEnterParam.shouldHideTabList, searchEnterParam.videoPhWord, searchEnterParam.videoPhWordInfo, searchEnterParam.hotListKeyword, searchEnterParam.hotListParam, searchEnterParam.feedPlayDuration, searchEnterParam.feedPlayDurationForTotal, searchEnterParam.commentSearchId, searchStyle, searchEnterParam.passThroughMarketingInfo, searchEnterParam.intermediatePageParams, searchEnterParam.skipHistoryWordStoreEnterMethod, searchEnterParam.showKeyboard, str2, searchEnterParam.commentText, searchEnterParam.isEntity, searchEnterParam.widgetType, searchEnterParam.widgetId, searchEnterParam.addWidgetType, searchEnterParam.addWidgetFromTokenType, searchEnterParam.widgetFromTokenType, searchEnterParam.widgetToolType, searchEnterParam.widgetInstallType, searchEnterParam.wordsContent, searchEnterParam.widgetSearchExtra, searchEnterParam.tabStatus, searchEnterParam.initialTabStatus, searchEnterParam.closeTransition, searchEnterParam.closeLastActFadeAnim, searchEnterParam.entranceChannelLogData, searchEnterParam.sendPullSearchSuccess, searchEnterParam.extra, searchEnterParam.showLoadingWhenLoadPlugin, false, searchEnterParam.ecomSceneId, searchEnterParam.homepageMallSearchStyle, searchEnterParam.homepageMallSearchButton, searchEnterParam.ecommercePassThroughParams, searchEnterParam.apiParam, searchEnterParam.searchJson, searchEnterParam.searchConfig, searchEnterParam.entranceTab, searchEnterParam.ecomMarketAddress, searchEnterParam.shouldKeepOneCommodityTab, searchEnterParam.shouldShieldSommodityToolbarFunction, searchEnterParam.searchChannel, null, searchEnterParam.searchCount, searchEnterParam.lastScene, searchEnterParam.commentPanelIsOpened, searchEnterParam.fromGid, searchEnterParam.fromGroupId, searchEnterParam.groupResultId, searchEnterParam.wordSource, searchEnterParam.reason, searchEnterParam.pictureUrl, searchEnterParam.pageName, searchEnterParam.nationalTaskParams, searchEnterParam.mobParamsExtra, searchEnterParam.generalSearchMultiColumnCount, searchEnterParam.videoInfoExtra, searchEnterParam.sugExtra, C1170520gSN.LIZ(searchEnterParamLJIJJLI), searchEnterParam.floatScreen, searchEnterParam.shouldSetBackgroundWhenPartShow, searchEnterParam.isLife7Page, searchEnterParam.showLifeFloatingBar, searchEnterParam.customStyle, relatedWord, searchEnterParam.isHalfScreenPhotoSearch, searchEnterParam.spuId, searchEnterParam.awemeLifeChannel, searchEnterParam.richSugPoiId, searchEnterParam.challengeHashtagId, searchEnterParam.awemeId, searchEnterParam.clientEngineExtra, searchEnterParam.clientServerExtra, searchEnterParam.experienceExtra, searchEnterParam.sourceBtmToken, searchEnterParam.preEnterMethod, searchEnterParam.gsTouchPrefetch, searchEnterParam.intermediatePrefetch, searchEnterParam.coinTouchPrefetch, searchEnterParam.hotTouchPrefetch, searchEnterParam.liveStatusTouchPrefetch, searchEnterParam.penetrateParams, searchEnterParam.wordsPosition, searchEnterParam.isFirstOpenContainerPage, searchEnterParam.isHalfScreen, searchEnterParam.lifeHomepageFreshType, searchEnterParam.saleChannel, searchEnterParam.isMoreCompilation, searchEnterParam.lifeHistoryKey, searchEnterParam.isLifeActivity, searchEnterParam.clientServerParams, searchEnterParam.lifeLogConfig, searchEnterParam.lifePageConfigKey, searchEnterParam.defaultLifeTab, searchEnterParam.clickTime, searchEnterParam.routerTime, searchEnterParam.searchFrom, searchEnterParam.enterMethod, searchEnterParam.transitionAnimationType, searchEnterParam.danmuIsShow, searchEnterParam.fixedTabMap, searchEnterParam.productType, searchEnterParam.seriesInfo, searchEnterParam.pageUiConfig, searchEnterParam.passThroughParams, searchEnterParam.coldBack2Feed, searchEnterParam.openVosPanel, searchEnterParam.searchEventParamsExtra, searchEnterParam.searchHybridInfoString, searchEnterParam.aiVoiceString, searchEnterParam.hubbleNewFrameworkParamString, searchEnterParam.lifeLogicExtra, searchEnterParam.lifeMallDiscounts);
                            C0Z1B.LIZJ(searchEnterParamCopy, new ALambdaS494S0200000_21(relatedSearchWordItem2, fragmentActivity, 64));
                            Context context3 = searchGridRelatedWordsViewHolder.itemView.getContext();
                            Intrinsics.checkNotNull(searchResultParam);
                            C1170490gSK.LIZLLL(context3, searchResultParam, searchEnterParamCopy, null, null, 0L, 56);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(searchGridRelatedWordsViewHolder$bindWord$1.toString());
                                sb.append(',');
                                if (view3 != null) {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vie.SearchGridRelatedWordsViewHolder$bindWord$1", "com_ss_android_ugc_aweme_search_viewholder_SearchGridRelatedWordsViewHolder$bindWord$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                RecommendWordMob recommendWordMob2 = this.e;
                if (recommendWordMob2 != null) {
                    queryId2 = recommendWordMob2.getQueryId();
                } else {
                    queryId2 = null;
                }
                trendingWordsShowMobEvent.LJLLLLLL(queryId2);
                trendingWordsShowMobEvent.LLIIL("related_search");
                trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i2));
                trendingWordsShowMobEvent.LLIIIZ(relatedSearchWordItem.getRelatedWord());
                ItemMobParam itemMobParam2 = this.f;
                Intrinsics.checkNotNull(itemMobParam2);
                trendingWordsShowMobEvent.LJJLL(itemMobParam2.LJIIL);
                ItemMobParam itemMobParam3 = this.f;
                Intrinsics.checkNotNull(itemMobParam3);
                trendingWordsShowMobEvent.LJJLIIIJ(itemMobParam3.LJIILJJIL);
                ItemMobParam itemMobParam4 = this.f;
                Intrinsics.checkNotNull(itemMobParam4);
                trendingWordsShowMobEvent.LJZ(itemMobParam4.LJFF);
                trendingWordsShowMobEvent.LJZI(UGCMonitor.TYPE_VIDEO);
                Word word = relatedSearchWordItem.getWord();
                if (word != null) {
                    id = word.getId();
                } else {
                    id = null;
                }
                trendingWordsShowMobEvent.LJJIJIL(id);
                ItemMobParam itemMobParam5 = this.f;
                if (itemMobParam5 != null) {
                    numValueOf = Integer.valueOf(itemMobParam5.LJIIZILJ);
                } else {
                    numValueOf = null;
                }
                trendingWordsShowMobEvent.LJJLIIJ(numValueOf);
                trendingWordsShowMobEvent.LJLJLJ();
                trendingWordsShowMobEvent.post();
                i2 = i3;
            }
            int childCount = this.a.getChildCount();
            if (childCount > listLIZ.size()) {
                for (int size = listLIZ.size(); size < childCount; size++) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a, size).setVisibility(8);
                }
            }
            List<? extends RelatedSearchWordItem> list3 = this.g;
            Intrinsics.checkNotNull(list3);
            int size2 = list3.size();
            TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
            RecommendWordMob recommendWordMob3 = this.e;
            if (recommendWordMob3 != null) {
                queryId = recommendWordMob3.getQueryId();
            } else {
                queryId = null;
            }
            trendingShowMobEvent.LJLLLLLL(queryId);
            trendingShowMobEvent.LLIIL("related_search");
            trendingShowMobEvent.LLIIJI(Integer.valueOf(size2));
            ItemMobParam itemMobParam6 = this.f;
            Intrinsics.checkNotNull(itemMobParam6);
            trendingShowMobEvent.LJJLL(itemMobParam6.LJIIL);
            ItemMobParam itemMobParam7 = this.f;
            Intrinsics.checkNotNull(itemMobParam7);
            trendingShowMobEvent.LJJLIIIJ(itemMobParam7.LJIILJJIL);
            ItemMobParam itemMobParam8 = this.f;
            Intrinsics.checkNotNull(itemMobParam8);
            trendingShowMobEvent.LJZ(itemMobParam8.LJFF);
            trendingShowMobEvent.LJLJLJ();
            trendingShowMobEvent.LJZI(UGCMonitor.TYPE_VIDEO);
            trendingShowMobEvent.post();
            return;
        }
        EnsureManager.ensureNotReachHere("video search rs data invalid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check data failed, rs card won't show, imprId = ");
        if (itemMobParam != null) {
            str = itemMobParam.LJIILJJIL;
        } else {
            str = null;
        }
        sb.append(str);
        C1181130gjU.LIZJ("SearchGridRelatedWordsViewHolder", StringBuilderCache.release(sb));
    }
}

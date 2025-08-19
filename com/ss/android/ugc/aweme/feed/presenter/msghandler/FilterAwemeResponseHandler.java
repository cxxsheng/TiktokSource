package com.ss.android.ugc.aweme.feed.presenter.msghandler;

import X.C01BN;
import X.C0G0D;
import X.C0UGS;
import X.C1011320cJb;
import X.C1020630cYc;
import X.C1020750cYo;
import X.C1023950cdy;
import X.C1271630j5S;
import X.C1544500qBZ;
import X.C1675190taM;
import X.C1675600tb1;
import X.C172600ef;
import X.C1E0O;
import X.C21629519e6;
import X.C904940ZVh;
import X.C920790Zxa;
import X.C930360aD1;
import X.C938320aPr;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020340cY9;
import X.InterfaceC1024010ce4;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedRawAdLogService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.ContextTargetAwemeManager;
import com.ss.android.ugc.aweme.commercialize.rank.AdPitayaReRankClientAbModel;
import com.ss.android.ugc.aweme.commercialize.rank.IContextTargetAdService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.alien_card.frequency_control.FeedAlienCardControlDeleteCardOpt;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateDownGradeSetting;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardControlType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.sticker.FeedStickerReverseExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.monitor.PreviewScene;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class FilterAwemeResponseHandler implements InterfaceC1020310cY6<C1020750cYo<FeedItemList>, C1020630cYc> {
    public static final C0UGS Companion = new Object() { // from class: X.0UGS
    };
    public static boolean isFirstRefresh = true;
    public final String TAG = "FeedFetchModel";
    public HashMap<String, Boolean> awemeListAidMap = new HashMap<>();
    public final Lazy feedDataHandleStream$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(558));
    public boolean mHasPendingFilterByFollow;

    @Override // X.InterfaceC1020310cY6
    public CoroutineDispatcher dispatcher() {
        return null;
    }

    private final InterfaceC1024010ce4 getFeedDataHandleStream() {
        return (InterfaceC1024010ce4) this.feedDataHandleStream$delegate.getValue();
    }

    @Override // X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FeedItemList>, C1020630cYc> chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return true;
    }

    private final boolean awemeListAidMapContainesKey(String str) {
        if (this.awemeListAidMap.size() != 0 && this.awemeListAidMap.containsKey(str)) {
            return true;
        }
        return false;
    }

    private final boolean enableReceiveFilter(Aweme aweme) {
        if (!aweme.isAd()) {
            return true;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        Intrinsics.checkNotNull(awemeRawAdLIZIZ);
        return awemeRawAdLIZIZ.isEnableFilterSameVideo();
    }

    private final void mobVsShow(Aweme aweme) {
        IAppLogDepend iAppLogDepend;
        if (aweme.isVS() && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            iAppLogDepend.onEventV3Map("vs_distribution_feed_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("aweme_id", aweme.getAid())));
        }
    }

    private final void filterInvalidPhotos(FeedItemList feedItemList) {
        List<Aweme> items;
        Iterator<Aweme> it;
        if (feedItemList == null || (items = feedItemList.getItems()) == null || (it = items.iterator()) == null) {
            return;
        }
        while (it.hasNext()) {
            if (PhotosService.LIZIZ.LJIJJ(it.next())) {
                it.remove();
            }
        }
    }

    private final void filterStickerAweme(FeedItemList feedItemList) {
        List<Aweme> items;
        Iterator<Aweme> it;
        if (FeedStickerReverseExperiment.LIZ() != 2 || feedItemList == null || (items = feedItemList.getItems()) == null || (it = items.iterator()) == null) {
            return;
        }
        while (it.hasNext()) {
            if (FeedStickerReverseExperiment.LIZIZ(it.next())) {
                it.remove();
            }
        }
    }

    private final void recordGetAntiAddictionVideoTimeIfNeeded(FeedItemList feedItemList) {
        List<Aweme> items;
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            if ((items instanceof Collection) && items.isEmpty()) {
                return;
            }
            for (Aweme aweme : items) {
                if (aweme != null && aweme.isRelieve()) {
                    ComplianceServiceProvider.antiAddictionService().LIZLLL();
                    return;
                }
            }
        }
    }

    @Deprecated(message = "废弃，有有刷必映的广告没有上线")
    private final void filterAdWithContextTarget(FeedItemList feedItemList) {
        IContextTargetAdService iContextTargetAdServiceLIZIZ;
        if (feedItemList == null) {
            return;
        }
        Iterator it = C0G0D.LIZIZ(feedItemList.getItems()).iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            C938320aPr.LIZIZ.LIZJ(16, aweme);
            if (aweme.isAd()) {
                Lazy<AdPitayaReRankClientAbModel> lazy = ContextTargetAwemeManager.LIZ;
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IContextTargetAdService.class, false);
                if (serviceFromMap != null) {
                    iContextTargetAdServiceLIZIZ = (IContextTargetAdService) serviceFromMap;
                } else {
                    iContextTargetAdServiceLIZIZ = ContextTargetAwemeManager.LIZIZ();
                }
                Intrinsics.checkNotNull(aweme);
                if (iContextTargetAdServiceLIZIZ.LIZ(aweme)) {
                    it.remove();
                }
            }
        }
    }

    private final void filterReportedLiveAweme(FeedItemList feedItemList) {
        List<String> listLJZ;
        if (feedItemList != null && !CollectionUtils.isEmpty(feedItemList.getItems()) && (listLJZ = LiveOuterService.LLLLLLIL().LJZ()) != null && !listLJZ.isEmpty()) {
            Iterator it = C0G0D.LIZIZ(feedItemList.getItems()).iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (aweme != null && aweme.isLive() && listLJZ.contains(aweme.getAid())) {
                    it.remove();
                }
            }
        }
    }

    private final void recordHistoryData(FeedItemList feedItemList) {
        List<Aweme> items;
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            for (Aweme aweme : items) {
                if (FeedAlienCardControlDeleteCardOpt.LIZ()) {
                    Set<String> set = C1675600tb1.LIZ;
                    if (C1675600tb1.LIZLLL(aweme)) {
                    }
                }
                String aid = aweme.getAid();
                if (aid != null && !Intrinsics.areEqual(aid, "")) {
                    this.awemeListAidMap.put(aid, Boolean.valueOf(aweme.isAd()));
                }
            }
        }
    }

    private final void handlePendingFilterByFollowFeed(FeedItemList feedItemList) throws JSONException {
        if (feedItemList != null && !CollectionUtils.isEmpty(feedItemList.getItems())) {
            C1023950cdy.LIZ.getClass();
            if (ABManager.getInstance().getBooleanValue(true, "enable_recommend_filter_follow", 31744, false) && (!C1023950cdy.LIZJ.isEmpty()) && C1023950cdy.LIZIZ) {
                Iterator it = C0G0D.LIZIZ(feedItemList.getItems()).iterator();
                while (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    if (aweme != null) {
                        C1023950cdy.LIZ.getClass();
                        if (CollectionsKt___CollectionsKt.contains(C1023950cdy.LIZJ, aweme.getAid())) {
                            it.remove();
                            monitorFollowDeleteDuplicate(aweme, 2);
                            String str = this.TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("handlePendingFilterByFollowFeed(), remove aweme id ");
                            sb.append(aweme.getAid());
                            CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb));
                        }
                    }
                }
                C1023950cdy.LIZ.getClass();
                C1023950cdy.LIZIZ = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e6  */
    /* JADX WARN: Type inference failed for: r0v70, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void filterLiveAndVSAweme(com.ss.android.ugc.aweme.feed.model.FeedItemList r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.FilterAwemeResponseHandler.filterLiveAndVSAweme(com.ss.android.ugc.aweme.feed.model.FeedItemList):void");
    }

    private final boolean dataFlowContainsKey(C1020630cYc c1020630cYc, Aweme aweme) {
        List<Aweme> items = c1020630cYc.getItems();
        if (items == null || items.isEmpty()) {
            return false;
        }
        FeedItemList data = c1020630cYc.getData();
        Intrinsics.checkNotNull(data);
        if (C21629519e6.LJIIL(aweme, data.getItems()) < 0) {
            return false;
        }
        return true;
    }

    private final boolean filterFormatLive(List<? extends Aweme> list, Aweme aweme) {
        try {
            if (!C1E0O.LIZ().LIZ() || aweme.getAwemeType() != 162 || aweme.isAvatarLive != 1 || list == null || list.isEmpty()) {
                return false;
            }
            if (C21629519e6.LJIIL(aweme, list) >= 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pre.msg.fil49", "filterFormatLive", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }

    private final String join(List<String> list, String str) {
        if (CollectionUtils.isEmpty(list)) {
            return "";
        }
        StringBuilder sb = null;
        for (String str2 : list) {
            if (sb != null) {
                sb.append(str);
            } else {
                sb = new StringBuilder();
            }
            sb.append(str2);
        }
        return String.valueOf(sb);
    }

    private final void mobLiveShowFailed(Aweme aweme, String str) {
        IAppLogDepend iAppLogDepend;
        if (!aweme.isVS() && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            Pair[] pairArr = new Pair[2];
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            pairArr[0] = TuplesKt.to("aweme_id", aid);
            pairArr[1] = TuplesKt.to("failed_reason", String.valueOf(str));
            iAppLogDepend.onEventV3Map("livesdk_preview_show_failed", MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    private final void mobLiveShowFilter(Aweme aweme, String str) throws JSONException {
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            iLiveOuterServiceLLLLLLIL.LJJIII();
            C904940ZVh c904940ZVh = C904940ZVh.LIZ;
            PreviewScene previewScene = PreviewScene.RECOMMEND_FEED;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aweme_id", aweme.getAid());
            jSONObject.put("request_id", aweme.getRequestId());
            c904940ZVh.LIZLLL(previewScene, str, jSONObject);
        }
    }

    private final void mobVsShowFailed(Aweme aweme, String str) {
        IAppLogDepend iAppLogDepend;
        if (aweme.isVS() && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            iAppLogDepend.onEventV3Map("vs_distribution_feed_show_failed", MapsKt__MapsKt.mapOf(TuplesKt.to("aweme_id", aweme.getAid()), TuplesKt.to("failed_reason", String.valueOf(str))));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        r1 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void filterAntiAddictVideo(com.ss.android.ugc.aweme.feed.model.FeedItemList r6, int r7) {
        /*
            r5 = this;
            if (r6 == 0) goto Le
            java.util.List r0 = r6.getItems()
            if (r0 == 0) goto Le
            java.util.Iterator r4 = r0.iterator()
            if (r4 != 0) goto Lf
        Le:
            return
        Lf:
            boolean r0 = r4.hasNext()
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L32
            java.lang.Object r1 = r4.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            if (r1 == 0) goto Lf
            boolean r0 = r1.isRelieve()
            if (r0 != r3) goto Lf
            com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.antiAddictionService()
            boolean r0 = r0.LJJIII(r1)
            if (r0 == 0) goto L45
            r4.remove()
        L32:
            r1 = 0
        L33:
            boolean r0 = com.ss.android.ugc.aweme.feed.presenter.msghandler.FilterAwemeResponseHandler.isFirstRefresh
            if (r0 != 0) goto L42
            if (r7 != r3) goto L42
            if (r1 != 0) goto L42
            com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.antiAddictionService()
            r0.LJJIJIL()
        L42:
            com.ss.android.ugc.aweme.feed.presenter.msghandler.FilterAwemeResponseHandler.isFirstRefresh = r2
            return
        L45:
            r1 = 1
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.FilterAwemeResponseHandler.filterAntiAddictVideo(com.ss.android.ugc.aweme.feed.model.FeedItemList, int):void");
    }

    private final void logFeedFilter(Aweme aweme, boolean z) {
        int i;
        int i2 = 2;
        if (aweme.isAd()) {
            IFeedRawAdLogService iFeedRawAdLogServiceLJLLI = FeedRawAdLogServiceImpl.LJLLI();
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            iFeedRawAdLogServiceLJLLI.LJJ(applicationContext, aweme, i);
        }
        if (enableReceiveFilter(aweme)) {
            if (aweme.isAd() && !CommonAdDataBaseUtils.LJJJJL(aweme)) {
                FeedRawAdLogServiceImpl.LJLLI().LJJJJZI(AppContextManager.INSTANCE.getApplicationContext(), aweme);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (z) {
                i2 = 1;
            }
            eventMapBuilderNewBuilder.appendParam("failed_reason", i2);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getGroupIdForMob());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("vv_failed", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.msghandler.FilterAwemeResponseHandler", "com.ss.android.ugc.aweme.feed.presenter.msghandler.FilterAwemeResponseHandler", "logFeedFilter", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
        }
    }

    private final void monitorFollowDeleteDuplicate(Aweme aweme, int i) throws JSONException {
        if (aweme == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aid", aweme.getAid());
            jSONObject.put("aweme_type", aweme.getAwemeType());
            jSONObject.put("request_id", RequestIdService.LJ().LIZIZ(0, aweme));
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("follow_duplicate_filter : ");
            sb.append(jSONObject);
            CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb));
            ApmAgent.monitorStatusRate("follow_duplicate_filter", i, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre.msg.fil49", "mofoldeldup", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
    }

    private final void removeFatal(String str, C1020630cYc c1020630cYc) {
        FeedItemList data = c1020630cYc.getData();
        if (data != null && data.getItems() != null && !C0G0D.LIZIZ(data.getItems()).isEmpty()) {
            Iterator it = C0G0D.LIZIZ(data.getItems()).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Aweme aweme = (Aweme) next;
                if (!TextUtils.isEmpty(aweme.getAid()) && Intrinsics.areEqual(aweme.getAid(), str)) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public final List<Aweme> getFilteredAwemeList(FeedItemList feedItemList, Aweme aweme) throws JSONException {
        List<Aweme> listLIZIZ;
        int iIndexOf;
        if (feedItemList == null) {
            this.mHasPendingFilterByFollow = true;
            return null;
        }
        this.mHasPendingFilterByFollow = false;
        if (aweme == null || CollectionUtils.isEmpty(feedItemList.getItems()) || ((iIndexOf = (listLIZIZ = C0G0D.LIZIZ(feedItemList.getItems())).indexOf(aweme)) < 0 && iIndexOf >= listLIZIZ.size() - 1)) {
            return null;
        }
        int size = listLIZIZ.size() - 1;
        int i = iIndexOf + 1;
        int i2 = 0;
        if (i <= size) {
            while (true) {
                Aweme aweme2 = listLIZIZ.get(size);
                if (aweme2 != null) {
                    C1023950cdy.LIZ.getClass();
                    if (CollectionsKt___CollectionsKt.contains(C1023950cdy.LIZJ, aweme2.getAid())) {
                        listLIZIZ.remove(size);
                        i2++;
                        monitorFollowDeleteDuplicate(aweme2, 1);
                    }
                }
                if (size == i) {
                    break;
                }
                size--;
            }
        }
        C1023950cdy.LIZ.getClass();
        C1023950cdy.LIZIZ = false;
        if (i2 <= 0) {
            return null;
        }
        return listLIZIZ;
    }

    private final void filterAlienCardAweme(FeedItemList feedItemList, Fragment fragment) {
        List<Aweme> items;
        Iterator<Aweme> it;
        String imprId;
        boolean z;
        String str;
        Integer numValueOf;
        if (feedItemList != null && (items = feedItemList.getItems()) != null && (it = items.iterator()) != null) {
            boolean zLIZ = C01BN.LIZ();
            AlienCardTemplateManager.LIZ.getClass();
            boolean zLJJ = AlienCardTemplateManager.LJJ();
            LogPbBean logPb = feedItemList.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            } else {
                imprId = null;
            }
            while (it.hasNext()) {
                Aweme next = it.next();
                Set<String> set = C1675600tb1.LIZ;
                if (next != null && (C1675600tb1.LJIIL(next) || C1675600tb1.LJIILIIL(next) || C1675600tb1.LJIIIIZZ(next) || C1675600tb1.LJIIJ(next) || C1675600tb1.LIZLLL(next) || C1675600tb1.LJIIJJI(next))) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (zLIZ) {
                        it.remove();
                        AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                        AlienCardControlType alienCardControlType = AlienCardControlType.REVERSE;
                        alienCardTemplateManager.getClass();
                        AlienCardTemplateManager.LJJII(fragment, next, alienCardControlType);
                        alienCardTemplateManager.getClass();
                        AlienCardTemplateManager.LJJI(next, "onFilter: reverse", "homepage_hot");
                        if (C1675600tb1.LJ(next)) {
                            C1675190taM.LJII(next, "homepage_hot", "feed_card_reverse", imprId, null);
                        }
                    } else if (C1011320cJb.LIZ) {
                        it.remove();
                        AlienCardTemplateManager alienCardTemplateManager2 = AlienCardTemplateManager.LIZ;
                        AlienCardControlType alienCardControlType2 = AlienCardControlType.POWER_DEGRADE;
                        alienCardTemplateManager2.getClass();
                        AlienCardTemplateManager.LJJII(fragment, next, alienCardControlType2);
                        alienCardTemplateManager2.getClass();
                        AlienCardTemplateManager.LJJI(next, "onFilter: power degrade", "homepage_hot");
                        if (C1675600tb1.LJ(next)) {
                            C1675190taM.LJII(next, "homepage_hot", "low_power_downgrade", imprId, null);
                        }
                    }
                }
                if (C1675600tb1.LJ(next)) {
                    if (zLJJ) {
                        it.remove();
                        AlienCardTemplateManager.LIZ.getClass();
                        AlienCardTemplateManager.LJJI(next, "onFilter: mode disable", "homepage_hot");
                        C1675190taM.LJII(next, "homepage_hot", "feed_mode_error", imprId, null);
                    } else if (AlienCardTemplateDownGradeSetting.LIZ()) {
                        it.remove();
                        AlienCardTemplateManager.LIZ.getClass();
                        AlienCardTemplateManager.LJJI(next, "onFilter: downgrade", "homepage_hot");
                        C1675190taM.LJII(next, "homepage_hot", "template_downgrade", imprId, null);
                    } else {
                        FeedEventCardInfo feedEventCardInfo = next.feedEventCardInfo;
                        if (feedEventCardInfo != null) {
                            str = feedEventCardInfo.businessId;
                        } else {
                            str = null;
                        }
                        if (AlienCardTemplateDownGradeSetting.LIZIZ(str)) {
                            it.remove();
                            AlienCardTemplateManager.LIZ.getClass();
                            AlienCardTemplateManager.LJJI(next, "onFilter: downgrade", "homepage_hot");
                            C1675190taM.LJII(next, "homepage_hot", "business_downgrade", imprId, null);
                        } else {
                            AlienCardTemplateManager alienCardTemplateManager3 = AlienCardTemplateManager.LIZ;
                            alienCardTemplateManager3.getClass();
                            if (!AlienCardTemplateManager.LJIJJLI(next)) {
                                it.remove();
                                alienCardTemplateManager3.getClass();
                                AlienCardTemplateManager.LJJI(next, "onFilter: data error", "homepage_hot");
                                C1675190taM.LJII(next, "homepage_hot", "template_data_invalid", imprId, null);
                            } else {
                                List<Aweme> items2 = feedItemList.getItems();
                                if (items2 != null) {
                                    numValueOf = Integer.valueOf(items2.indexOf(next));
                                } else {
                                    numValueOf = null;
                                }
                                if (AlienCardTemplateManager.LJIIIZ(next, numValueOf, "homepage_hot")) {
                                    it.remove();
                                    alienCardTemplateManager3.getClass();
                                    AlienCardTemplateManager.LJJI(next, "onFilter: business filter", "homepage_hot");
                                    C1675190taM.LJII(next, "homepage_hot", "cancel_by_business", imprId, null);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0366  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0Vuz] */
    @Override // X.InterfaceC1020310cY6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object handle(X.InterfaceC1020340cY9<X.C1020750cYo<com.ss.android.ugc.aweme.feed.model.FeedItemList>, X.C1020630cYc> r34, kotlin.coroutines.Continuation<? super kotlin.Unit> r35) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.FilterAwemeResponseHandler.handle(X.0cY9, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void monitorDeleteDuplicate(List<String> list, String str, String str2) throws JSONException {
        if (!CollectionUtils.isEmpty(list)) {
            EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            eventJsonBuilderNewBuilder.addValuePair("request_id", str);
            eventJsonBuilderNewBuilder.addValuePair("user_id", AccountProxyService.userService().getCurUserId());
            eventJsonBuilderNewBuilder.addValuePair("list_count", Integer.valueOf(list.size()));
            eventJsonBuilderNewBuilder.addValuePair("item_ids_str", join(list, Constants.ACCEPT_TIME_SEPARATOR_SP));
            eventJsonBuilderNewBuilder.addValuePair("page_type", "homepage_hot");
            eventJsonBuilderNewBuilder.addValuePair("action_type", str2);
            C1271630j5S.LJIIJJI(eventJsonBuilderNewBuilder);
        }
    }

    private final void filterDuplicateAwemeByAwemeId(FeedItemList feedItemList, String str, C1020630cYc c1020630cYc) throws JSONException {
        Iterator it = C0G0D.LIZIZ(feedItemList.getItems()).iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (!TextUtils.equals(aweme.getAid(), str)) {
                List<Aweme> items = c1020630cYc.getItems();
                boolean z = false;
                if (items != null && !items.isEmpty()) {
                    FeedItemList data = c1020630cYc.getData();
                    Intrinsics.checkNotNull(data);
                    if (C21629519e6.LJIIL(aweme, data.getItems()) >= 0) {
                        FeedItemList data2 = c1020630cYc.getData();
                        Intrinsics.checkNotNull(data2);
                        List listLIZIZ = C0G0D.LIZIZ(data2.getItems());
                        FeedItemList data3 = c1020630cYc.getData();
                        Intrinsics.checkNotNull(data3);
                        Object obj = listLIZIZ.get(C21629519e6.LJJZ(aweme, data3.getItems()));
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                        Aweme aweme2 = (Aweme) obj;
                        if (TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
                            Intrinsics.checkNotNull(aweme);
                            logFeedFilter(aweme, aweme2.isAd());
                        }
                        if (aweme.isLive() && aweme.isAd() && C172600ef.LIZ) {
                            z = true;
                        }
                        Intrinsics.checkNotNull(aweme);
                        if (enableReceiveFilter(aweme) || z) {
                            it.remove();
                            C930360aD1.LIZ(1, aweme);
                            C920790Zxa.LIZIZ("homepage_hot", 1, 0L, aweme);
                            mobVsShowFailed(aweme, "VS_DUPLICATION");
                            String aid = aweme.getAid();
                            if (aid == null) {
                                aid = "";
                            }
                            arrayList.add(aid);
                        }
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            int i = c1020630cYc.d;
            if (i != 0) {
                if (i == 2) {
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("client_impr_dup");
                    mobClickObtain.setLabelName("homepage_fresh");
                    mobClickObtain.setValue(String.valueOf(arrayList.size()));
                    MobClickHelper.onEvent(mobClickObtain);
                    return;
                }
                return;
            }
            MobClick mobClickObtain2 = MobClick.obtain();
            mobClickObtain2.setEventName("client_impr_dup");
            mobClickObtain2.setLabelName("homepage_hot");
            mobClickObtain2.setValue(String.valueOf(arrayList.size()));
            MobClickHelper.onEvent(mobClickObtain2);
            monitorDeleteDuplicate(arrayList, feedItemList.getRequestId(), "current_list");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x008e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0011 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void filterDuplicateAwemeByAwemeIdV2(com.ss.android.ugc.aweme.feed.model.FeedItemList r11, java.lang.String r12, X.C1020630cYc r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.msghandler.FilterAwemeResponseHandler.filterDuplicateAwemeByAwemeIdV2(com.ss.android.ugc.aweme.feed.model.FeedItemList, java.lang.String, X.0cYc):void");
    }
}

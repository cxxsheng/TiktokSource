package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.AbstractC795450V2e;
import X.C1221160hm3;
import X.C1331610keC;
import X.C14BS;
import X.C1701650uH2;
import X.C19QG;
import X.C792790Uwc;
import X.C795460V2f;
import X.C819040Vxr;
import X.InterfaceC21593319Vw;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.layout.MeasureOnceFrameLayout;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.service.AdFeedBottomBarService;
import com.ss.android.ugc.aweme.commercialize.service.IAdFeedBottomBarService;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.dislike.module.FeedBottomDislikeModule;
import com.ss.android.ugc.aweme.experiment.MediumVideoEnableBottomBarExp;
import com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarModule;
import com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.book.FeedBottomBookEntranceModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.edit.FeedBottomEditAwemeModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomEcoEntranceModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomEnterpriseRecommendModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomEnterpriseRecommendOnceModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomPoiAddModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedBottomPoiCommentModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.productcard.FeedUserChoiceWarnBottomBarModule;
import com.ss.android.ugc.aweme.feed.recommend.uimodule.FeedBottomRelatedVideoModule;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomVideoGroupModule extends FeedEntryModule implements C19QG {
    public final String b;
    public final int c;
    public final C792790Uwc d;
    public final List<QUIModule> e;
    public final Lazy f;
    public final Lazy g;
    public final QAvoidModuleType h;
    public final C795460V2f i;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomVideoGroupModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 0;
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.i;
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.COMBINE_BOTTOM_BAR_AND_ACTION_BUTTON;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return "FeedBottomVideoGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new C1221160hm3(this.e));
        return qGroupPresenter2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.List<com.ss.android.ugc.aweme.kiwi.ui.QUIModule>] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.kiwi.ui.QUIModule> subModules() {
        /*
            r6 = this;
            X.14BS r3 = X.C14BS.LIZIZ
            X.0tPE r1 = r3.LJII()
            int r0 = r6.c
            boolean r0 = r1.LLJLLIL(r0)
            if (r0 == 0) goto L8d
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            X.0tPE r2 = r3.LJII()
            int r1 = r6.c
            boolean r1 = r2.LLJLLIL(r1)
            if (r1 == 0) goto L44
            X.0tPE r2 = r3.LJII()
            int r1 = r6.c
            boolean r1 = r2.LLLIIIIL(r1)
            if (r1 != 0) goto L37
            X.0tPE r2 = r3.LJII()
            int r1 = r6.c
            boolean r1 = r2.LLLFF(r1)
            if (r1 == 0) goto L44
        L37:
            com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomMixModule r3 = new com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomMixModule
            r2 = 2131366552(0x7f0a1298, float:1.8353E38)
            java.lang.String r1 = r6.b
            r3.<init>(r2, r1)
            r0.add(r3)
        L44:
            java.lang.String r3 = "bar"
            com.ss.android.ugc.aweme.kiwi.util.QExecutor r1 = com.ss.android.ugc.aweme.kiwi.util.QExecutor.INSTANCE
            android.os.Handler r2 = r1.LIZIZ()
            X.01eo r1 = new X.01eo
            r1.<init>(r3, r0)
            r2.post(r1)
            X.0hgb r1 = com.ss.android.ugc.aweme.search.abtest.experiment.DetailSearchBarAndBoxFixExp.LIZ
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = r6.getUiManager()
            android.content.Context r1 = r1.getContext()
            com.ss.android.ugc.aweme.search.entrance.detailpage.FeedSearchBarViewVisModel r5 = X.C2019407or.LIZ(r1)
            if (r5 == 0) goto L74
            boolean r1 = r0 instanceof java.util.Collection
            r4 = 0
            if (r1 == 0) goto L75
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L75
        L72:
            r5.b = r4
        L74:
            return r0
        L75:
            java.util.Iterator r3 = r0.iterator()
        L79:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L72
            java.lang.Object r2 = r3.next()
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.feed.quick.uimodule.FeedNormalSearchBarModule
            if (r1 != 0) goto L8b
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.feed.quick.uimodule.FeedCommonPrioritySearchBarModule
            if (r1 == 0) goto L79
        L8b:
            r4 = 1
            goto L72
        L8d:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto La3
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.util.List<com.ss.android.ugc.aweme.kiwi.ui.QUIModule> r0 = r6.e
            r1.value = r0
        La3:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L44
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomVideoGroupModule.subModules():java.util.List");
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return C819040Vxr.LIZIZ;
    }

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
        if ((videoItemParams instanceof VideoItemParams) && videoItemParams != null) {
            videoItemParams.LJLLLLLL(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJ(com.ss.android.ugc.aweme.kiwi.model.QModel r12) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomVideoGroupModule.LJJ(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C14BS.LIZIZ.LJII().LLJLLIL(this.c)) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d07ee, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        MeasureOnceFrameLayout measureOnceFrameLayout = new MeasureOnceFrameLayout(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(measureOnceFrameLayout, layoutParams);
        measureOnceFrameLayout.setId(R.id.elb);
        SceneContextHookUtil.setViewInvokePoint(measureOnceFrameLayout, "com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomVideoGroupModule$Companion.createView()");
        return measureOnceFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FeedBottomVideoGroupModule(String eventType, int i, int i2) {
        FeedCommonBottomBarPresenter feedCommonBottomBarPresenter;
        List list;
        FeedCommonBottomBarPresenter feedCommonBottomBarPresenter2;
        super(i2);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.b = eventType;
        this.c = i;
        this.d = C792790Uwc.a;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new Function0<List<QUIModule>>() { // from class: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomVideoGroupModule$followUnreadForbiddenModules$2
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<QUIModule> invoke() {
                IAdFeedBottomBarService iAdFeedBottomBarServiceLIZJ;
                IAdFeedBottomBarService iAdFeedBottomBarServiceLIZJ2;
                QUIModule[] qUIModuleArr = new QUIModule[9];
                qUIModuleArr[0] = new FeedBottomRelatedVideoModuleForSearch(null);
                qUIModuleArr[1] = NunkiKt.LJ(new FeedBottomVSBarModule(), "FeedBottomVSBarModule");
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdFeedBottomBarService.class, false);
                if (serviceFromMap != null) {
                    iAdFeedBottomBarServiceLIZJ = (IAdFeedBottomBarService) serviceFromMap;
                } else {
                    iAdFeedBottomBarServiceLIZJ = AdFeedBottomBarService.LIZJ();
                }
                qUIModuleArr[2] = iAdFeedBottomBarServiceLIZJ.LIZ();
                Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IAdFeedBottomBarService.class, false);
                if (serviceFromMap2 != null) {
                    iAdFeedBottomBarServiceLIZJ2 = (IAdFeedBottomBarService) serviceFromMap2;
                } else {
                    iAdFeedBottomBarServiceLIZJ2 = AdFeedBottomBarService.LIZJ();
                }
                qUIModuleArr[3] = iAdFeedBottomBarServiceLIZJ2.LIZIZ();
                qUIModuleArr[4] = NunkiKt.LJ(new FeedBottomRelevantLiveModule(), "FeedBottomRelevantLiveModule");
                qUIModuleArr[5] = PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIIZ(false);
                qUIModuleArr[6] = new FeedBottomStarAtlasLiveModule();
                qUIModuleArr[7] = NunkiKt.LJ(new FeedBottomRelatedVideoModule(), "FeedBottomRelatedVideoModule");
                qUIModuleArr[8] = NunkiKt.LJ(new FeedBottomVideoCutSameModule(), "FeedBottomVideoCutSameModule");
                return CollectionsKt__CollectionsKt.mutableListOf(qUIModuleArr);
            }
        });
        this.f = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 346));
        this.g = lazy2;
        if (Intrinsics.areEqual(eventType, "homepage_mediumvideo")) {
            FeedCommonBottomBarModule feedCommonBottomBarModule = new FeedCommonBottomBarModule();
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new FeedBottomMixModule(-1, eventType), PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIIZ(false), feedCommonBottomBarModule);
            list = listMutableListOf;
            if (((Boolean) MediumVideoEnableBottomBarExp.LIZ.getValue()).booleanValue()) {
                listMutableListOf.add(NunkiKt.LJ(new FeedBottomRelatedVideoModule(), "FeedBottomRelatedVideoModule"));
                IHotSpotFeedService.Companion.getClass();
                listMutableListOf.add(C1331610keC.LIZIZ.createHotSpotListQModule(eventType));
                listMutableListOf.add(NunkiKt.LJ(new FeedNormalSearchBarModule(), "FeedNormalSearchBarModule"));
                QUIModule qUIModule = (QUIModule) NunkiKt.LJ(new FeedCommonPrioritySearchBarModule(), "FeedCommonPrioritySearchBarModule");
                if (C1701650uH2.LIZIZ && (feedCommonBottomBarPresenter2 = feedCommonBottomBarModule.b) != null) {
                    feedCommonBottomBarPresenter2.z = qUIModule;
                }
                listMutableListOf.add(qUIModule);
                listMutableListOf.add(NunkiKt.LJ(new FeedBottomShareCompleteModule(), "FeedBottomShareCompleteModule"));
                list = listMutableListOf;
            }
        } else {
            FeedCommonBottomBarModule feedCommonBottomBarModule2 = new FeedCommonBottomBarModule();
            List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(feedCommonBottomBarModule2, new FeedBottomReviewStatusModule(), NunkiKt.LJ(new FeedBottomPoiTradeFoodsRecommendModule(), "FeedBottomPoiTradeFoodsRecommendModule"), ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJJ(), NunkiKt.LJ(new FeedBottomPoiTradeGoodsAnchorReviewModule(), "FeedBottomPoiTradeGoodsAnchorReviewModule"), NunkiKt.LJ(new FeedBottomShareCompleteModule(), "FeedBottomShareCompleteModule"), NunkiKt.LJ(new FeedTeensGuardianModule(), "FeedTeensGuardianModule"), NunkiKt.LJ(new FeedBottomStarAtlasModule(), "FeedBottomStarAtlasModule"), NunkiKt.LJ(new FeedBottomPoiAddModule(), "FeedBottomPoiAddModule"), NunkiKt.LJ(new FeedBottomPoiCommentModule(), "FeedBottomPoiCommentModule"), NunkiKt.LJ(new FeedBottomEnterpriseRecommendModule(), "FeedBottomEnterpriseRecommendModule"), NunkiKt.LJ(new FeedBottomEnterpriseRecommendOnceModule(), "FeedBottomEnterpriseRecommendOnceModule"), new FeedBottomNearbyChannelGuideModule(), NunkiKt.LJ(new FeedBottomNearbyCommonModule(), "FeedBottomNearbyCommonModule"), NunkiKt.LJ(new FeedBottomNearbySubpageModule(), "FeedBottomNearbySubpageModule"), NunkiKt.LJ(new FeedBottomXiguaIncomeModule(), "FeedBottomXiguaIncomeModule"), new FeedBottomFansToolModule(), NunkiKt.LJ(new FeedBottomBoostModule(), "FeedBottomBoostModule"), NunkiKt.LJ(new FeedBottomFollowAdSuccessModule(), "FeedBottomFollowAdSuccessModule"), NunkiKt.LJ(new FeedBottomEcoEntranceModule(), "FeedBottomEcoEntranceModule"), NunkiKt.LJ(new FeedBottomBookEntranceModule(), "FeedBottomBookEntranceModule"), NunkiKt.LJ(new FeedBottomCreatorAcademyModule(), "FeedBottomCreatorAcademyModule"), NunkiKt.LJ(new FeedBottomCreatorCoinModule(), "FeedBottomCreatorCoinModule"), NunkiKt.LJ(new FeedBottomGoodsListModule(), "FeedBottomGoodsListModule"), NunkiKt.LJ(new FeedBottomDislikeModule(), "FeedBottomDislikeModule"), new FeedUserChoiceWarnBottomBarModule(), new FeedBottomRecAssistantBarModule(), new FeedBottomRecFeedbackBarModule(), new FeedBottomPersonalRecBarModule());
            ((List) lazy2.getValue()).add(NunkiKt.LJ(new FeedCommonPrioritySearchBarModule(), "FeedCommonPrioritySearchBarModule"));
            ((List) lazy.getValue()).addAll((List) lazy2.getValue());
            if (C1701650uH2.LIZIZ) {
                for (QUIModule qUIModule2 : (List) lazy.getValue()) {
                    if ((qUIModule2 instanceof FeedCommonPrioritySearchBarModule) && (feedCommonBottomBarPresenter = feedCommonBottomBarModule2.b) != null) {
                        feedCommonBottomBarPresenter.z = qUIModule2;
                    }
                }
            }
            if (!TextUtils.equals(this.b, "following")) {
                listMutableListOf2.addAll((List) this.f.getValue());
            }
            if (ShareProxyService.shareService().allowEditAweme()) {
                listMutableListOf2.add(NunkiKt.LJ(new FeedBottomEditAwemeModule(), "FeedBottomEditAwemeModule"));
            }
            InterfaceC21593319Vw feedPushGuideService = IMProxy.get().getFeedPushGuideService();
            feedPushGuideService.enable();
            feedPushGuideService.LIZLLL();
            listMutableListOf2.add(new FeedBottomPushGuideModule());
            list = listMutableListOf2;
        }
        this.e = list;
        CollectionsKt__MutableCollectionsKt.retainAll(list, (Function1) AFLambdaS377S0000000_19.get$arr$(337));
        CollectionsKt__MutableCollectionsJVMKt.sortWith(list, this.d);
        this.h = QAvoidModuleType.Container;
        this.i = C795460V2f.LIZIZ;
    }
}

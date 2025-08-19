package com.ss.android.ugc.aweme.feed.quick.uimodule.action;

import X.AbstractC795450V2e;
import X.C1020003s3;
import X.C1027220cjF;
import X.C1301950jsM;
import X.C19512111Fk;
import X.C19QG;
import X.C20224513y4;
import X.C2199921Awd;
import X.C2397141Ilx;
import X.C419801dR;
import X.C792780Uwb;
import X.C795520V2l;
import X.C819040Vxr;
import X.RunnableC428301eo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.highperformanceview.layout.MeasureOnceFrameLayout;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.nunki.utils.NunkiKt;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IMusicFeedGlueApi;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.degrade.BizDegradeStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.FeedTemplateButtonExp;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.manager.FeedBottomBtnManagerModule;
import com.ss.android.ugc.aweme.feed.cocreate.FeedAcceptCocreateModule;
import com.ss.android.ugc.aweme.feed.experiments.FeedLiveBottomExtendMigrate;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.module.FeedActivityButtonModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.module.FeedQuickRecordGuideModule;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.reply.FeedVideoReplyQuickRecordGuideModule;
import com.ss.android.ugc.aweme.feed.plato.business.pad.continue_play.ContinuePlayToastModule;
import com.ss.android.ugc.aweme.feed.quick.QAvoidModuleType;
import com.ss.android.ugc.aweme.feed.quick.QEntry;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomRewardModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomWatchLaterBtnModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLiveReserveNoTimeModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLiveReserveTimeModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedVideoAbstractModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedPoiBottomModule;
import com.ss.android.ugc.aweme.feed.quick.uimodule.poi.FeedPoiCollectActionModule;
import com.ss.android.ugc.aweme.flux.exp.FluxExp;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.extend.FeedLiveBottomExtendModule;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPlacerRevisitVideoExp;
import com.ss.android.ugc.aweme.nunki.NunkiOptAB;
import com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoAbstractNewSyleExperiment;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes40.dex */
public final class FeedBottomActionGroupModule extends FeedEntryModule implements C19QG {
    public final FeedParam b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final Set<IExtendBottomActionUIModuleExtension> g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final C792780Uwb k;
    public final QAvoidModuleType l;

    /* renamed from: m, reason: collision with root package name */
    public final C795520V2l f10060m;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomActionGroupModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return 0;
    }

    @Override // X.C19QG
    public final AbstractC795450V2e LIZJ() {
        return this.f10060m;
    }

    @Override // X.InterfaceC1666740tMj
    public final QEntry LJ() {
        return QEntry.COMBINE_BOTTOM_BAR_AND_ACTION_BUTTON;
    }

    @Override // X.C19QG
    public final QAvoidModuleType LJI() {
        return this.l;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return "FeedBottomActionGroupModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        QPresenter qPresenter = new QPresenter() { // from class: X.0VuE
            public VideoItemParams a;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                ConcurrentHashMap<String, Boolean> concurrentHashMap;
                super.onUnBind();
                VideoItemParams videoItemParams = this.a;
                if (videoItemParams != null) {
                    videoItemParams.LJZ(null);
                }
                VideoItemParams videoItemParams2 = this.a;
                if (videoItemParams2 != null && (concurrentHashMap = videoItemParams2.bottomButtonVisibility) != null) {
                    C816800VuF.LIZ("button", concurrentHashMap);
                    concurrentHashMap.clear();
                }
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                if (qModel != null && (qModel instanceof VideoItemParams)) {
                    VideoItemParams videoItemParams = (VideoItemParams) qModel;
                    if (videoItemParams.feedItemFragment.getActivity() != null) {
                        this.a = videoItemParams;
                    }
                }
            }
        };
        Intrinsics.checkNotNull(qPresenter);
        qGroupPresenter2.add(qPresenter);
        return qGroupPresenter2;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        QUIModule qUIModuleLJJ;
        ArrayList arrayList;
        QUIModule qUIModuleLIZ;
        if (Intrinsics.areEqual("fans_like", this.d) && (Intrinsics.areEqual("fanstong_homepage", this.c) || Intrinsics.areEqual("fanstong_homepage_favourite", this.c))) {
            return C1301950jsM.LIZ.LJIIIIZZ(this.c);
        }
        ArrayList arrayList2 = new ArrayList();
        if (!FluxExp.LIZLLL()) {
            if (!VideoAbstractNewSyleExperiment.LIZ()) {
                arrayList2.add(new FeedVideoAbstractModule());
            }
            List<Integer> list = C419801dR.LIZ;
            if (!C419801dR.LIZ(4, this.c)) {
                arrayList2.add(new FeedActivityButtonModule());
            }
            if (!ABManager.getInstance().getBooleanValue(true, "live_appointment_guide_migrate", 31744, false)) {
                arrayList2.add(new FeedLiveReserveTimeModule());
                arrayList2.add(new FeedLiveReserveNoTimeModule());
            }
            if (!FeedLiveBottomExtendMigrate.LIZ()) {
                FeedLiveBottomExtendModule feedLiveBottomExtendModuleLJLL = LiveOuterService.LLLLLLIL().LJLL();
                Intrinsics.checkNotNullExpressionValue(feedLiveBottomExtendModuleLJLL, "getFeedLiveExtendModlule(...)");
                arrayList2.add(feedLiveBottomExtendModuleLJLL);
            }
            if (!IMProxy.get().getFeedService().LIZIZ() && IMProxy.get().getExperimentService().LJLIIIL(this.c, false, true)) {
                C20224513y4.LIZIZ(arrayList2, IMProxy.get().getFeedService().LJIILJJIL());
            }
            if (C1020003s3.LIZ(this.c, "homepage_follow")) {
                CommentService.LIZ.getClass();
                QUIModule qUIModuleLLLJIL = CommentServiceImpl.LLLL().LLLJIL();
                if (qUIModuleLLLJIL != null) {
                    arrayList2.add(qUIModuleLLLJIL);
                }
            }
        }
        if (C1020003s3.LIZ(this.c, "personal_homepage")) {
            arrayList2.add(C19512111Fk.LIZIZ.getFeedBottomCollectModule());
        }
        if (Intrinsics.areEqual(this.c, "homepage_hot") || Intrinsics.areEqual(this.c, "homepage_follow") || Intrinsics.areEqual(this.c, "follow_recent_update")) {
            List<Integer> list2 = C419801dR.LIZ;
            if (!C419801dR.LIZ(45, this.c) && !C419801dR.LIZ(10, this.c) && (qUIModuleLJJ = C2397141Ilx.LIZIZ.LJJ()) != null) {
                arrayList2.add(qUIModuleLJJ);
            }
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (C1020003s3.LIZ(this.c, "others_homepage")) {
            arrayList2.add(new FeedBottomRewardModule());
        }
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
        arrayList2.add(NunkiKt.LJ(new FeedQuickRecordGuideModule(), "FeedQuickRecordGuideModule"));
        arrayList2.add(NunkiKt.LJ(new FeedVideoReplyQuickRecordGuideModule(), "FeedVideoReplyQuickRecordGuideModule"));
        IMusicFeedGlueApi iMusicFeedGlueApi = (IMusicFeedGlueApi) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IMusicFeedGlueApi.class));
        if (iMusicFeedGlueApi != null && (qUIModuleLIZ = iMusicFeedGlueApi.LIZ()) != null) {
            arrayList2.add(qUIModuleLIZ);
        }
        if (!FluxExp.LIZJ()) {
            arrayList2.add(new FeedPoiCollectActionModule());
        }
        arrayList2.add(new FeedPoiBottomModule());
        arrayList2.add(NunkiKt.LJ(new FeedAcceptCocreateModule(this.c), "FeedAcceptCocreateModule"));
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("homepage_hot");
        if (((Boolean) MLChannelPlacerRevisitVideoExp.LIZLLL.getValue()).booleanValue()) {
            listMutableListOf.add("homepage_mediumvideo");
        }
        if (C2199921Awd.LIZIZ.enable() && CollectionsKt___CollectionsKt.contains(listMutableListOf, this.c)) {
            List<Integer> list3 = C419801dR.LIZ;
            if (!C419801dR.LIZ(32, this.c)) {
                arrayList2.add(new FeedBottomWatchLaterBtnModule(this.c));
            }
        }
        if (ContinuedBroadcastGuideExperiment.LIZJ()) {
            arrayList2.add(new ContinuePlayToastModule());
        }
        QUIModule productImageButtonModule = C1027220cjF.LIZIZ().getProductImageButtonModule();
        if (productImageButtonModule != null) {
            arrayList2.add(productImageButtonModule);
        }
        if (!NunkiOptAB.LIZ() && BizDegradeStrategy.LIZ("enable_bottom_action_degrade")) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (!((Set) this.h.getValue()).contains(it.next().getClass().getSimpleName())) {
                    it.remove();
                }
            }
        }
        if (this.e) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                if (!((Set) this.i.getValue()).contains(it2.next().getClass().getSimpleName())) {
                    it2.remove();
                }
            }
        }
        if (this.f) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                if (!((Set) this.j.getValue()).contains(it3.next().getClass().getSimpleName())) {
                    it3.remove();
                }
            }
        }
        if (this.e) {
            Set<IExtendBottomActionUIModuleExtension> extensions = this.g;
            Intrinsics.checkNotNullExpressionValue(extensions, "extensions");
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(extensions, 10));
            Iterator<T> it4 = extensions.iterator();
            while (it4.hasNext()) {
                arrayList.add(((IExtendBottomActionUIModuleExtension) it4.next()).LIZIZ(this.c));
            }
        } else if (!NunkiOptAB.LIZ() && BizDegradeStrategy.LIZ("enable_bottom_action_degrade")) {
            Set<IExtendBottomActionUIModuleExtension> extensions2 = this.g;
            Intrinsics.checkNotNullExpressionValue(extensions2, "extensions");
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(extensions2, 10));
            Iterator<T> it5 = extensions2.iterator();
            while (it5.hasNext()) {
                arrayList.add(((IExtendBottomActionUIModuleExtension) it5.next()).LIZ(this.c));
            }
        } else {
            Set<IExtendBottomActionUIModuleExtension> extensions3 = this.g;
            Intrinsics.checkNotNullExpressionValue(extensions3, "extensions");
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(extensions3, 10));
            Iterator<T> it6 = extensions3.iterator();
            while (it6.hasNext()) {
                arrayList.add(((IExtendBottomActionUIModuleExtension) it6.next()).LIZJ(this.c));
            }
        }
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            List list4 = (List) it7.next();
            if (!list4.isEmpty()) {
                arrayList2.addAll(list4);
            }
        }
        if (((Boolean) FeedTemplateButtonExp.LIZ.getValue()).booleanValue()) {
            arrayList2.add(new FeedBottomBtnManagerModule(-1, this.b));
        }
        List<QUIModule> list5 = CollectionsKt___CollectionsKt.sortedWith(arrayList2, this.k);
        Intrinsics.checkNotNullParameter(list5, "list");
        QExecutor.INSTANCE.LIZIZ().post(new RunnableC428301eo("button", list5));
        return list5;
    }

    @Override // X.InterfaceC1666740tMj
    public final C819040Vxr LIZ(QModel qModel) {
        return C819040Vxr.LIZIZ;
    }

    @Override // X.C19QG
    public final void LJIILJJIL(VideoItemParams videoItemParams) {
        if ((videoItemParams instanceof VideoItemParams) && videoItemParams != null) {
            videoItemParams.LJZ(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJ(com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            r6 = this;
            boolean r3 = r7 instanceof com.ss.android.ugc.aweme.feed.model.VideoItemParams
            r4 = 0
            if (r3 == 0) goto L6a
            r5 = r7
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r5 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r5
        L8:
            boolean r0 = X.C21621719cq.LJIJ(r7)
            r2 = 0
            if (r0 != 0) goto L67
            if (r5 == 0) goto L65
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
        L15:
            boolean r0 = X.C21629519e6.LJJIJL(r0)
            if (r0 != 0) goto L67
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            boolean r0 = r0.isLegou()
            if (r0 == 0) goto L3e
            if (r5 == 0) goto L63
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getAweme()
            if (r0 == 0) goto L63
            com.ss.ugc.aweme.EcomNonCartComponentStruct r0 = r0.ecomNonCartComponentStruct
            if (r0 == 0) goto L63
            java.lang.String r0 = r0.rawData
        L31:
            boolean r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LJIIZILJ(r0)
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService r0 = com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault.LJJIJLIJ()
            r0.LJJIIZ()
        L3e:
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.1D8t r1 = r0.rpService()
            if (r5 == 0) goto L61
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r5.getAweme()
            java.lang.String r0 = r5.getEventType()
        L4e:
            boolean r0 = r1.LJIIJJI(r4, r0)
            if (r0 != 0) goto L67
            r0 = 0
        L55:
            if (r3 == 0) goto L60
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r7 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r7
            if (r7 == 0) goto L60
            if (r0 != 0) goto L5e
            r2 = 1
        L5e:
            r7.isButtonRootVisible = r2
        L60:
            return r0
        L61:
            r0 = r4
            goto L4e
        L63:
            r0 = r4
            goto L31
        L65:
            r0 = r4
            goto L15
        L67:
            r0 = 8
            goto L55
        L6a:
            r5 = r4
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionGroupModule.LJJ(com.ss.android.ugc.aweme.kiwi.model.QModel):int");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        MeasureOnceFrameLayout measureOnceFrameLayout = new MeasureOnceFrameLayout(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(measureOnceFrameLayout, layoutParams);
        return measureOnceFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBottomActionGroupModule(FeedParam feedParam, int i, String str, String str2, boolean z, int i2, boolean z2) {
        super(i2);
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        this.b = feedParam;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = z2;
        ServiceManager.get();
        this.g = MonsterSingleTon.com_ss_android_ugc_aweme_feed_quick_uimodule_extend_IExtendBottomActionUIModuleExtension(true);
        this.h = LazyKt__LazyJVMKt.lazy((FeedBottomActionGroupModule$defaultBizDegradeWhiteList$2) new Function0<Set<String>>() { // from class: com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionGroupModule$defaultBizDegradeWhiteList$2
            /* JADX WARN: Type inference failed for: r0v14, types: [T, kotlin.Unit] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Set<String> invoke() {
                RelationService relationService = RelationService.INSTANCE;
                Set<String> setMutableSetOf = SetsKt__SetsKt.mutableSetOf(relationService.feedService().LJIIJJI().getClass().getSimpleName(), relationService.feedService().LJIIIZ().getClass().getSimpleName());
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                setMutableSetOf.add("FeedActivityButtonModule");
                setMutableSetOf.add("FeedAcceptCocreateModule");
                if (!VideoAbstractNewSyleExperiment.LIZ()) {
                    setMutableSetOf.add("FeedVideoAbstractModule");
                }
                return setMutableSetOf;
            }
        });
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(494));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(495));
        this.k = C792780Uwb.a;
        this.l = QAvoidModuleType.Container;
        this.f10060m = C795520V2l.LIZIZ;
    }
}

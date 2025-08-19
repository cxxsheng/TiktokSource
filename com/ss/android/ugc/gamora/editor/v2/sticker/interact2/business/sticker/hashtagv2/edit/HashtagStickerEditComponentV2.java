package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.edit;

import X.AbstractC2274651Dts;
import X.C0LSE;
import X.C0TRM;
import X.C0U4F;
import X.C0U8H;
import X.C1748690vUu;
import X.C2274291DtI;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C738400Sr5;
import X.C739440Ssl;
import X.C739450Ssm;
import X.C739520Sst;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC737840SqB;
import X.InterfaceC739120SsF;
import Y.AConsumerS104S0100000_17;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.HashtagStickerMobUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.ChallengeRecommendApiRx;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.ChallengeRequestUtils;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtagv2.network.HashtagNetworkState;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS121S0101000_17;
import kotlin.jvm.internal.ALambdaS16S1100100_17;
import kotlin.jvm.internal.ALambdaS31S0200100_17;
import kotlin.jvm.internal.ALambdaS45S0100100_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class HashtagStickerEditComponentV2 extends UISlotComponent<InterfaceC739120SsF, HashtagStickerEditSceneV2, C739450Ssm, C0LSE> implements InterfaceC739120SsF, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] u;
    public static final String v;
    public final ObjectContainer a;
    public final Lazy b;
    public final Function0<HashtagStickerEditSceneV2> c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public Function0<? extends C738400Sr5> g;
    public final C680160QfL h;
    public final C680150QfK i;
    public final List<C0U4F> j;
    public boolean k;
    public List<C0U4F> l;

    /* renamed from: m, reason: collision with root package name */
    public final C739440Ssl f13934m;
    public C739520Sst n;
    public boolean o;
    public Integer p;
    public String q;
    public final String r;
    public final Function0<C739450Ssm> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<C0LSE> f13935t;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C739450Ssm> getDefaultStates() {
        return this.s;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.r;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0LSE> getSceneActions() {
        return this.f13935t;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<HashtagStickerEditSceneV2> getSceneInstance() {
        return this.c;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        setState(AFLambdaS373S0000000_17.get$arr$(334));
        super.hide();
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.d.getValue(this, u[0]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        IEditDataDelegate iEditDataDelegateLIZLLL;
        super.onCreate();
        IEditPageEventsDelegate iEditPageEventsDelegateJy = jy();
        if (iEditPageEventsDelegateJy != null && (iEditDataDelegateLIZLLL = iEditPageEventsDelegateJy.LIZLLL()) != null) {
            this.g = new ALambdaS848S0100000_17(iEditDataDelegateLIZLLL, 1212);
        }
        setState(new ALambdaS901S0100000_17(this, 922));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HashtagStickerEditComponentV2.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HashtagStickerEditComponentV2.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(HashtagStickerEditComponentV2.class, "hashtagStickerApi", "getHashtagStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/business/sticker/hashtagv2/HashtagStickerV2Api;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(HashtagStickerEditComponentV2.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(HashtagStickerEditComponentV2.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(HashtagStickerEditComponentV2.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(HashtagStickerEditComponentV2.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
        v = "challenge_create";
    }

    public final void t0() {
        Function0<? extends C738400Sr5> function0;
        C738400Sr5 c738400Sr5Invoke;
        C738400Sr5 c738400Sr5Invoke2;
        Observable<AVRecommendHashTagResponse> recommendHashtag;
        Observable<AVRecommendHashTagResponse> observableSubscribeOn;
        Observable<AVRecommendHashTagResponse> observableObserveOn;
        if (!NetworkUtils.isNetworkAvailable(C2274291DtI.LJFF(this))) {
            x0(HashtagNetworkState.Error);
            return;
        }
        if (C0TRM.LJI() && C0TRM.LJIJI() && (function0 = this.g) != null && (c738400Sr5Invoke = function0.invoke()) != null) {
            c738400Sr5Invoke.LJFF = 2;
            String str = c738400Sr5Invoke.LIZLLL;
            if (str != null && str.length() != 0) {
                if (this.k) {
                    z0(this.l, HashtagNetworkState.NoMore, 0);
                    return;
                }
                x0(HashtagNetworkState.Loading);
                long jCurrentTimeMillis = System.currentTimeMillis();
                Function0<? extends C738400Sr5> function02 = this.g;
                if (function02 != null && (c738400Sr5Invoke2 = function02.invoke()) != null) {
                    c738400Sr5Invoke2.LJFF = 2;
                    Lazy lazy = ChallengeRequestUtils.LIZ;
                    ChallengeRecommendApiRx challengeRecommendApiRx = (ChallengeRecommendApiRx) ChallengeRequestUtils.LIZ.getValue();
                    if (challengeRecommendApiRx != null && (recommendHashtag = challengeRecommendApiRx.getRecommendHashtag(c738400Sr5Invoke2.LIZLLL, c738400Sr5Invoke2.LIZIZ, c738400Sr5Invoke2.LIZ, c738400Sr5Invoke2.LIZJ, c738400Sr5Invoke2.LJI, c738400Sr5Invoke2.LJ, Integer.valueOf(c738400Sr5Invoke2.LJFF), null, c738400Sr5Invoke2.LJII)) != null && (observableSubscribeOn = recommendHashtag.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                        observableObserveOn.subscribe(new AConsumerS104S0100000_17(new ALambdaS31S0200100_17(this, jCurrentTimeMillis, c738400Sr5Invoke2, 8), 41), new AConsumerS104S0100000_17(new ALambdaS45S0100100_17(this, jCurrentTimeMillis, 9), 41));
                        return;
                    }
                    return;
                }
                return;
            }
        }
        z0(new ArrayList(), HashtagNetworkState.InitEmpty, 0);
    }

    public final void x0(HashtagNetworkState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        setState(new ALambdaS901S0100000_17(state, 924));
    }

    public final void u0(String str) {
        Observable<SearchSugChallengeList> observableSearchHashtag;
        Observable<SearchSugChallengeList> observableSubscribeOn;
        Observable<SearchSugChallengeList> observableObserveOn;
        if (!NetworkUtils.isNetworkAvailable(C2274291DtI.LJFF(this))) {
            x0(HashtagNetworkState.Error);
            return;
        }
        x0(HashtagNetworkState.Loading);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = ChallengeRequestUtils.LIZ;
        String str2 = v;
        ChallengeRecommendApiRx challengeRecommendApiRx = (ChallengeRecommendApiRx) ChallengeRequestUtils.LIZ.getValue();
        if (challengeRecommendApiRx != null && (observableSearchHashtag = challengeRecommendApiRx.searchHashtag(str, str2)) != null && (observableSubscribeOn = observableSearchHashtag.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS104S0100000_17(new ALambdaS16S1100100_17(this, str, jCurrentTimeMillis, 3), 41), new AConsumerS104S0100000_17(new ALambdaS16S1100100_17(this, str, jCurrentTimeMillis, 4), 41));
        }
    }

    public final void s0(HashTagSticker hashTagSticker, int i) {
        IPreviewApiDelegate iPreviewApiDelegateLJIIJJI;
        setState(new ALambdaS121S0101000_17(hashTagSticker, i, 28));
        IEditPageEventsDelegate iEditPageEventsDelegateJy = jy();
        if (iEditPageEventsDelegateJy != null && (iPreviewApiDelegateLJIIJJI = iEditPageEventsDelegateJy.LJIIJJI()) != null) {
            iPreviewApiDelegateLJIIJJI.tc(true, true, true);
        }
        C0U8H c0u8h = (C0U8H) this.f13934m.getValue(this, u[6]);
        if (c0u8h != null) {
            c0u8h.LLJJ(this.o);
        }
    }

    @Override // X.InterfaceC739120SsF
    public final void CL0(HashTagSticker hashTagSticker, String str) {
        boolean zS8;
        IPreviewApiDelegate iPreviewApiDelegateLJIIJJI;
        show();
        setState(new ALambdaS901S0100000_17(hashTagSticker, 921));
        this.q = str;
        C739440Ssl c739440Ssl = this.f13934m;
        KProperty<Object>[] kPropertyArr = u;
        C0U8H c0u8h = (C0U8H) c739440Ssl.getValue(this, kPropertyArr[6]);
        if (c0u8h != null) {
            zS8 = c0u8h.s8();
        } else {
            zS8 = true;
        }
        this.o = zS8;
        C0U8H c0u8h2 = (C0U8H) this.f13934m.getValue(this, kPropertyArr[6]);
        if (c0u8h2 != null) {
            c0u8h2.LLJJ(false);
        }
        IEditPageEventsDelegate iEditPageEventsDelegateJy = jy();
        if (iEditPageEventsDelegateJy != null && (iPreviewApiDelegateLJIIJJI = iEditPageEventsDelegateJy.LJIIJJI()) != null) {
            iPreviewApiDelegateLJIIJJI.tc(false, true, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashtagStickerEditComponentV2(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1213));
        this.c = new ALambdaS848S0100000_17(this, 1214);
        this.d = C680170QfM.LIZIZ(diContainer, IEditPageEventsDelegate.class);
        this.e = C680170QfM.LIZIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC737840SqB.class);
        C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.h = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.i = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.j = new ArrayList();
        this.l = new ArrayList();
        this.f13934m = new C739440Ssl(diContainer);
        this.n = new C739520Sst(0.0f, 0.35f, 0.0f, 0.0f, 29);
        this.o = true;
        this.r = "HashtagStickerEditComponentV2";
        this.s = AFLambdaS315S0000000_17.get$arr$(400);
        this.f13935t = new ALambdaS844S0100000_13(this, 752);
    }

    public final void z0(List<C0U4F> list, HashtagNetworkState hashtagNetworkState, Integer num) {
        String str;
        String contentSource;
        String shootWay;
        String contentType;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        setState(new ALambdaS490S0200000_17((List) list, (List<C0U4F>) hashtagNetworkState, (HashtagNetworkState) 461));
        if (C1748690vUu.LIZIZ(list)) {
            for (C0U4F hashtagItem : list) {
                Lazy lazy = HashtagStickerMobUtils.LIZ;
                BaseShortVideoContext baseShortVideoContext = (BaseShortVideoContext) this.e.getValue(this, u[1]);
                String str2 = this.q;
                Intrinsics.checkNotNullParameter(hashtagItem, "hashtagItem");
                IAVMobService iAVMobServiceLIZ = HashtagStickerMobUtils.LIZ();
                if (iAVMobServiceLIZ != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("challenge_id", hashtagItem.LIZ.cid);
                    eventMapBuilderNewBuilder.appendParam("challenge_name", hashtagItem.LIZ.challengeName);
                    if (num != null && num.intValue() == 0) {
                        str = "recommend";
                    } else {
                        str = "search";
                    }
                    eventMapBuilderNewBuilder.appendParam("hashtag_from", str);
                    eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
                    eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                    String creationId = null;
                    if (baseShortVideoContext != null && (editReportModel3 = baseShortVideoContext.getEditReportModel()) != null) {
                        contentSource = editReportModel3.getContentSource();
                    } else {
                        contentSource = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("content_source", contentSource);
                    if (baseShortVideoContext != null && (editReportModel2 = baseShortVideoContext.getEditReportModel()) != null) {
                        shootWay = editReportModel2.getShootWay();
                    } else {
                        shootWay = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("shoot_way", shootWay);
                    if (baseShortVideoContext != null && (editReportModel = baseShortVideoContext.getEditReportModel()) != null) {
                        contentType = editReportModel.getContentType();
                    } else {
                        contentType = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("content_type", contentType);
                    if (baseShortVideoContext != null && (creationId = baseShortVideoContext.getEditContextModel().getCreationId()) == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    eventMapBuilderNewBuilder.appendParam("creation_id", creationId);
                    iAVMobServiceLIZ.onEventV3("show_recom_hashtag_title", eventMapBuilderNewBuilder.builder());
                }
            }
        }
        this.p = num;
    }
}

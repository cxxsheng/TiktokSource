package com.ss.android.ugc.aweme.commercialize.feed.loki;

import X.AbstractC1673700tXx;
import X.AnonymousClass1918;
import X.C1036240cxn;
import X.C13HO;
import X.C1406205Vp;
import X.C146D;
import X.C1565700qjl;
import X.C1573050qvc;
import X.C1573440qwF;
import X.C1672950tWk;
import X.C1673220tXB;
import X.C1673260tXF;
import X.C1673530tXg;
import X.C1673720tXz;
import X.C1673740tY1;
import X.C1673790tY6;
import X.C1673830tYA;
import X.C1675180taL;
import X.C191T;
import X.C191W;
import X.C191Z;
import X.C192F;
import X.C192H;
import X.C195J;
import X.C19818112Zc;
import X.C20022013Fn;
import X.C20288214Jx;
import X.C2038307ru;
import X.C21401518iQ;
import X.C21404318is;
import X.C215126190v;
import X.C215155191y;
import X.C556160Lkp;
import X.C787810Uoa;
import X.C951810alc;
import X.InterfaceC1673490tXc;
import X.InterfaceC21422818lr;
import X.InterfaceC21510018zv;
import X.InterfaceC215144191n;
import X.InterfaceC21538919Ay;
import X.InterfaceC787820Uob;
import X.InterfaceC944310aZW;
import X.InterfaceC951730alU;
import X.ViewOnLayoutChangeListenerC1406605Vt;
import X.ViewOnLayoutChangeListenerC929370aBQ;
import X.ViewOnLayoutChangeListenerC929380aBR;
import Y.AObjectS168S0100000_31;
import Y.AObjectS170S0100000_33;
import Y.AObjectS181S0100000_44;
import Y.AObjectS87S0200000_33;
import Y.AObjectS95S0200000_44;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.exp.AdComponentViewLeakFixV1;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.feed.setting.WeakStyleComponentShowPositionExp;
import com.ss.android.ugc.aweme.commercialize.feed.CommonFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.feed.exp.LokiRenderClickAreaExperiment;
import com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.rank.SimilarAdQueryInfoSetting;
import com.ss.android.ugc.aweme.feed.experiment.FeedLokiUnSelectOptReleaseAB;
import com.ss.android.ugc.aweme.feed.experiment.LokiComponentObserverOpt;
import com.ss.android.ugc.aweme.feed.experiment.LokiComponentsEnterClearHandleAB;
import com.ss.android.ugc.aweme.feed.experiment.LokiUnSelectReleaseViewAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SimilarAdGapType;
import com.ss.android.ugc.aweme.feed.model.SimilarAdInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS569S0200000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LokiComponent extends BaseAdFeedComponent implements InterfaceC787820Uob {
    public static final /* synthetic */ int L1 = 0;
    public InterfaceC215144191n A;
    public C191Z B;
    public final Lazy C;
    public final C191W C1;
    public final Lazy D;
    public final Lazy E;
    public final List<AbstractC1673700tXx> F;
    public final Map<String, View> G;
    public int H;
    public final AObjectS87S0200000_33 H0;
    public final C1036240cxn H1;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final ViewOnLayoutChangeListenerC929370aBQ f9153J;
    public final ViewOnLayoutChangeListenerC929380aBR K;
    public int L;
    public final AObjectS170S0100000_33 L0;
    public int M;
    public C195J N;

    /* renamed from: O, reason: collision with root package name */
    public C1673220tXB f9154O;
    public C1673720tXz P;
    public final AObjectS95S0200000_44 P0;
    public C2038307ru Q;
    public C13HO R;
    public C1573050qvc S;
    public AnonymousClass1918 T;
    public final AObjectS181S0100000_44 U;
    public final AObjectS170S0100000_33 V;
    public final Lazy V0;
    public final AObjectS95S0200000_44 W;

    /* renamed from: X, reason: collision with root package name */
    public final AObjectS181S0100000_44 f9155X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS168S0100000_31 f9156Y;
    public final AObjectS87S0200000_33 Z;
    public final LokiComponent$feedComponentLifecycle$1 b1;
    public final C1565700qjl g1;
    public final C1673530tXg p1;
    public final C1673260tXF u1;
    public final C1673260tXF v1;
    public final C1673260tXF x1;
    public final C191T y1;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return CommonFeedComponentEnum.LokiComponent;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final Set<InterfaceC21422818lr> LJJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new C21404318is());
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final List<View> LJJLI() {
        return CollectionsKt___CollectionsKt.toList(((LinkedHashMap) this.G).values());
    }

    public final ViewGroup LJJLIIIJL() {
        return (ViewGroup) this.E.getValue();
    }

    public final ViewGroup LJJLIIIJLJLI() {
        return (ViewGroup) this.D.getValue();
    }

    public final void LJJLIIIJLLLLLLLZ() {
        C13HO c13ho;
        QArchLiveData<Boolean> qArchLiveData;
        SimilarAdGapType similarAdGapType;
        ILokiBus iLokiBusLIZ;
        SimilarAdInfo similarAdInfo;
        ILokiBus iLokiBusLIZ2;
        if (((Boolean) LokiUnSelectReleaseViewAB.LIZ.getValue()).booleanValue()) {
            C191Z c191z = this.B;
            if (c191z != null && (iLokiBusLIZ2 = c191z.LIZ()) != null) {
                iLokiBusLIZ2.LJ("viewDisappeared", null);
                return;
            }
            return;
        }
        if (!((C20022013Fn) SimilarAdQueryInfoSetting.LIZIZ.getValue()).LIZIZ() && (c13ho = this.R) != null && (qArchLiveData = c13ho.d) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.a.getAweme());
            if (awemeRawAdLIZIZ != null && (similarAdInfo = awemeRawAdLIZIZ.getSimilarAdInfo()) != null) {
                similarAdGapType = similarAdInfo.getSimilarAdGapType();
            } else {
                similarAdGapType = null;
            }
            if (similarAdGapType == SimilarAdGapType.GAP_N) {
                C191Z c191z2 = this.B;
                if (c191z2 == null || (iLokiBusLIZ = c191z2.LIZ()) == null) {
                    return;
                }
                iLokiBusLIZ.LJ("viewDisappeared", null);
                return;
            }
        }
        C191Z c191z3 = this.B;
        if (c191z3 == null) {
            return;
        }
        c191z3.LJI();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        ILokiBus iLokiBusLIZ;
        QLiveData<String> qLiveData;
        C1673830tYA<C1672950tWk> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<C951810alc> c1673830tYA3;
        C1673830tYA<String> c1673830tYA4;
        C1673830tYA<String> c1673830tYA5;
        C191Z c191z;
        super.LJJJJJL();
        this.C1.LIZ(this.B);
        this.y1.LIZ(this.B);
        if (LJFF() && (c191z = this.B) != null) {
            c191z.render();
        }
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            if (!LokiComponentObserverOpt.LIZ()) {
                AdFeedPlayerVM adFeedPlayerVM = this.d;
                if (adFeedPlayerVM != null && (c1673830tYA5 = adFeedPlayerVM.e) != null) {
                    c1673830tYA5.observe(fragment, this.u1, false);
                }
                AdFeedPlayerVM adFeedPlayerVM2 = this.d;
                if (adFeedPlayerVM2 != null && (c1673830tYA4 = adFeedPlayerVM2.g) != null) {
                    c1673830tYA4.observe(fragment, this.v1, false);
                }
                AdFeedPlayerVM adFeedPlayerVM3 = this.d;
                if (adFeedPlayerVM3 != null && (c1673830tYA3 = adFeedPlayerVM3.i) != null) {
                    c1673830tYA3.observe(fragment, this.x1, false);
                }
            }
            AdFeedUIControlVM adFeedUIControlVM = this.c;
            if (adFeedUIControlVM != null && (c1673830tYA2 = adFeedUIControlVM.l) != null) {
                c1673830tYA2.observe(fragment, this.L0, false);
            }
            AdFeedUIControlVM adFeedUIControlVM2 = this.c;
            if (adFeedUIControlVM2 != null && (c1673830tYA = adFeedUIControlVM2.g) != null) {
                c1673830tYA.observe(fragment, this.Z, false);
            }
            C2038307ru c2038307ru = this.Q;
            if (c2038307ru != null && (qLiveData = c2038307ru.b) != null) {
                qLiveData.observe(fragment, this.H0);
            }
        }
        C787810Uoa.LJFF(this, CollectionsKt__CollectionsKt.listOf((Object[]) new ConvertPageType[]{ConvertPageType.LIVE_PAGE, ConvertPageType.AD_PROFILE_PAGE, ConvertPageType.PERSONAL_PAGE, ConvertPageType.LANDING_PAGE, ConvertPageType.GOODS_DETAIL_PAGE, ConvertPageType.POI_PAGE, ConvertPageType.SKU_PAGE}));
        C191Z c191z2 = this.B;
        if (c191z2 != null && (iLokiBusLIZ = c191z2.LIZ()) != null) {
            iLokiBusLIZ.LJ("viewAppeared", null);
        }
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.a.getAweme(), CommonFeedComponentEnum.LokiComponent, 101, new LokiComponent$onSelect$2(this));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        MutableLiveData<C215155191y> mutableLiveData;
        QArchLiveData<Pair<String, JSONObject>> qArchLiveData;
        C1673830tYA<C192F> c1673830tYA;
        C1673830tYA<Boolean> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        super.LJJJJL();
        this.y1.LIZIZ = -1;
        ViewGroup.LayoutParams layoutParams = null;
        if (AdComponentViewLeakFixV1.LIZ()) {
            InterfaceC215144191n interfaceC215144191n = this.A;
            if (interfaceC215144191n != null) {
                interfaceC215144191n.release();
            }
            this.A = null;
        }
        C191Z c191z = this.B;
        if (c191z != null) {
            c191z.release();
        }
        this.B = null;
        C1673720tXz c1673720tXz = this.P;
        if (c1673720tXz != null && (c1673830tYA4 = c1673720tXz.a) != null) {
            c1673830tYA4.setValue(Boolean.FALSE);
        }
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.p) != null) {
            c1673830tYA3.removeObserver(this.U);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.q) != null) {
            c1673830tYA2.removeObserver(this.V);
        }
        C195J c195j = this.N;
        if (c195j != null && (c1673830tYA = c195j.a) != null) {
            c1673830tYA.removeObserver(this.f9155X);
        }
        C1673720tXz c1673720tXz2 = this.P;
        if (c1673720tXz2 != null && (qArchLiveData = c1673720tXz2.c) != null) {
            qArchLiveData.removeObserver(this.W);
        }
        AnonymousClass1918 anonymousClass1918 = this.T;
        if (anonymousClass1918 != null && (mutableLiveData = anonymousClass1918.a) != null) {
            mutableLiveData.removeObserver(this.P0);
        }
        this.N = null;
        this.R = null;
        this.T = null;
        ViewGroup viewGroupLJJLIIIJL = LJJLIIIJL();
        if (viewGroupLJJLIIIJL != null) {
            viewGroupLJJLIIIJL.removeOnLayoutChangeListener(this.K);
        }
        ViewGroup viewGroupLJJLIIIJLJLI = LJJLIIIJLJLI();
        if (viewGroupLJJLIIIJLJLI != null) {
            viewGroupLJJLIIIJLJLI.removeOnLayoutChangeListener(this.f9153J);
        }
        this.H = 0;
        this.I = 0;
        ViewGroup viewGroupLJJLIIIJLJLI2 = LJJLIIIJLJLI();
        if (viewGroupLJJLIIIJLJLI2 != null && (layoutParams = viewGroupLJJLIIIJLJLI2.getLayoutParams()) != null) {
            layoutParams.height = this.I;
        }
        ViewGroup viewGroupLJJLIIIJLJLI3 = LJJLIIIJLJLI();
        if (viewGroupLJJLIIIJLJLI3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJJLIIIJLJLI3, layoutParams);
        }
        EventBusWrapper.unregister(this);
        C556160Lkp.LIZ.LIZIZ(this.f9156Y);
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.a.getAweme(), CommonFeedComponentEnum.LokiComponent, 103, new LokiComponent$onUnBind$1(this));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        QLiveData<String> qLiveData;
        C1673830tYA<C1672950tWk> c1673830tYA;
        C1673830tYA<String> c1673830tYA2;
        C1673830tYA<C951810alc> c1673830tYA3;
        C1673830tYA<String> c1673830tYA4;
        C1673830tYA<String> c1673830tYA5;
        C1673830tYA<Integer> c1673830tYA6;
        super.LJJJJLI();
        C787810Uoa.LJII(this);
        Lazy lazy = FeedLokiUnSelectOptReleaseAB.LIZ;
        if (!((Boolean) lazy.getValue()).booleanValue()) {
            LJJLIIIJLLLLLLLZ();
        }
        AdFeedUIControlVM adFeedUIControlVM = this.c;
        if (adFeedUIControlVM != null && (c1673830tYA6 = adFeedUIControlVM.a) != null) {
            c1673830tYA6.postValue(8);
        }
        this.L = 0;
        this.M = 0;
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA5 = adFeedPlayerVM.e) != null) {
            c1673830tYA5.removeObserver(this.u1);
        }
        AdFeedPlayerVM adFeedPlayerVM2 = this.d;
        if (adFeedPlayerVM2 != null && (c1673830tYA4 = adFeedPlayerVM2.g) != null) {
            c1673830tYA4.removeObserver(this.v1);
        }
        AdFeedPlayerVM adFeedPlayerVM3 = this.d;
        if (adFeedPlayerVM3 != null && (c1673830tYA3 = adFeedPlayerVM3.i) != null) {
            c1673830tYA3.removeObserver(this.x1);
        }
        AdFeedUIControlVM adFeedUIControlVM2 = this.c;
        if (adFeedUIControlVM2 != null && (c1673830tYA2 = adFeedUIControlVM2.l) != null) {
            c1673830tYA2.removeObserver(this.L0);
        }
        AdFeedUIControlVM adFeedUIControlVM3 = this.c;
        if (adFeedUIControlVM3 != null && (c1673830tYA = adFeedUIControlVM3.g) != null) {
            c1673830tYA.removeObserver(this.Z);
        }
        C2038307ru c2038307ru = this.Q;
        if (c2038307ru != null && (qLiveData = c2038307ru.b) != null) {
            qLiveData.removeObserver(this.H0);
        }
        Lazy lazy2 = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJFF(this.a.getAweme(), CommonFeedComponentEnum.LokiComponent, 102, new LokiComponent$onUnSelect$1(this));
        if (((Boolean) lazy.getValue()).booleanValue()) {
            LJJLIIIJLLLLLLLZ();
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.V0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZJ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0342 A[PHI: r0
      0x0342: PHI (r0v238 int) = (r0v245 int), (r0v253 int), (r0v254 int) binds: [B:138:0x0320, B:143:0x033a, B:136:0x031a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0345 A[Catch: all -> 0x036f, PHI: r0
      0x0345: PHI (r0v239 int) = (r0v238 int), (r0v249 int) binds: [B:145:0x0343, B:140:0x0330] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x036f, blocks: (B:125:0x02ea, B:127:0x0302, B:128:0x0308, B:130:0x030c, B:135:0x0316, B:137:0x031c, B:139:0x0322, B:141:0x0332, B:143:0x033a, B:146:0x0345, B:148:0x0348, B:150:0x034e, B:151:0x0352, B:153:0x0358, B:154:0x035d), top: B:368:0x02ea }] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x038c A[SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJLIJ() {
        /*
            Method dump skipped, instructions count: 2018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent.LJJIJLIJ():void");
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJ(String str) {
        super.LJJJ(str);
        if (LokiComponentObserverOpt.LIZ()) {
            this.v1.onChanged(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        super.LJJJJI(str);
        if (LokiComponentObserverOpt.LIZ()) {
            this.u1.onChanged(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJ(String str) {
        super.LJJJJJ(str);
        if (LokiComponentObserverOpt.LIZ()) {
            this.u1.onChanged(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        ILokiBus iLokiBusLIZ;
        C191Z c191z = this.B;
        if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
            iLokiBusLIZ.LJ("viewDisappeared", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJI(C951810alc params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJI(params);
        if (LokiComponentObserverOpt.LIZ()) {
            this.x1.onChanged(params);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        ILokiBus iLokiBusLIZ;
        C191Z c191z = this.B;
        if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
            iLokiBusLIZ.LJ("viewAppeared", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC21423018lt
    public final void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
        C1673830tYA<Function2<Boolean, String, Unit>> c1673830tYA;
        Function2<Boolean, String, Unit> value;
        C1573440qwF c1573440qwF = (C1573440qwF) this.V0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZIZ();
        }
        C1673720tXz c1673720tXz = this.P;
        if (c1673720tXz != null && (c1673830tYA = c1673720tXz.f) != null && (value = c1673830tYA.getValue()) != null) {
            value.invoke(Boolean.TRUE, "success");
        }
    }

    public final void LJJLIIIJJIZ(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC1673700tXx abstractC1673700tXx : this.F) {
            if (abstractC1673700tXx.LJJJLZIJ().length() > 0) {
                arrayList.add(abstractC1673700tXx.LJJJLZIJ());
            }
        }
        jSONObject.put("loki_render_components", arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0aBR] */
    /* JADX WARN: Type inference failed for: r0v22, types: [com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent$feedComponentLifecycle$1] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0qjl] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0tXg] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0cxn] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0aBQ] */
    public LokiComponent(final C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 235));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 237));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 236));
        this.F = new ArrayList();
        this.G = new LinkedHashMap();
        this.f9153J = new View.OnLayoutChangeListener() { // from class: X.0aBQ
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                Rect rect;
                Object parent;
                Rect rect2;
                FrameLayout.LayoutParams layoutParams;
                View view2;
                ViewGroup viewGroupLJJLIIIJLJLI = this.a.LJJLIIIJLJLI();
                if (viewGroupLJJLIIIJLJLI != null) {
                    rect = C547970LUi.LIZ(viewGroupLJJLIIIJLJLI);
                } else {
                    rect = new Rect();
                }
                ViewGroup viewGroupLJJLIIIJL = this.a.LJJLIIIJL();
                ViewGroup.LayoutParams layoutParams2 = null;
                if (viewGroupLJJLIIIJL != null) {
                    parent = viewGroupLJJLIIIJL.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
                    rect2 = C547970LUi.LIZ(view2);
                } else {
                    rect2 = new Rect();
                }
                int i9 = rect2.bottom - rect.bottom;
                LokiComponent lokiComponent = this.a;
                if (i9 == lokiComponent.H) {
                    return;
                }
                lokiComponent.H = i9;
                ViewGroup viewGroupLJJLIIIJL2 = lokiComponent.LJJLIIIJL();
                if (viewGroupLJJLIIIJL2 != null) {
                    layoutParams2 = viewGroupLJJLIIIJL2.getLayoutParams();
                }
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.bottomMargin = this.a.H;
                    ViewGroup viewGroupLJJLIIIJL3 = this.a.LJJLIIIJL();
                    if (viewGroupLJJLIIIJL3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJJLIIIJL3, layoutParams);
                    }
                }
            }
        };
        this.K = new View.OnLayoutChangeListener() { // from class: X.0aBR
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                ViewGroup.LayoutParams layoutParams;
                int height = 0;
                if (view != null && this.a.I == view.getHeight()) {
                    return;
                }
                LokiComponent lokiComponent = this.a;
                if (view != null) {
                    height = view.getHeight();
                }
                lokiComponent.I = height;
                ViewGroup viewGroupLJJLIIIJLJLI = this.a.LJJLIIIJLJLI();
                if (viewGroupLJJLIIIJLJLI != null && (layoutParams = viewGroupLJJLIIIJLJLI.getLayoutParams()) != null) {
                    layoutParams.height = this.a.I;
                    ViewGroup viewGroupLJJLIIIJLJLI2 = this.a.LJJLIIIJLJLI();
                    if (viewGroupLJJLIIIJLJLI2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJJLIIIJLJLI2, layoutParams);
                    }
                }
            }
        };
        this.U = new AObjectS181S0100000_44(this, 107);
        this.V = new AObjectS170S0100000_33(this, 84);
        this.W = new AObjectS95S0200000_44(this, provider, 10);
        this.f9155X = new AObjectS181S0100000_44(this, 108);
        this.f9156Y = new AObjectS168S0100000_31(this, 41);
        this.Z = new AObjectS87S0200000_33(provider, this, 9);
        this.H0 = new AObjectS87S0200000_33(provider, this, 8);
        this.L0 = new AObjectS170S0100000_33(provider, 85);
        this.P0 = new AObjectS95S0200000_44(this, provider, 9);
        this.V0 = LazyKt__LazyJVMKt.lazy(new ALambdaS569S0200000_44(this, provider, 18));
        this.b1 = new ILokiComponentLifeCycle(this) { // from class: com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent$feedComponentLifecycle$1
            public final /* synthetic */ LokiComponent LIZIZ;

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onLoadTemplateFinish(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onPageStart(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onStartLoadTemplate(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJFF(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                InterfaceC215144191n interfaceC215144191n = this.LIZIZ.A;
                if (interfaceC215144191n != null) {
                    interfaceC215144191n.LIZIZ(lokiComponent.LJIIIZ().getComponentId());
                }
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                InterfaceC215144191n interfaceC215144191n = this.LIZIZ.A;
                if (interfaceC215144191n != null) {
                    interfaceC215144191n.LIZIZ(lokiComponent.LJIIIZ().getComponentId());
                }
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.LIZIZ.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 210, new LokiComponent$feedComponentLifecycle$1$onClose$1(this.LIZIZ));
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZIZ(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.LIZIZ.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 201, new LokiComponent$feedComponentLifecycle$1$onRuntimeReady$1(this.LIZIZ));
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZLLL(InterfaceC21510018zv lokiComponent) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.LIZIZ.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 211, new LokiComponent$feedComponentLifecycle$1$onDestroy$1(this.LIZIZ));
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void onRenderSuccess(InterfaceC21510018zv lokiComponent) {
                View viewRealView;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Iterator it = ((ArrayList) this.LIZIZ.F).iterator();
                while (it.hasNext()) {
                    AbstractC1673700tXx abstractC1673700tXx = (AbstractC1673700tXx) it.next();
                    if (abstractC1673700tXx.LJJLIIIJJIZ(lokiComponent)) {
                        abstractC1673700tXx.LJJLIIIJ(lokiComponent);
                    }
                }
                Map<String, View> map = this.LIZIZ.G;
                String componentId = lokiComponent.LJIIIZ().getComponentId();
                IComponentView iComponentViewLJIIJ = lokiComponent.LJIIJ();
                if (iComponentViewLJIIJ != null) {
                    viewRealView = iComponentViewLJIIJ.realView();
                } else {
                    viewRealView = null;
                }
                map.put(componentId, viewRealView);
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.LIZIZ.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 205, new LokiComponent$feedComponentLifecycle$1$onRenderSuccess$2(this.LIZIZ));
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJ(InterfaceC21510018zv lokiComponent) {
                IComponentView iComponentViewLJIIJ;
                View viewRealView;
                View viewRealView2;
                View viewRealView3;
                IComponentView iComponentViewLJIIJ2;
                View viewRealView4;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                InterfaceC215144191n interfaceC215144191n = this.LIZIZ.A;
                if (interfaceC215144191n != null) {
                    interfaceC215144191n.LIZ(lokiComponent.LJIIIZ().getComponentId());
                }
                float f = 1.0f;
                if (((Boolean) LokiUnSelectReleaseViewAB.LIZ.getValue()).booleanValue() && (iComponentViewLJIIJ2 = lokiComponent.LJIIJ()) != null && (viewRealView4 = iComponentViewLJIIJ2.realView()) != null) {
                    viewRealView4.setAlpha(1.0f);
                }
                LokiComponent lokiComponent2 = this.LIZIZ;
                if (lokiComponent2.h && !Intrinsics.areEqual(lokiComponent2.i, "loki_jsb") && (iComponentViewLJIIJ = lokiComponent.LJIIJ()) != null && (viewRealView = iComponentViewLJIIJ.realView()) != null && viewRealView.getVisibility() == 0) {
                    IComponentView iComponentViewLJIIJ3 = lokiComponent.LJIIJ();
                    if (iComponentViewLJIIJ3 != null && (viewRealView3 = iComponentViewLJIIJ3.realView()) != null) {
                        if (this.LIZIZ.h) {
                            f = 0.0f;
                        }
                        viewRealView3.setAlpha(f);
                    }
                    IComponentView iComponentViewLJIIJ4 = lokiComponent.LJIIJ();
                    if (iComponentViewLJIIJ4 != null && (viewRealView2 = iComponentViewLJIIJ4.realView()) != null) {
                        viewRealView2.setEnabled(!this.LIZIZ.h);
                    }
                }
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.LIZIZ.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 207, new LokiComponent$feedComponentLifecycle$1$onShow$1(this.LIZIZ));
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LIZJ(InterfaceC21510018zv lokiComponent) {
                AdFeedUIControlVM adFeedUIControlVM;
                C1673830tYA<Integer> c1673830tYA;
                C191Z c191z;
                ILokiBus iLokiBusLIZ;
                C1673830tYA<C20288214Jx> c1673830tYA2;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                C1573050qvc c1573050qvc = this.LIZIZ.S;
                if (c1573050qvc != null && (c1673830tYA2 = c1573050qvc.a) != null) {
                    c1673830tYA2.setValue(new C20288214Jx("LokiComponent", lokiComponent.LJIIIZ().getComponentId()));
                }
                LokiComponent lokiComponent2 = this.LIZIZ;
                View viewRealView = null;
                if (lokiComponent2.f && (c191z = lokiComponent2.B) != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
                    iLokiBusLIZ.LIZ("viewAppeared", lokiComponent.LJIIIZ().getComponentId(), null);
                }
                Iterator it = ((ArrayList) this.LIZIZ.F).iterator();
                while (it.hasNext()) {
                    AbstractC1673700tXx abstractC1673700tXx = (AbstractC1673700tXx) it.next();
                    if (abstractC1673700tXx.LJJLIIIJJIZ(lokiComponent)) {
                        abstractC1673700tXx.LJJLIIIJILLIZJL(lokiComponent);
                    }
                }
                if (LokiRenderClickAreaExperiment.LIZ().getEnable() && LokiRenderClickAreaExperiment.LIZIZ(lokiComponent.LJIIIZ().getType())) {
                    int iIntValue = ((Number) LokiRenderClickAreaExperiment.LIZJ.getValue()).intValue();
                    int iIntValue2 = ((Number) LokiRenderClickAreaExperiment.LIZLLL.getValue()).intValue();
                    int iIntValue3 = ((Number) LokiRenderClickAreaExperiment.LJ.getValue()).intValue();
                    int iIntValue4 = ((Number) LokiRenderClickAreaExperiment.LJFF.getValue()).intValue();
                    IComponentView iComponentViewLJIIJ = lokiComponent.LJIIJ();
                    if (iComponentViewLJIIJ != null) {
                        viewRealView = iComponentViewLJIIJ.realView();
                    }
                    if (viewRealView != null) {
                        viewRealView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC1406605Vt(iIntValue, iIntValue2, iIntValue3, iIntValue4));
                        C1406205Vp.LIZ(viewRealView, iIntValue, iIntValue2, iIntValue3, iIntValue4);
                    }
                }
                C192H.LIZIZ(provider.getAweme(), "loki", lokiComponent.LJIIIZ().getTemplateUrl());
                C1675180taL c1675180taLLIZ = WeakStyleComponentShowPositionExp.LIZ();
                if (c1675180taLLIZ != null && c1675180taLLIZ.LIZ() && Intrinsics.areEqual(lokiComponent.LJIIIZ().getType(), "2838") && (adFeedUIControlVM = this.LIZIZ.c) != null && (c1673830tYA = adFeedUIControlVM.a) != null) {
                    c1673830tYA.postValue(7);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:103:0x01ee A[Catch: Exception -> 0x0200, TRY_LEAVE, TryCatch #0 {Exception -> 0x0200, blocks: (B:63:0x0152, B:65:0x0158, B:66:0x015c, B:68:0x0160, B:71:0x0167, B:73:0x0179, B:75:0x017f, B:77:0x0185, B:101:0x01e8, B:103:0x01ee, B:79:0x018b, B:81:0x0191, B:83:0x0197, B:84:0x01a0, B:86:0x01a6, B:88:0x01b5, B:90:0x01bb, B:91:0x01bf, B:93:0x01c5, B:95:0x01d1, B:97:0x01db, B:99:0x01e1), top: B:108:0x0152 }] */
            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onStartLoad(X.InterfaceC21510018zv r12) {
                /*
                    Method dump skipped, instructions count: 555
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.LokiComponent$feedComponentLifecycle$1.onStartLoad(X.18zv):void");
            }

            {
                this.LIZIZ = this;
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJII(InterfaceC21510018zv lokiComponent, JSONObject extra) {
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Intrinsics.checkNotNullParameter(extra, "extra");
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme = provider.getAweme();
                this.LIZIZ.getClass();
                ComponentTraceHelper.LJFF(aweme, CommonFeedComponentEnum.LokiComponent, 204, new LokiComponent$feedComponentLifecycle$1$onLoadSuccess$1(this.LIZIZ));
            }

            @Override // com.bytedance.ies.android.loki_api.component.ILokiComponentLifeCycle
            public final void LJI(InterfaceC21510018zv lokiComponent, C1673790tY6 error) {
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
                Intrinsics.checkNotNullParameter(error, "error");
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme = provider.getAweme();
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
                c19818112ZcLJ.LIZLLL("feed_downgrade", "refer");
                c19818112ZcLJ.LIZJ(Boolean.TRUE, "is_loki");
                c19818112ZcLJ.LIZJ(lokiComponent.LJIIIZ().getComponentId(), "loki_component_id");
                c19818112ZcLJ.LIZJ(lokiComponent.LJIIIZ().getTemplateUrl(), "url");
                c19818112ZcLJ.LIZJ(error.LIZJ, "fail_reason");
                c19818112ZcLJ.LJIIIZ();
                Iterator it = ((ArrayList) this.LIZIZ.F).iterator();
                while (it.hasNext()) {
                    AbstractC1673700tXx abstractC1673700tXx = (AbstractC1673700tXx) it.next();
                    if (abstractC1673700tXx.LJJLIIIJJIZ(lokiComponent)) {
                        abstractC1673700tXx.LJJLI(lokiComponent, error);
                    }
                }
                Lazy lazy = ComponentTraceHelper.LIZ;
                Aweme aweme2 = provider.getAweme();
                this.LIZIZ.getClass();
                ComponentTraceHelper.LJFF(aweme2, CommonFeedComponentEnum.LokiComponent, 208, new ALambdaS506S0200000_33(error, this.LIZIZ, 13));
            }
        };
        this.g1 = new IHostResourceLoadDepend() { // from class: X.0qjl
            @Override // com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend
            public final String LIZ(String str) {
                if (Intrinsics.areEqual(str, "full_screen_container")) {
                    return C1565670qji.LIZ();
                }
                if (Intrinsics.areEqual(str, "reward_ad")) {
                    return AdGeckoUtils.LIZ();
                }
                return null;
            }

            @Override // com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend
            public final void LIZIZ(String str, C1575060qyr callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }
        };
        this.p1 = new InterfaceC1673490tXc() { // from class: X.0tXg
            @Override // X.InterfaceC1673490tXc
            public final InterfaceC1673630tXq LIZ() {
                final LokiComponent lokiComponent = this.LIZ;
                return new InterfaceC1673630tXq() { // from class: X.0tXf
                    @Override // X.InterfaceC1673630tXq
                    public final void LIZIZ() {
                        lokiComponent.LIZIZ();
                    }

                    @Override // X.InterfaceC1673630tXq
                    public final void LIZ(InterfaceC21510018zv lokiComponent2) {
                        C1673830tYA<Boolean> c1673830tYA;
                        C1673830tYA<Integer> c1673830tYA2;
                        Intrinsics.checkNotNullParameter(lokiComponent2, "lokiComponent");
                        LokiComponent lokiComponent3 = lokiComponent;
                        int i = lokiComponent3.L + 1;
                        lokiComponent3.L = i;
                        if (i >= lokiComponent3.M) {
                            AdFeedUIControlVM adFeedUIControlVM = lokiComponent3.c;
                            if (adFeedUIControlVM != null && (c1673830tYA2 = adFeedUIControlVM.a) != null) {
                                c1673830tYA2.postValue(2);
                            }
                            C1673220tXB c1673220tXB = lokiComponent.f9154O;
                            if (c1673220tXB != null && (c1673830tYA = c1673220tXB.a) != null) {
                                c1673830tYA.setValue(Boolean.TRUE);
                            }
                        }
                    }
                };
            }

            @Override // X.InterfaceC1673490tXc
            public final C191Z LIZIZ() {
                return this.LIZ.B;
            }
        };
        this.u1 = new C1673260tXF(this, 0);
        this.v1 = new C1673260tXF(this, 2);
        this.x1 = new C1673260tXF(this, 1);
        this.y1 = new C191T(provider);
        this.C1 = new C191W(provider);
        this.H1 = new InterfaceC21538919Ay() { // from class: X.0cxn
            @Override // X.InterfaceC21538919Ay
            public final void sendEvent(String eventName, Map map) {
                AwemeRawAd awemeRawAdLIZIZ;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                Aweme aweme = provider.getAweme();
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, eventName, null);
                c19818112ZcLJ.LIZLLL("lynx_resource", "refer");
                c19818112ZcLJ.LIZ(map);
                c19818112ZcLJ.LJIIIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIL(C21401518iQ command) {
        boolean z;
        C191Z c191z;
        List<InterfaceC21510018zv> components;
        View viewRealView;
        View viewRealView2;
        float f;
        ILokiBus iLokiBusLIZ;
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        if (command.LIZ && !Intrinsics.areEqual(command.LIZIZ, "loki_jsb")) {
            z = true;
        } else {
            z = false;
        }
        C191Z c191z2 = this.B;
        if (c191z2 != null && (iLokiBusLIZ = c191z2.LIZ()) != null) {
            iLokiBusLIZ.LJ("onEnterClear", new JSONObject().put("value", z));
        }
        if (((Boolean) LokiComponentsEnterClearHandleAB.LIZ.getValue()).booleanValue() && (c191z = this.B) != null && (components = c191z.getComponents()) != null) {
            for (InterfaceC21510018zv interfaceC21510018zv : components) {
                Iterator it = ((ArrayList) this.F).iterator();
                while (true) {
                    if (it.hasNext()) {
                        AbstractC1673700tXx abstractC1673700tXx = (AbstractC1673700tXx) it.next();
                        if (!abstractC1673700tXx.LJJLIIIJJIZ(interfaceC21510018zv) || !abstractC1673700tXx.LJJLIIIIJ(interfaceC21510018zv)) {
                        }
                    } else {
                        IComponentView iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ();
                        if (iComponentViewLJIIJ != null && (viewRealView2 = iComponentViewLJIIJ.realView()) != null) {
                            if (z) {
                                f = 0.0f;
                            } else {
                                f = 1.0f;
                            }
                            viewRealView2.setAlpha(f);
                        }
                        IComponentView iComponentViewLJIIJ2 = interfaceC21510018zv.LJIIJ();
                        if (iComponentViewLJIIJ2 != null && (viewRealView = iComponentViewLJIIJ2.realView()) != null) {
                            viewRealView.setEnabled(!z);
                        }
                    }
                }
            }
        }
        C1573440qwF c1573440qwF = (C1573440qwF) this.V0.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZ(command);
        }
    }

    @Override // X.InterfaceC787820Uob
    public final void S1(int i, ConvertPageType type) {
        ILokiBus iLokiBusLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        C191Z c191z = this.B;
        if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
            iLokiBusLIZ.LJ("onEnterConvertPage", null);
        }
    }

    @Override // X.InterfaceC787820Uob
    public final void Gg(int i, long j, ConvertPageType type) {
        String str;
        ILokiBus iLokiBusLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        switch (C215126190v.LIZ[type.ordinal()]) {
            case 1:
                str = "landing_page";
                break;
            case 2:
                str = "personal_page";
                break;
            case 3:
                str = "ad_profile_page";
                break;
            case 4:
                str = "live_page";
                break;
            case 5:
                str = "goods_detail_page";
                break;
            case 6:
                str = "other_app_page";
                break;
            case 7:
                str = "chat_room";
                break;
            case 8:
                str = "poi_page";
                break;
            case 9:
                str = "sku_page";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        C191Z c191z = this.B;
        if (c191z != null && (iLokiBusLIZ = c191z.LIZ()) != null) {
            iLokiBusLIZ.LJ("onLeaveConvertPage", new JSONObject().put("page", str));
        }
    }
}

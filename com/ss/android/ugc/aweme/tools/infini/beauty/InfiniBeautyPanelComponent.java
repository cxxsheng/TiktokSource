package com.ss.android.ugc.aweme.tools.infini.beauty;

import X.AbstractC2274651Dts;
import X.C09BY;
import X.C0RFH;
import X.C0U93;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1373580ljt;
import X.C1374170lkq;
import X.C1390310mAs;
import X.C1391140mCD;
import X.C1391150mCE;
import X.C1391170mCG;
import X.C1391190mCI;
import X.C1391540mCr;
import X.C1391550mCs;
import X.C1391630mD0;
import X.C1391640mD1;
import X.C1391650mD2;
import X.C1391670mD4;
import X.C1391680mD5;
import X.C1391850mDM;
import X.C1776050wD2;
import X.C1DRD;
import X.C2260271DSc;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C2325508x8;
import X.C541840L6t;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C698360RKt;
import X.C698400RKx;
import X.C706770RhA;
import X.C736770SoS;
import X.C760580Tll;
import X.C767190TwQ;
import X.C768780Tyz;
import X.C962200b2N;
import X.InterfaceC1391570mCu;
import X.InterfaceC1392410mEG;
import X.InterfaceC1882870yzK;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC691070Qww;
import X.InterfaceC698250RKi;
import X.InterfaceC698290RKm;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import X.InterfaceC767530Twy;
import Y.ACListenerS553S0100000_29;
import Y.AConsumerS116S0100000_29;
import Y.AFunctionS462S0100000_29;
import Y.AObjectS289S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.ies.nle.editor_jni.INLEPurePlayer;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.ILASDKError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.api.FetchDataState;
import com.ss.android.ugc.aweme.data.CKBeautyUIChangeType;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.property.EditPageAddBeauty;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.NewBeautyModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyContext;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMonitor;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindow;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS28S0000100_29;
import kotlin.jvm.internal.ALambdaS55S0100100_29;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes24.dex */
public final class InfiniBeautyPanelComponent extends UIStateComponent<InterfaceC691070Qww, C1373580ljt, C1374170lkq> implements InterfaceC691070Qww, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] L;
    public final Function0<C1374170lkq> A;
    public int B;
    public final Lazy C;
    public boolean D;
    public final CompositeDisposable E;
    public final AObjectS289S0100000_29 F;
    public final InfiniBeautyPanelComponent$purePlayerInfoListener$1 G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Boolean> f13187J;
    public final String K;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C1391850mDM d;
    public final Lazy e;
    public final C1391150mCE f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public int j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public FetchDataState f13188m;
    public final Lazy n;
    public final Lazy o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680150QfK r;
    public final C680150QfK s;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f13189t;
    public final C680150QfK u;
    public boolean v;
    public final C680160QfL w;
    public final Map<InterfaceC741680SwN, C1391550mCs> x;
    public final Lazy y;
    public final Function0<C1373580ljt> z;

    @Override // X.InterfaceC691070Qww
    public final LiveData<Boolean> LIZLLL() {
        return this.f13187J;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1373580ljt> getDefaultStates() {
        return this.z;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.K;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374170lkq> getSceneActions() {
        return this.A;
    }

    public final C1390310mAs A0() {
        return (C1390310mAs) this.y.getValue();
    }

    @Override // X.InterfaceC691070Qww
    public final InterfaceC1391570mCu bM0() {
        return (InterfaceC1391570mCu) this.k.getValue();
    }

    public final CreationData getCreationData() {
        return (CreationData) this.q.getValue(this, L[1]);
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.p.getValue(this, L[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.E.dispose();
    }

    public final InfiniBeautyContext t0() {
        return (InfiniBeautyContext) this.n.getValue();
    }

    public final C0RFH u0() {
        return (C0RFH) this.i.getValue();
    }

    public final C698360RKt x0() {
        if (BeautyArchitectureTransformation.LIZ()) {
            return u0().LIZ().LIZ();
        }
        return t0().LIZ();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ik().Yh().observe(this, new C09BY(new ALambdaS888S0100000_4(this, 759)));
        ik().R9().observe(this, new C09BY(new ALambdaS913S0100000_29(this, 652)));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniBeautyPanelComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniBeautyPanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniBeautyPanelComponent.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniBeautyPanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniBeautyPanelComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniBeautyPanelComponent.class, "rootApi", "getRootApi()Lcom/ss/android/ugc/aweme/services/component/InfiniBusinessRootApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniBeautyPanelComponent.class, "saveDraftApi", "getSaveDraftApi()Lcom/ss/android/ugc/aweme/tools/infini/debugtool/InfiniSaveDraftApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public final void s0() {
        if (BeautyArchitectureTransformation.LIZ()) {
            u0().LIZ().LIZIZ(this, new ALambdaS900S0100000_16(this, 1000), true);
            u0().LIZIZ().LJJIIJZLJL();
            u0().LIZ().LIZJ.LJ.observe(this, Lifecycle.State.STARTED, new ALambdaS913S0100000_29(this, 649));
            return;
        }
        FetchDataState fetchDataState = this.f13188m;
        FetchDataState fetchDataState2 = FetchDataState.FETCHING;
        if (fetchDataState == fetchDataState2 || fetchDataState == FetchDataState.FETCH_SUCCESS) {
            return;
        }
        this.f13188m = fetchDataState2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((InterfaceC698290RKm) this.l.getValue()).LIZIZ(new InterfaceC698250RKi() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelComponent$fetchData$3
            @Override // X.InterfaceC698250RKi
            public final void LIZIZ(Map<String, String> map) {
                Intrinsics.checkNotNullParameter(map, "map");
            }

            @Override // X.InterfaceC698250RKi
            public final void LIZ(C698360RKt data) {
                Intrinsics.checkNotNullParameter(data, "data");
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InfiniBeautyPanelComponent fetchData onSuccess: size=");
                sb.append(data.LIZ.size());
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new InfiniBeautyPanelComponent$fetchData$3$onSuccess$1(this.LIZ, data, jCurrentTimeMillis, null), 3, null);
            }

            @Override // X.InterfaceC698250RKi
            public final void onError(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.LIZ.f13188m = FetchDataState.FETCH_ERROR;
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("InfiniBeautyPanelComponent fetchData onError: msg:");
                sb.append(msg);
                CKBeautyLog.LIZIZ(StringBuilderCache.release(sb));
            }
        });
    }

    public final void D0() {
        float fDip2Px;
        if (this.v) {
            fDip2Px = UIUtils.dip2Px(C2274291DtI.LJ(this), 236.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(C2274291DtI.LJ(this), 177.0f);
        }
        this.B = (int) fDip2Px;
        Pair<Integer, Integer> pairZ0 = z0();
        for (InfiniWindow infiniWindow : ik().Ky()) {
            infiniWindow.LJIL(new C767190TwQ(false, pairZ0.getFirst().intValue(), pairZ0.getSecond().intValue() - AVScreenAdaptPresenter.LIZ.LJIILJJIL(null), 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136));
            InterfaceC741680SwN interfaceC741680SwN = infiniWindow.k;
            Pair<Integer, Integer> pairZ02 = z0();
            ik().rL(interfaceC741680SwN, new C767190TwQ(false, pairZ02.getFirst().intValue(), pairZ02.getSecond().intValue(), 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262128), true, null);
            infiniWindow.LJIJJLI();
        }
    }

    public final void cancel() {
        if (B0()) {
            Activity activityLJ = C2274291DtI.LJ(this);
            C1DRD c1drd = new C1DRD();
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LIZIZ = "确认退出美颜";
            c2260271DSc.LIZ = "退出美颜将不保存修改，是否退出";
            c1drd.LIZIZ("退出", new ACListenerS553S0100000_29(this, 15));
            c1drd.LIZ("取消", new ACListenerS553S0100000_29(this, 16));
            c1drd.LIZ.LJIIZILJ = false;
            CreativeStyleDialogFactory.LIZ(activityLJ, 1816, c1drd).show();
            if (BeautyArchitectureTransformation.LIZ()) {
                bM0().LJIILIIL("page_cancel", C1391630mD0.LIZLLL(x0()));
                return;
            } else {
                InfiniBeautyMobHelper.LJIILIIL(getCreationData(), C1391630mD0.LIZLLL(x0()), "page_cancel");
                return;
            }
        }
        if (BeautyArchitectureTransformation.LIZ()) {
            bM0().LJIJJ("cancel", C1391630mD0.LJI(x0()), false, C1391630mD0.LIZLLL(x0()));
        } else {
            InfiniBeautyMobHelper.LJII("cancel", C1391630mD0.LJI(x0()), false, C1391630mD0.LIZLLL(x0()));
        }
        hidePanel();
    }

    public final void hidePanel() {
        C0U93 c0u93LIZLLL;
        C680160QfL c680160QfL = this.f13189t;
        KProperty<?>[] kPropertyArr = L;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[4]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.BeautyPanel);
        }
        ik().xd("infini_beauty", false, false);
        ik().HT0(ik().r5(), this.G);
        ik().rV("infini_beauty_focus", false);
        ((InterfaceC429780GmT) this.s.getValue(this, kPropertyArr[3])).zo0().LIZJ((InterfaceC429660GmH) this.H.getValue());
        ((InfiniGesturesApi) this.r.getValue(this, kPropertyArr[2])).Kv(InfiniGesturesApi.GesturesMode.NORMAL);
        for (InfiniWindow infiniWindow : ik().Ky()) {
            infiniWindow.LJIL(new C767190TwQ(true, 0.0f, 0.0f, 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262136));
            ik().rL(infiniWindow.k, new C767190TwQ(true, 0.0f, 0.0f, 0L, null, false, 0.0f, 0, 0.0f, false, false, false, 0, false, false, null, 262128), true, null);
            infiniWindow.LJIJJLI();
        }
        if (this.a.isAdded(A0())) {
            this.a.remove(A0());
        }
        this.f13187J.setValue(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Integer, Integer> z0() {
        float f;
        int iIntValue;
        float fLJIIIZ = (C706770RhA.LJIIIZ(C2274291DtI.LJ(this)) / 9) * 16;
        float fIntValue = ((InfiniBusinessRootApi) this.u.getValue(this, L[5])).getRootSize().getSecond().intValue();
        Intrinsics.checkNotNull(ik().f9().getValue());
        float fIntValue2 = ((fIntValue - ((C736770SoS) r0).LIZLLL) - this.B) - ((Number) this.C.getValue()).intValue();
        if (fIntValue2 > fLJIIIZ) {
            f = 1.0f;
        } else {
            f = fIntValue2 / fLJIIIZ;
        }
        float f2 = (fIntValue2 - (fLJIIIZ * f)) / 2.0f;
        if (CreationReviewerExtKt.LLLZ(getCreationData())) {
            iIntValue = 0;
        } else {
            iIntValue = ((Number) this.C.getValue()).intValue();
        }
        return TuplesKt.to(Integer.valueOf((int) (iIntValue + f2)), Integer.valueOf((int) (f2 + this.B)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:76:0x0050, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B0() {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelComponent.B0():boolean");
    }

    public final boolean E0(InterfaceC741680SwN interfaceC741680SwN) {
        if (InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwN.getData())) {
            return !InfiniPackDataReviewerExtKt.LJJLIIIJJI(interfaceC741680SwN.getData());
        }
        return C760580Tll.LJIIJJI(interfaceC741680SwN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC691070Qww
    public final void Z01(boolean z) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        int i;
        Object next;
        int intensity;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        Boolean hasApplyDefault;
        Boolean showDot;
        Boolean boolIsSelected;
        C1391680mD5 c1391680mD5;
        Object next2;
        Object next3;
        String draftDirFilePath;
        String string;
        AssetMediaType assetMediaType;
        C0U93 c0u93LIZLLL;
        if (z && !(!x0().LIZ.isEmpty())) {
            Context contextLJFF = C2274291DtI.LJFF(this);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = "资源加载中，请稍后重试";
            CreativeStyleToastFactory.LIZ(contextLJFF, c677850Qbc).show();
            if (BeautyArchitectureTransformation.LIZ()) {
                if (u0().LIZIZ().Bg() == FetchDataState.NO_FETCH || u0().LIZIZ().Bg() == FetchDataState.FETCH_ERROR) {
                    s0();
                    return;
                }
                return;
            }
            FetchDataState fetchDataState = this.f13188m;
            if (fetchDataState != FetchDataState.NO_FETCH && fetchDataState != FetchDataState.FETCH_ERROR) {
                return;
            }
            s0();
            return;
        }
        C680160QfL c680160QfL = this.f13189t;
        KProperty<?>[] kPropertyArr = L;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[4]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.BeautyPanel);
        }
        ik().Q10().LIZ(this.F);
        ik().Q10().observe(this, this.F);
        ik().xd("infini_beauty", true, false);
        ik().X4(ik().r5(), this.G);
        View viewFindViewById = this.a.findViewById(this.c);
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        T value = ik().f9().getValue();
        Intrinsics.checkNotNull(value);
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ((C736770SoS) value).LIZLLL;
        ik().rV("infini_beauty_focus", true);
        ((InterfaceC429780GmT) this.s.getValue(this, kPropertyArr[3])).zo0().LIZIZ((InterfaceC429660GmH) this.H.getValue());
        ((InfiniGesturesApi) this.r.getValue(this, kPropertyArr[2])).Kv(InfiniGesturesApi.GesturesMode.DISABLE);
        List<NewBeautyModel> beautyModelList = ik().r5().getData().getInfiniBeautyData().getBeautyModelList();
        if (beautyModelList.isEmpty()) {
            C1391630mD0.LJIIIIZZ(x0());
            Iterator it = ((ArrayList) C1391630mD0.LIZJ(x0())).iterator();
            while (it.hasNext()) {
                C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
                String strLJI = c1391640mD1.LJI();
                String strLJIIIIZZ = c1391640mD1.LJIIIIZZ();
                String name = c1391640mD1.LIZ.getName();
                C1391540mCr c1391540mCr = c1391640mD1.LJ;
                beautyModelList.add(new NewBeautyModel(strLJI, strLJIIIIZZ, name, c1391540mCr.LJII.LIZIZ, Boolean.valueOf(c1391540mCr.LIZ), Boolean.valueOf(c1391640mD1.LJ.LJ), Boolean.valueOf(c1391640mD1.LJ.LJFF)));
            }
            i = 0;
        } else {
            if (EditPageAddBeauty.LIZJ() && (c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) x0().LIZ)) != null) {
                Iterator<T> it2 = beautyModelList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(((NewBeautyModel) next2).getEffectId(), "external_style_id_v1")) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                NewBeautyModel newBeautyModel = (NewBeautyModel) next2;
                Iterator<T> it3 = beautyModelList.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next3 = it3.next();
                        if (Intrinsics.areEqual(((NewBeautyModel) next3).getEffectId(), "external_style_id_v2")) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                NewBeautyModel newBeautyModel2 = (NewBeautyModel) next3;
                if (newBeautyModel != null && !TextUtils.isEmpty(newBeautyModel.getResourceId()) && !Intrinsics.areEqual(newBeautyModel.getResourceId(), c1391680mD5.LIZJ.get(1).LJIIIIZZ())) {
                    String resourceId = newBeautyModel.getResourceId();
                    if (resourceId == null) {
                        resourceId = "external_style_id_v1";
                    }
                    C1391640mD1 c1391640mD1LIZIZ = C1391630mD0.LIZIZ(c1391680mD5, resourceId);
                    if (c1391640mD1LIZIZ != null) {
                        List<C1391640mD1> list = c1391680mD5.LIZJ;
                        Effect effect = (Effect) C2325508x8.LIZ(C2325508x8.LIZJ(c1391640mD1LIZIZ.LIZ), Effect.class);
                        effect.setEffectId("external_style_id_v1");
                        effect.setParentId(null);
                        C1391650mD2 c1391650mD2 = c1391640mD1LIZIZ.LIZIZ;
                        List<C1391640mD1> list2 = c1391640mD1LIZIZ.LIZJ;
                        C1391670mD4 c1391670mD4 = c1391640mD1LIZIZ.LIZLLL;
                        C1391540mCr c1391540mCr2 = c1391640mD1LIZIZ.LJ;
                        list.set(1, new C1391640mD1(effect, c1391650mD2, list2, c1391670mD4, new C1391540mCr(false, false, c1391540mCr2.LJFF, false, c1391540mCr2.LJII, c1391540mCr2.LJIIIIZZ, 95)));
                    }
                }
                if (newBeautyModel2 != null && !TextUtils.isEmpty(newBeautyModel2.getResourceId()) && !Intrinsics.areEqual(newBeautyModel2.getResourceId(), c1391680mD5.LIZJ.get(2).LJIIIIZZ())) {
                    String resourceId2 = newBeautyModel2.getResourceId();
                    if (resourceId2 == null) {
                        resourceId2 = "external_style_id_v2";
                    }
                    C1391640mD1 c1391640mD1LIZIZ2 = C1391630mD0.LIZIZ(c1391680mD5, resourceId2);
                    if (c1391640mD1LIZIZ2 != null) {
                        List<C1391640mD1> list3 = c1391680mD5.LIZJ;
                        Effect effect2 = (Effect) C2325508x8.LIZ(C2325508x8.LIZJ(c1391640mD1LIZIZ2.LIZ), Effect.class);
                        effect2.setEffectId("external_style_id_v2");
                        effect2.setParentId(null);
                        C1391650mD2 c1391650mD22 = c1391640mD1LIZIZ2.LIZIZ;
                        List<C1391640mD1> list4 = c1391640mD1LIZIZ2.LIZJ;
                        C1391670mD4 c1391670mD42 = c1391640mD1LIZIZ2.LIZLLL;
                        C1391540mCr c1391540mCr3 = c1391640mD1LIZIZ2.LJ;
                        list3.set(2, new C1391640mD1(effect2, c1391650mD22, list4, c1391670mD42, new C1391540mCr(false, false, c1391540mCr3.LJFF, false, c1391540mCr3.LJII, c1391540mCr3.LJIIIIZZ, 95)));
                    }
                }
            }
            Iterator it4 = ((ArrayList) C1391630mD0.LIZJ(x0())).iterator();
            while (it4.hasNext()) {
                C1391640mD1 c1391640mD12 = (C1391640mD1) it4.next();
                Iterator<T> it5 = beautyModelList.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next = it5.next();
                        if (Intrinsics.areEqual(((NewBeautyModel) next).getEffectId(), c1391640mD12.LJI())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                NewBeautyModel newBeautyModel3 = (NewBeautyModel) next;
                C698400RKx c698400RKx = c1391640mD12.LJ.LJII;
                if (newBeautyModel3 != null) {
                    intensity = newBeautyModel3.getIntensity();
                } else {
                    intensity = 0;
                }
                c698400RKx.LIZIZ = intensity;
                C1391540mCr c1391540mCr4 = c1391640mD12.LJ;
                if (newBeautyModel3 != null && (boolIsSelected = newBeautyModel3.isSelected()) != null) {
                    zBooleanValue = boolIsSelected.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                c1391540mCr4.LIZ = zBooleanValue;
                C1391540mCr c1391540mCr5 = c1391640mD12.LJ;
                if (newBeautyModel3 != null && (showDot = newBeautyModel3.getShowDot()) != null) {
                    zBooleanValue2 = showDot.booleanValue();
                } else {
                    zBooleanValue2 = false;
                }
                c1391540mCr5.LJ = zBooleanValue2;
                C1391540mCr c1391540mCr6 = c1391640mD12.LJ;
                if (newBeautyModel3 != null && (hasApplyDefault = newBeautyModel3.getHasApplyDefault()) != null) {
                    zBooleanValue3 = hasApplyDefault.booleanValue();
                } else {
                    zBooleanValue3 = false;
                }
                c1391540mCr6.LJFF = zBooleanValue3;
                c1391640mD12.LJ.LJI = false;
            }
            i = 0;
        }
        if (BeautyArchitectureTransformation.LIZ()) {
            u0().LIZ().LIZLLL(CKBeautyUIChangeType.NONE);
            u0().LIZ().LIZLLL(CKBeautyUIChangeType.LIST_CHANGE);
        } else {
            t0().LIZJ(CKBeautyUIChangeType.NONE);
            t0().LIZJ(CKBeautyUIChangeType.LIST_CHANGE);
        }
        if (!this.a.isAdded(A0())) {
            this.a.add(this.c, A0(), "InfiniBeautyPanelScene");
        } else if (!this.a.isShowing(A0())) {
            this.a.show(A0());
        }
        if (BeautyArchitectureTransformation.LIZ()) {
            bM0().LIZ();
        } else {
            InfiniBeautyMobHelper.LJIIL(getCreationData());
        }
        D0();
        if (!this.D) {
            ILASDKInitializer.LIZ.LIZIZ();
        }
        ILASDKImpl iLASDKImpl = C1776050wD2.LIZ;
        iLASDKImpl.getClass();
        if (iLASDKImpl.LIZIZ() != ILASDKError.kILASucc) {
            Context contextLJFF2 = C2274291DtI.LJFF(this);
            C677850Qbc c677850Qbc2 = new C677850Qbc();
            c677850Qbc2.LIZ.LIZ = "检测中，美颜仅对人脸生效";
            CreativeStyleToastFactory.LIZ(contextLJFF2, c677850Qbc2).show();
        } else {
            AssetVector assetVector = new AssetVector();
            InterfaceC741680SwN interfaceC741680SwNR5 = ik().r5();
            for (Object obj : interfaceC741680SwNR5.getEditor().LJIIJ().LLJ()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String first = ((InterfaceC732090Sgu) obj).getResourceInfo().getFirst();
                C2268221DjV.LIZ().LJJJLZIJ();
                AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                if (!StringsKt__StringsJVMKt.startsWith(first, CreativeNPInjectParams.LJIIIZ, true) && FileUtils.LIZJ(first)) {
                    InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.getOrNull(interfaceC741680SwNR5.getData().getOriginDataList(), i);
                    if (infiniClipOriginalData != null) {
                        draftDirFilePath = infiniClipOriginalData.getOriginResourcePath();
                    } else {
                        draftDirFilePath = null;
                    }
                    if (getCreationData().fromDraft() && !FileUtils.LIZJ(draftDirFilePath)) {
                        InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.getOrNull(interfaceC741680SwNR5.getData().getOriginDataList(), i);
                        if (infiniClipOriginalData2 != null) {
                            draftDirFilePath = infiniClipOriginalData2.getDraftDirFilePath();
                        } else {
                            draftDirFilePath = null;
                        }
                    }
                    InfiniClipOriginalData infiniClipOriginalData3 = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.getOrNull(interfaceC741680SwNR5.getData().getOriginDataList(), i);
                    if (infiniClipOriginalData3 == null || (string = Long.valueOf(infiniClipOriginalData3.getAlbumId()).toString()) == null) {
                        string = "";
                    }
                    Asset assetLIZ = C541840L6t.LIZ(first, draftDirFilePath, string, null, 24);
                    com.bytedance.ilasdk.jni.Asset asset = new com.bytedance.ilasdk.jni.Asset();
                    asset.setAsset_id_(assetLIZ.getLocalId());
                    asset.setWidth_(assetLIZ.getWidth());
                    asset.setHeight_(assetLIZ.getHeight());
                    int type = assetLIZ.getType();
                    if (type != 1) {
                        if (type != 3) {
                            assetMediaType = AssetMediaType.kAssetTypeUnknow;
                        } else {
                            assetMediaType = AssetMediaType.kAssetTypeVideo;
                        }
                    } else {
                        assetMediaType = AssetMediaType.kAssetTypeImage;
                    }
                    asset.setMedia_type_(assetMediaType);
                    asset.setDuration_ms_(assetLIZ.getVideoDuration());
                    asset.setSource_(assetLIZ.getResourcePath());
                    assetVector.add(asset);
                }
                i = i2;
            }
            Observable observableJust = Observable.just(assetVector);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (BeautyArchitectureTransformation.LIZ()) {
                bM0().LJ(0L, "start");
            } else {
                InfiniBeautyMonitor.LIZIZ(getCreationData(), "start", 0L);
            }
            Disposable disposableSubscribe = observableJust.subscribeOn(Schedulers.io()).flatMap(new AFunctionS462S0100000_29((Function1) new ALambdaS900S0100000_16(this, 999), 20)).timeout(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS55S0100100_29(this, jCurrentTimeMillis, 12), NitaOptAB.OPEN_ALL), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 647), NitaOptAB.OPEN_ALL));
            if (disposableSubscribe != null) {
                this.E.add(disposableSubscribe);
            }
        }
        this.f13187J.setValue(Boolean.TRUE);
        setState(new ALambdaS913S0100000_29(this, 654));
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelComponent$purePlayerInfoListener$1] */
    public InfiniBeautyPanelComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.ey3;
        this.d = new C1391850mDM(EditPageAddBeauty.LIZIZ().LIZLLL(), false, false, 0, false, false, false, false, true, false, false, false, false, false, false, false, false, false, false, EditPageAddBeauty.LIZ(), false, false, null, BeautyArchitectureTransformation.LIZ(), 2013233150, 0);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 991));
        boolean zLIZ = EditPageAddBeauty.LIZ();
        boolean zLIZ2 = BeautyArchitectureTransformation.LIZ();
        C1391140mCD c1391140mCD = new C1391140mCD(0, R.color.__res_0x7f06112d, 14.0f, 16.0f, 52.0f, 2363);
        this.f = new C1391150mCE(new C962200b2N(false, 7), new C1391190mCI(15), c1391140mCD, new C1391170mCG(false, false, 161.0f, 16.0f), null, null, zLIZ, zLIZ2, 48);
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(618));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(765));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 988));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 989));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 819));
        this.f13188m = FetchDataState.NO_FETCH;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 987));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 986));
        this.p = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.q = C680170QfM.LIZ(diContainer, CreationData.class);
        this.r = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.s = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.f13189t = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.u = C680170QfM.LIZ(diContainer, InfiniBusinessRootApi.class);
        this.w = C680170QfM.LIZIZ(diContainer, InfiniSaveDraftApi.class);
        this.x = new LinkedHashMap();
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 992));
        this.z = AFLambdaS327S0000000_29.get$arr$(619);
        this.A = new ALambdaS860S0100000_29(this, 822);
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 990));
        this.E = new CompositeDisposable();
        this.F = new AObjectS289S0100000_29(this, 33);
        this.G = new INLEPurePlayer.INLEPurePlayerInfoListener() { // from class: com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelComponent$purePlayerInfoListener$1
            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZIZ() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LJI() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPlayEnd() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void onPrepared() {
                Intrinsics.checkNotNullParameter(this, "this");
            }

            @Override // com.bytedance.ies.nle.editor_jni.INLEPurePlayer.INLEPurePlayerInfoListener
            public final void LIZ(int i, long j) {
                this.LIZ.setState(new ALambdaS28S0000100_29(j, 1));
            }
        };
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 821));
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 820));
        this.f13187J = new MutableLiveData<>(Boolean.FALSE);
        this.K = "InfiniBeautyPanelComponent";
    }
}

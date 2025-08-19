package com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance;

import X.AbstractC2274651Dts;
import X.C0SPH;
import X.C0U8H;
import X.C0U8O;
import X.C0U93;
import X.C0UC9;
import X.C0UCE;
import X.C0UCF;
import X.C0UCH;
import X.C0UCJ;
import X.C0UCM;
import X.C0UD0;
import X.C1029050cmC;
import X.C1098190eZi;
import X.C1249404nx;
import X.C1374920lm3;
import X.C1831270xe6;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C741260Svh;
import X.C768780Tyz;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC717540RyX;
import X.InterfaceC730710Seg;
import X.InterfaceC739710StC;
import X.InterfaceC767530Twy;
import X.InterfaceC772540UCb;
import Y.AObjectS288S0100000_18;
import Y.AObserverS248S0100000_18;
import android.os.Handler;
import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.property.QuickSwitchEditMultiMaterial;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS88S0110000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class GenericTemplateEntranceComponent extends UISlotComponent<C0UCF, GenericTemplateEntranceScene, C0UCJ, C1249404nx> implements C0UCF, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] x;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final C680160QfL g;
    public final C680160QfL h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680160QfL k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13354m;
    public boolean n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final String r;
    public final Function0<C0UCJ> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<C1249404nx> f13355t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C0UCJ> getDefaultStates() {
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
    public final Function0<C1249404nx> getSceneActions() {
        return this.f13355t;
    }

    @Override // X.C0UCF
    public final void yq0() {
        A0();
    }

    @Override // X.C0UCF
    public final void A60() {
        D0(false);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<GenericTemplateEntranceScene> getSceneInstance() {
        return new ALambdaS849S0100000_18(this, 653);
    }

    @Override // X.C0UCF
    public final void Cv0() {
        setState(new ALambdaS28S0010000_18(false, 8));
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, x[4]);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        setState(AFLambdaS375S0000000_18.get$arr$(232));
        super.hide();
    }

    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, x[0]);
    }

    public final C0UC9 s0() {
        return (C0UC9) this.c.getValue(this, x[1]);
    }

    public final InfiniGesturesApi t0() {
        return (InfiniGesturesApi) this.j.getValue(this, x[8]);
    }

    public final boolean u0() {
        return ((Boolean) this.p.getValue()).booleanValue();
    }

    public final C0UD0 x0() {
        C0UC9 c0uc9S0 = s0();
        if (c0uc9S0 instanceof C0UD0) {
            return (C0UD0) c0uc9S0;
        }
        return null;
    }

    public final C0UCM z0() {
        return (C0UCM) this.g.getValue(this, x[5]);
    }

    public final void A0() {
        this.n = true;
        hide();
        t0().wd1((C741260Svh) this.v.getValue());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        t0().wd1((C741260Svh) this.v.getValue());
        CW0(false);
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        LiveData<Boolean> liveDataLIZLLL;
        C692300Qyv c692300QyvY6;
        C680160QfL c680160QfL = this.h;
        KProperty<?>[] kPropertyArr = x;
        C0SPH c0sph = (C0SPH) c680160QfL.getValue(this, kPropertyArr[6]);
        if (c0sph != null && (c692300QyvY6 = c0sph.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            return;
        }
        InfiniFilterApi infiniFilterApi = (InfiniFilterApi) this.i.getValue(this, kPropertyArr[7]);
        if ((infiniFilterApi == null || (liveDataLIZLLL = infiniFilterApi.LIZLLL()) == null || !Intrinsics.areEqual(liveDataLIZLLL.getValue(), Boolean.TRUE)) && !CreationReviewerExtKt.LJIIIIZZ(getCreationData()) && !this.n) {
            super.show();
            setState(AFLambdaS375S0000000_18.get$arr$(233));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "genericTemplateApi", "getGenericTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/panel/GenericTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "toolbarApi", "getToolbarApi()Lcom/ss/android/ugc/aweme/toolbar/ToolbarApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "advApi", "getAdvApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "filterApi", "getFilterApi()Lcom/ss/android/ugc/aweme/tools/infini/filter/InfiniFilterApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "brushApi", "getBrushApi()Lcom/ss/android/ugc/aweme/brush/BrushApiComponent;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "infiniThumbsApi", "getInfiniThumbsApi()Lcom/ss/android/ugc/aweme/tools/infini/thumb/InfiniThumbsApi;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GenericTemplateEntranceComponent.class, "genericTemplateEditApi", "getGenericTemplateEditApi()Lcom/ss/android/ugc/aweme/tools/infini/generictemplate/edit/GenericTemplateEditApi;", 0);
        Reflection.property1(propertyReference1Impl12);
        x = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C0U93 c0u93LIZLLL;
        C1374920lm3 c1374920lm3LJ;
        MutableLiveData mutableLiveDataZm;
        super.onCreate();
        ik().Ph().observe(this, new AObjectS288S0100000_18(this, 90));
        if (this.a.LIZLLL(InterfaceC767530Twy.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC767530Twy.class, new ALambdaS902S0100000_18(this, 620));
        }
        if (this.a.LIZLLL(C0UCH.class)) {
            whenReadyOrThrowInternal(this.a, C0UCH.class, new ALambdaS902S0100000_18(this, 621));
        }
        if (u0()) {
            if (this.a.LIZLLL(EditSlideSlipBottomStickerApi.class)) {
                whenReadyOrThrowInternal(this.a, EditSlideSlipBottomStickerApi.class, new ALambdaS902S0100000_18(this, 627));
            }
            if (this.a.LIZLLL(C0U8O.class)) {
                whenReadyOrThrowInternal(this.a, C0U8O.class, new ALambdaS902S0100000_18(this, 628));
            }
            if (this.a.LIZLLL(C0U8H.class)) {
                whenReadyOrThrowInternal(this.a, C0U8H.class, new ALambdaS902S0100000_18(this, 629));
            }
        }
        C0UC9 c0uc9S0 = s0();
        if (c0uc9S0 != null && (mutableLiveDataZm = c0uc9S0.Zm()) != null) {
            mutableLiveDataZm.observe(this, new C1029050cmC(new ALambdaS902S0100000_18(this, 626)));
        }
        if (C1831270xe6.LIZ(getCreationData())) {
            C0UD0 c0ud0X0 = x0();
            if (c0ud0X0 != null) {
                c0ud0X0.LLLIL().observe(this, new C1029050cmC(new ALambdaS902S0100000_18(this, 632)));
            }
            if (this.a.LIZLLL(C0UCE.class)) {
                whenReadyOrThrowInternal(this.a, C0UCE.class, new ALambdaS902S0100000_18(this, 631));
            }
            InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.d.getValue(this, x[2]);
            if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null && (c1374920lm3LJ = c0u93LIZLLL.LJ()) != null) {
                C768780Tyz.LIZ(c1374920lm3LJ, this, new AObserverS248S0100000_18(this, 9));
            }
            t0().NG((C741260Svh) this.v.getValue());
        }
        if (this.a.LIZLLL(InterfaceC739710StC.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC739710StC.class, new ALambdaS902S0100000_18(this, 622));
        }
    }

    @Override // X.C0UCF
    public final void LLJJ(boolean z) {
        ((InfiniGeneralGesture) this.v.getValue()).LJ = z;
    }

    @Override // X.C0UCF
    public final void iP(boolean z) {
        setState(new ALambdaS28S0010000_18(z, 9));
        LLJJ(z);
    }

    public final void B0(boolean z) {
        iP(z);
        if (EditorPerfOptSwitch.LIZ().getEditToolbarComponentLazyLoadOpt()) {
            if (this.a.LIZLLL(C0UCM.class)) {
                whenReadyOrThrowInternal(this.a, C0UCM.class, new ALambdaS88S0110000_18(this, z, 21));
            }
        } else {
            C0UCM c0ucmZ0 = z0();
            if (c0ucmZ0 == null) {
                return;
            }
            c0ucmZ0.jI(OptimizeEditToolbarLocalPosition.GENERIC_TEMPLATE, !z);
        }
    }

    @Override // X.C0UCF
    public final void CW0(boolean z) {
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateEntranceScene showBeatLoading ");
        sb.append(z);
        sb.append("  ");
        sb.append(Log.getStackTraceString(new Throwable()));
        ToolsLogUtil.d(c1098190eZi, StringBuilderCache.release(sb));
        setState(new ALambdaS28S0010000_18(z, 10));
    }

    public final void D0(boolean z) {
        C0UCH c0uch;
        if (!z) {
            setState(AFLambdaS375S0000000_18.get$arr$(234));
            return;
        }
        if (this.n || getState().LIZ) {
            return;
        }
        if ((!QuickSwitchEditMultiMaterial.LIZ() && (c0uch = (C0UCH) this.l.getValue(this, x[10])) != null && c0uch.isShowing()) || CreationReviewerExtKt.LJIIIIZZ(getCreationData())) {
            return;
        }
        ((Handler) this.o.getValue()).postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent$showEntrance$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setState(AFLambdaS375S0000000_18.get$arr$(235));
            }
        }, 300L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericTemplateEntranceComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0UC9.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0UCM.class);
        this.h = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.i = C680170QfM.LIZIZ(diContainer, InfiniFilterApi.class);
        this.j = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.k = C680170QfM.LIZIZ(diContainer, InterfaceC717540RyX.class);
        this.l = C680170QfM.LIZIZ(diContainer, C0UCH.class);
        this.f13354m = C680170QfM.LIZIZ(diContainer, InterfaceC772540UCb.class);
        this.o = LazyKt__LazyJVMKt.lazy((GenericTemplateEntranceComponent$mainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.tools.infini.generictemplate.entrance.GenericTemplateEntranceComponent$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "GenericTemplateEntranceComponent$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 646));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 644));
        this.r = "GenericTemplateEntranceComponent";
        this.s = AFLambdaS316S0000000_18.get$arr$(620);
        this.f13355t = new ALambdaS849S0100000_18(this, 652);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 647));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 350));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 645));
    }
}

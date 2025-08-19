package com.ss.android.ugc.aweme.tools.infini.gestures;

import X.AbstractC2274651Dts;
import X.C0SPH;
import X.C0U93;
import X.C1373070lj4;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C732330ShI;
import X.C732340ShJ;
import X.C732350ShK;
import X.C732360ShL;
import X.C741170SvY;
import X.C741260Svh;
import X.C760580Tll;
import X.C768780Tyz;
import X.InterfaceC1375000lmB;
import X.InterfaceC680210QfQ;
import X.InterfaceC716090RwC;
import X.InterfaceC730710Seg;
import X.InterfaceC732090Sgu;
import X.InterfaceC741230Sve;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import Y.AObjectS287S0100000_17;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.EnableDowngradeAlgoWhenDragImageInterval;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPreviewGestureUIV2Component extends UISlotComponent<InterfaceC1375000lmB, InfiniPreviewGestureScene, C732360ShL, C732330ShI> implements InterfaceC1375000lmB, InterfaceC741230Sve, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer a;
    public final Function0<C732360ShL> b;
    public final Function0<C732330ShI> c;
    public final Lazy d;
    public float e;
    public float f;
    public final C680150QfK g;
    public final C680150QfK h;
    public final C680160QfL i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13383m;
    public final C692300Qyv<Boolean> n;
    public final C692300Qyv o;
    public boolean p;
    public final C680160QfL q;
    public final Lazy r;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C732360ShL> getDefaultStates() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C732330ShI> getSceneActions() {
        return this.c;
    }

    @Override // X.InterfaceC1375000lmB
    public final C692300Qyv u5() {
        return this.o;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.k.getValue(this, s[4]);
    }

    public final C732340ShJ s0() {
        return (C732340ShJ) this.d.getValue();
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.h.getValue(this, s[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InfiniGesturesApi) this.g.getValue(this, s[0])).wd1((C741260Svh) this.r.getValue());
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.g;
        KProperty<?>[] kPropertyArr = s;
        ((InfiniGesturesApi) c680150QfK.getValue(this, kPropertyArr[0])).QE0(this);
        ((InfiniGesturesApi) this.g.getValue(this, kPropertyArr[0])).NG((C741260Svh) this.r.getValue());
        t0().f9().observe(this, new AObjectS287S0100000_17(this, 98));
        GestureSupport gestureSupport = t0().r5().getData().getGestureSupport();
        if (gestureSupport != null) {
            Float scaleMinLimit = gestureSupport.getScaleMinLimit();
            if (scaleMinLimit != null) {
                this.e = scaleMinLimit.floatValue();
            }
            Float scaleMaxLimit = gestureSupport.getScaleMaxLimit();
            if (scaleMaxLimit != null) {
                this.f = scaleMaxLimit.floatValue();
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPreviewGestureUIV2Component.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPreviewGestureUIV2Component.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPreviewGestureUIV2Component.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPreviewGestureUIV2Component.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniPreviewGestureUIV2Component.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniPreviewGestureUIV2Component.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniPreviewGestureUIV2Component.class, "backgroundApi", "getBackgroundApi()Lcom/ss/android/ugc/aweme/tools/infini/canvasbg/InfiniCanvasBackgroundApi;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniPreviewGestureUIV2Component.class, "advanceApi", "getAdvanceApi()Lcom/ss/android/ugc/aweme/tools/infini/advanceeditor/InfiniAdvanceEditorApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final boolean u0(InterfaceC741680SwN interfaceC741680SwN) {
        if (!C760580Tll.LJII(interfaceC741680SwN) && !C760580Tll.LJ(interfaceC741680SwN)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC741230Sve
    public final void LLIZ(InterfaceC741680SwN pack, MotionEvent ev) {
        C0U93 c0u93LIZLLL;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!u0(pack)) {
            return;
        }
        this.n.LJFF(Boolean.FALSE);
        t0().rW(C1373070lj4.LIZIZ);
        t0().rV("PreviewTransformFocusV2", false);
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.i.getValue(this, s[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.PreviewTouch);
        }
        CreativeMonitorExperiment.LJII("zoom_photo", new ALambdaS901S0100000_17(this, 474));
        s0().setVisibility(4);
        s0().LIZ();
        setState(AFLambdaS373S0000000_17.get$arr$(175));
    }

    @Override // X.InterfaceC741230Sve
    public final void N(InterfaceC741680SwN pack, MotionEvent ev) {
        C0U93 c0u93LIZLLL;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!u0(pack)) {
            return;
        }
        setState(new ALambdaS901S0100000_17(pack, 475));
        show();
        t0().mj(C1373070lj4.LIZIZ);
        t0().rV("PreviewTransformFocusV2", true);
        C680160QfL c680160QfL = this.i;
        KProperty<?>[] kPropertyArr = s;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.PreviewTouch);
        }
        this.i.getValue(this, kPropertyArr[2]);
        ((InterfaceC730710Seg) this.j.getValue(this, kPropertyArr[3])).LJJIJLIJ();
        s0().setVisibility(0);
        InterfaceC716090RwC interfaceC716090RwC = (InterfaceC716090RwC) this.f13383m.getValue(this, kPropertyArr[6]);
        if (interfaceC716090RwC != null) {
            interfaceC716090RwC.Gu();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPreviewGestureUIV2Component(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new ALambdaS848S0100000_17(this, 593);
        this.c = AFLambdaS315S0000000_17.get$arr$(296);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 592));
        this.e = 0.25f;
        this.f = 10.0f;
        this.g = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.h = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.j = C680170QfM.LIZ(diContainer, InterfaceC730710Seg.class);
        this.k = C680170QfM.LIZ(diContainer, CreationData.class);
        this.l = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f13383m = C680170QfM.LIZIZ(diContainer, InterfaceC716090RwC.class);
        C692300Qyv<Boolean> c692300Qyv = new C692300Qyv<>(null);
        this.n = c692300Qyv;
        this.o = c692300Qyv;
        this.q = C680170QfM.LIZIZ(diContainer, C0SPH.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 594));
    }

    @Override // X.InterfaceC741230Sve
    public final void LJJIJIL(InterfaceC741680SwN pack, C741170SvY target, InfoStickerTouchLayer touchLayer, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
    }

    @Override // X.InterfaceC741230Sve
    public final void LLJJLIIIJLLLLLLLZ(InterfaceC741680SwN pack, View touchLayer, float f, float f2, float f3, float f4, boolean z) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        y(pack, touchLayer, f3, f4, 1.0f, 1.0f, 0.0f, z);
    }

    @Override // X.InterfaceC741230Sve
    public final void y(InterfaceC741680SwN pack, View touchLayer, float f, float f2, float f3, float f4, float f5, boolean z) {
        C692300Qyv c692300QyvY6;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
        if (!u0(pack)) {
            return;
        }
        C0SPH c0sph = (C0SPH) this.q.getValue(this, s[7]);
        if (c0sph != null && (c692300QyvY6 = c0sph.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.FALSE)) {
            return;
        }
        PackEditor.LIZ(pack.getEditor());
        this.n.LJFF(Boolean.TRUE);
        InterfaceC732090Sgu interfaceC732090Sgu = (InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) pack.getEditor().LJIIJ().LLJ());
        C732350ShK c732350ShKLIZIZ = s0().LIZIZ(interfaceC732090Sgu.LJFF(true), interfaceC732090Sgu.LJIL(), f, f2, f3, f4, f5);
        for (InterfaceC732090Sgu interfaceC732090Sgu2 : pack.getEditor().LJIIJ().LLJ()) {
            if (((Boolean) EnableDowngradeAlgoWhenDragImageInterval.LIZ.getValue()).booleanValue() && InfiniPackDataReviewerExtKt.LJJIJIL(pack.getData())) {
                if (z) {
                    this.p = false;
                    pack.getEditor().LJIJJ.invoke().LJ().LJJJLL(-1L);
                } else if (!this.p) {
                    this.p = true;
                    pack.getEditor().LJIJJ.invoke().LJ().LJJJLL(((Number) EnableDowngradeAlgoWhenDragImageInterval.LIZIZ.getValue()).intValue());
                }
            }
            interfaceC732090Sgu2.LJJIJL(Math.max(Math.min(c732350ShKLIZIZ.LIZJ, this.f), this.e));
            interfaceC732090Sgu2.LIZJ(c732350ShKLIZIZ.LIZ, c732350ShKLIZIZ.LIZIZ);
            GestureSupport gestureSupport = pack.getData().getGestureSupport();
            if (gestureSupport == null || gestureSupport.getRotate()) {
                interfaceC732090Sgu2.LJJIIJZLJL(c732350ShKLIZIZ.LIZLLL, null);
            }
        }
        pack.getEditor().LIZIZ();
    }
}

package com.ss.android.ugc.aweme.tools.infini.gestures;

import X.AbstractC2274651Dts;
import X.C0TWZ;
import X.C0U93;
import X.C1373070lj4;
import X.C1373290ljQ;
import X.C1373420ljd;
import X.C1G59;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C726710SVu;
import X.C732300ShF;
import X.C732330ShI;
import X.C732360ShL;
import X.C741170SvY;
import X.C741260Svh;
import X.C743500SzJ;
import X.C743860Szt;
import X.C759160TjT;
import X.C760580Tll;
import X.C768780Tyz;
import X.InterfaceC1374990lmA;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC731710SgI;
import X.InterfaceC741230Sve;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC767530Twy;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.infini.StudioLivePhotoCompileSwitch;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.template.CreateEnableGenericTemplatePinch;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.runtime.InfoStickerTouchLayer;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPreviewGestureUIComponent extends UISlotComponent<InterfaceC1374990lmA, InfiniPreviewGestureScene, C732360ShL, C732330ShI> implements InterfaceC1374990lmA, InterfaceC741230Sve, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] v;
    public final ObjectContainer a;
    public final String b;
    public final Function0<C732360ShL> c;
    public final Function0<C732330ShI> d;
    public final HashMap<InterfaceC741680SwN, C732300ShF> e;
    public final HashMap<String, C732300ShF> f;
    public final C743860Szt g;
    public float h;
    public float i;
    public boolean j;
    public final C680150QfK k;
    public final C680150QfK l;

    /* renamed from: m, reason: collision with root package name */
    public final C680160QfL f13381m;
    public final C680160QfL n;
    public final C680160QfL o;
    public final C680150QfK p;
    public final C680150QfK q;
    public final C680160QfL r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final C692300Qyv<Boolean> f13382t;
    public final C692300Qyv u;

    @Override // X.InterfaceC741230Sve
    public final void LLJJLIIIJLLLLLLLZ(InterfaceC741680SwN pack, View touchLayer, float f, float f2, float f3, float f4, boolean z) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C732360ShL> getDefaultStates() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C732330ShI> getSceneActions() {
        return this.d;
    }

    @Override // X.InterfaceC1374990lmA
    public final C692300Qyv u5() {
        return this.u;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.p.getValue(this, v[5]);
    }

    public final InfiniWindowsPreviewApi x0() {
        return (InfiniWindowsPreviewApi) this.l.getValue(this, v[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InfiniGesturesApi) this.k.getValue(this, v[0])).wd1((C741260Svh) this.s.getValue());
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.k;
        KProperty<?>[] kPropertyArr = v;
        ((InfiniGesturesApi) c680150QfK.getValue(this, kPropertyArr[0])).QE0(this);
        ((InfiniGesturesApi) this.k.getValue(this, kPropertyArr[0])).NG((C741260Svh) this.s.getValue());
        GestureSupport gestureSupport = x0().r5().getData().getGestureSupport();
        if (gestureSupport != null) {
            Float scaleMinLimit = gestureSupport.getScaleMinLimit();
            if (scaleMinLimit != null) {
                this.h = scaleMinLimit.floatValue();
            }
            Float scaleMaxLimit = gestureSupport.getScaleMaxLimit();
            if (scaleMaxLimit != null) {
                this.i = scaleMaxLimit.floatValue();
            }
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPreviewGestureUIComponent.class, "gesturesApi", "getGesturesApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniGesturesApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPreviewGestureUIComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniPreviewGestureUIComponent.class, "uiAreaManager", "getUiAreaManager()Lcom/ss/android/ugc/aweme/tools/infini/core/container/UIAreaManagerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniPreviewGestureUIComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniPreviewGestureUIComponent.class, "imageTemplateApi", "getImageTemplateApi()Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/InfiniImageTemplateApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InfiniPreviewGestureUIComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InfiniPreviewGestureUIComponent.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InfiniPreviewGestureUIComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl8);
        v = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public final boolean A0(InterfaceC741680SwN interfaceC741680SwN) {
        if (InfiniPackDataReviewerExtKt.LJJIJ(interfaceC741680SwN.getData())) {
            if (CreationReviewerExtKt.e(getCreationData()) || z0(interfaceC741680SwN)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean z0(InterfaceC741680SwN interfaceC741680SwN) {
        if (!C0TWZ.LIZJ(getCreationData().getLivePhotoModel()) && !InfiniPackDataReviewerExtKt.LJJJJLL(interfaceC741680SwN.getData())) {
            return false;
        }
        return true;
    }

    public final boolean B0(InterfaceC741680SwN interfaceC741680SwN) {
        Boolean boolValueOf;
        SlideGenericTemplateModel slideGenericTemplateModel;
        if (A0(interfaceC741680SwN) && !CreateEnableGenericTemplatePinch.LIZ()) {
            return false;
        }
        CreationData creationData = interfaceC741680SwN.getCreationData();
        Boolean multi_template = null;
        if (creationData != null) {
            boolValueOf = Boolean.valueOf(CreationReviewerExtKt.h(creationData));
        } else {
            boolValueOf = null;
        }
        if (C759160TjT.LIZLLL(boolValueOf)) {
            return false;
        }
        if (C760580Tll.LJII(interfaceC741680SwN)) {
            InfiniEditEffectData editPageEffectData = interfaceC741680SwN.getData().getEditPageEffectData();
            if (editPageEffectData != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null) {
                multi_template = slideGenericTemplateModel.getMulti_template();
            }
            if (C759160TjT.LIZLLL(multi_template)) {
                return false;
            }
        }
        if (C760580Tll.LJ(interfaceC741680SwN) && !InfiniPackDataReviewerExtKt.LJJIJ(interfaceC741680SwN.getData())) {
            return false;
        }
        if (InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwN.getData()) && !StudioLivePhotoCompileSwitch.LIZ().getSupportPinch()) {
            return false;
        }
        return true;
    }

    public static C732300ShF t0(C743860Szt c743860Szt, ClipTransformDecoration clipTransformDecoration) {
        float width = c743860Szt.getWidth();
        float height = c743860Szt.getHeight();
        float transX = (clipTransformDecoration.getTransX() - 0.5f) * width;
        float transY = (clipTransformDecoration.getTransY() - 0.5f) * height;
        return new C732300ShF(new RectF(transX + 0.0f, 0.0f + transY, transX + width, transY + height), clipTransformDecoration.getRotation(), TuplesKt.to(Float.valueOf(width), Float.valueOf(height)));
    }

    @Override // X.InterfaceC741230Sve
    public final void N(InterfaceC741680SwN pack, MotionEvent ev) {
        C0U93 c0u93LIZLLL;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!B0(pack)) {
            return;
        }
        setState(new ALambdaS901S0100000_17(pack, 473));
        show();
        x0().mj(C1373070lj4.LIZIZ);
        x0().rV("PreviewTransformFocus", true);
        C680160QfL c680160QfL = this.o;
        KProperty<?>[] kPropertyArr = v;
        InterfaceC731710SgI interfaceC731710SgI = (InterfaceC731710SgI) c680160QfL.getValue(this, kPropertyArr[4]);
        if (interfaceC731710SgI != null) {
            interfaceC731710SgI.HF0(null, true);
        }
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) this.f13381m.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373290ljQ.LIZ, UIAreaManagerReason.PreviewTouch);
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.n.getValue(this, kPropertyArr[3]);
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.LJJIJLIJ();
        }
    }

    public final C732300ShF u0(InterfaceC741680SwN interfaceC741680SwN, View view) {
        C732300ShF c732300ShF = this.e.get(interfaceC741680SwN);
        if (c732300ShF == null) {
            ClipTransformDecoration clipTransformDecorationLJIL = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ().LJIL();
            float width = view.getWidth();
            float height = view.getHeight();
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            rectF.offset(clipTransformDecorationLJIL.getTransX() * width, clipTransformDecorationLJIL.getTransY() * height);
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("generateBorderData: ");
            sb.append(rectF);
            C1G59.LIZJ(infiniFramework, StringBuilderCache.release(sb));
            c732300ShF = new C732300ShF(rectF, clipTransformDecorationLJIL.getRotation(), TuplesKt.to(Float.valueOf(width), Float.valueOf(height)));
        }
        this.e.put(interfaceC741680SwN, c732300ShF);
        return c732300ShF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniPreviewGestureUIComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "InfiniPreviewGestureUIComponent";
        this.c = new ALambdaS848S0100000_17(this, 590);
        this.d = AFLambdaS315S0000000_17.get$arr$(295);
        this.e = new HashMap<>();
        this.f = new HashMap<>();
        int i = C743860Szt.C;
        this.g = C743500SzJ.LIZ(C2274291DtI.LJ(this), 0, 0, 0.0f, -1, 0.0f, null);
        this.h = 0.25f;
        this.i = 10.0f;
        this.k = C680170QfM.LIZ(diContainer, InfiniGesturesApi.class);
        this.l = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f13381m = C680170QfM.LIZIZ(diContainer, InterfaceC767530Twy.class);
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.o = C680170QfM.LIZIZ(diContainer, InterfaceC731710SgI.class);
        this.p = C680170QfM.LIZ(diContainer, CreationData.class);
        this.q = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.r = C680170QfM.LIZIZ(diContainer, EditStickerAdaptApi.class);
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 591));
        C692300Qyv<Boolean> c692300Qyv = new C692300Qyv<>(null);
        this.f13382t = c692300Qyv;
        this.u = c692300Qyv;
    }

    @Override // X.InterfaceC741230Sve
    public final void LLIZ(InterfaceC741680SwN pack, MotionEvent ev) {
        C0U93 c0u93LIZLLL;
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!B0(pack)) {
            return;
        }
        x0().rW(C1373070lj4.LIZIZ);
        x0().rV("PreviewTransformFocus", false);
        C680160QfL c680160QfL = this.f13381m;
        KProperty<?>[] kPropertyArr = v;
        InterfaceC767530Twy interfaceC767530Twy = (InterfaceC767530Twy) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC767530Twy != null && (c0u93LIZLLL = C768780Tyz.LIZLLL(interfaceC767530Twy)) != null) {
            c0u93LIZLLL.LJFF(C1373420ljd.LIZ, UIAreaManagerReason.PreviewTouch);
        }
        InterfaceC731710SgI interfaceC731710SgI = (InterfaceC731710SgI) this.o.getValue(this, kPropertyArr[4]);
        if (interfaceC731710SgI != null) {
            interfaceC731710SgI.HF0(null, false);
        }
        InterfaceC741680SwN interfaceC741680SwNR5 = x0().r5();
        if (!CreateEnableGenericTemplatePinch.LIZ() || !A0(interfaceC741680SwNR5) || !InfiniPackDataReviewerExtKt.LJJIJIIJIL(interfaceC741680SwNR5.getData())) {
            CreativeMonitorExperiment.LJII("zoom_photo", new ALambdaS490S0200000_17(interfaceC741680SwNR5, this, 301));
        }
        this.g.LIZIZ();
        setState(AFLambdaS373S0000000_17.get$arr$(174));
    }

    public final PointF s0(C732300ShF c732300ShF, float f, float f2, boolean z) {
        Boolean boolValueOf;
        int iLJII;
        PointF pointF;
        PointF[] pointFArr = new PointF[4];
        boolean z2 = false;
        int i = 0;
        do {
            pointFArr[i] = new PointF();
            i++;
        } while (i < 4);
        PointF pointF2 = pointFArr[0];
        RectF rectF = c732300ShF.LIZ;
        pointF2.set(rectF.left, rectF.top);
        PointF pointF3 = pointFArr[1];
        RectF rectF2 = c732300ShF.LIZ;
        pointF3.set(rectF2.right, rectF2.top);
        PointF pointF4 = pointFArr[2];
        RectF rectF3 = c732300ShF.LIZ;
        pointF4.set(rectF3.right, rectF3.bottom);
        PointF pointF5 = pointFArr[3];
        RectF rectF4 = c732300ShF.LIZ;
        pointF5.set(rectF4.left, rectF4.bottom);
        int i2 = 0;
        do {
            C726710SVu.LIZ(c732300ShF.LIZ.centerX(), c732300ShF.LIZ.centerY(), (float) Math.toRadians(c732300ShF.LIZIZ), pointFArr[i2]);
            i2++;
        } while (i2 < 4);
        InterfaceC731710SgI interfaceC731710SgI = (InterfaceC731710SgI) this.o.getValue(this, v[4]);
        if (interfaceC731710SgI != null) {
            boolValueOf = Boolean.valueOf(interfaceC731710SgI.U());
        } else {
            boolValueOf = null;
        }
        if (!(!C759160TjT.LIZLLL(boolValueOf)) && !z) {
            iLJII = -1;
        } else {
            iLJII = this.g.LJII(pointFArr, false, false, !CreationReviewerExtKt.LLLZ(getCreationData()));
        }
        float fFloatValue = c732300ShF.LIZJ.getFirst().floatValue() * f;
        float fFloatValue2 = c732300ShF.LIZJ.getSecond().floatValue() * f2;
        if (3 == iLJII) {
            int i3 = 0;
            do {
                PointF pointF6 = pointFArr[i3];
                pointF6.x += fFloatValue;
                pointF6.y += fFloatValue2;
                i3++;
            } while (i3 < 4);
            pointF = this.g.LJIIJ(pointFArr, fFloatValue, fFloatValue2, false);
            z2 = true;
        } else {
            pointF = new PointF(fFloatValue, fFloatValue2);
        }
        c732300ShF.LIZ.offset(pointF.x, pointF.y);
        if (z2) {
            return new PointF(pointF.x / c732300ShF.LIZJ.getFirst().floatValue(), pointF.y / c732300ShF.LIZJ.getSecond().floatValue());
        }
        return new PointF(f, f2);
    }

    @Override // X.InterfaceC741230Sve
    public final void LJJIJIL(InterfaceC741680SwN pack, C741170SvY target, InfoStickerTouchLayer touchLayer, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(touchLayer, "touchLayer");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0215 A[PHI: r8
      0x0215: PHI (r8v23 X.0ShF) = (r8v22 X.0ShF), (r8v35 X.0ShF) binds: [B:80:0x01d5, B:84:0x0213] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC741230Sve
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(X.InterfaceC741680SwN r26, android.view.View r27, float r28, float r29, float r30, float r31, float r32, boolean r33) {
        /*
            Method dump skipped, instructions count: 1156
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.gestures.InfiniPreviewGestureUIComponent.y(X.0SwN, android.view.View, float, float, float, float, float, boolean):void");
    }
}

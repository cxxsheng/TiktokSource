package com.ss.android.ugc.aweme.tools.infini.core.window;

import X.AbstractC767230TwU;
import X.C1395270mIs;
import X.C2276561Dwx;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C706840RhH;
import X.C760850TmC;
import X.C761740Tnd;
import X.C761840Tnn;
import X.C767130TwK;
import X.C767180TwP;
import X.C767190TwQ;
import X.InterfaceC680210QfQ;
import X.InterfaceC704170Rcy;
import X.InterfaceC741680SwN;
import Y.AConsumerS105S0100000_18;
import Y.AFunctionS451S0100000_18;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.infini.utils.RatioUtils;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackFrameMode;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.infini.aienhance.view.SwipeAnimationImageView;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniScenario;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.performance.ProgressPerformanceMonitor;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S1311000_18;
import kotlin.jvm.internal.ALambdaS36S1100100_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS69S0201000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class InfiniWindow extends AbstractC767230TwU implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] E;
    public C767130TwK A;
    public C767190TwQ B;
    public final CompositeDisposable C;
    public InterfaceC741680SwN D;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f13227m;
    public final List<InterfaceC741680SwN> n;
    public Context o;
    public SurfaceView p;
    public TextureView q;
    public View r;
    public InfiniWindowNativeFrameView s;

    /* renamed from: t, reason: collision with root package name */
    public InfiniSurfaceCompanionView f13228t;
    public C767180TwP u;
    public Integer v;
    public final C680160QfL w;
    public final C680150QfK x;
    public final C680150QfK y;
    public final C680160QfL z;

    @Override // X.AbstractC767230TwU
    public final SurfaceView LIZIZ() {
        return this.p;
    }

    @Override // X.AbstractC767230TwU
    public final TextureView LIZJ() {
        return this.q;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f13227m;
    }

    @Override // X.AbstractC767230TwU
    public final void LJ() {
        InfiniSurfaceCompanionView infiniSurfaceCompanionView = this.f13228t;
        if (infiniSurfaceCompanionView != null) {
            infiniSurfaceCompanionView.LIZIZ();
        }
    }

    @Override // X.AbstractC767230TwU
    public final void LJIIIIZZ() {
        InfiniSurfaceCompanionView infiniSurfaceCompanionView = this.f13228t;
        if (infiniSurfaceCompanionView != null) {
            infiniSurfaceCompanionView.LJFF();
        }
    }

    @Override // X.AbstractC767230TwU
    public final SwipeAnimationImageView LIZ() {
        InfiniSurfaceCompanionView infiniSurfaceCompanionView = this.f13228t;
        if (infiniSurfaceCompanionView != null) {
            return infiniSurfaceCompanionView.getAiEnhanceAnimView();
        }
        return null;
    }

    @Override // X.AbstractC767230TwU
    public final void LJIIL() {
        Integer num = this.v;
        if (num != null) {
            LJJII(num.intValue(), "refreshPreview");
        }
    }

    public final CreationData LJIILL() {
        return (CreationData) this.x.getValue(this, E[1]);
    }

    public final ProgressPerformanceMonitor LJIILLIIL() {
        return (ProgressPerformanceMonitor) this.w.getValue(this, E[0]);
    }

    public final InterfaceC704170Rcy LJIIZILJ() {
        return (InterfaceC704170Rcy) this.z.getValue(this, E[3]);
    }

    public final InfiniScenario LJIJ() {
        return (InfiniScenario) this.y.getValue(this, E[2]);
    }

    @Override // X.AbstractC767230TwU
    public final void LJIIIZ() {
        InfiniSurfaceCompanionView infiniSurfaceCompanionView = this.f13228t;
        if (infiniSurfaceCompanionView != null) {
            infiniSurfaceCompanionView.LJI();
        }
        LJJII(this.e + this.g, "onUnActive");
    }

    @Override // X.AbstractC767230TwU
    public final void LJI() {
        SurfaceView surfaceView;
        SurfaceView surfaceView2;
        if (!C706840RhH.LIZ(LJIIZILJ(), LJIILL())) {
            Lazy lazy = SCreationConfig.LIZ;
            if (SCreationConfig.LJ() && ((surfaceView = this.p) == null || surfaceView.getId() != R.id.zkf)) {
                View view = this.a;
                if (view != null) {
                    surfaceView2 = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zkf);
                } else {
                    surfaceView2 = null;
                }
                this.p = surfaceView2;
            }
        }
        InfiniSurfaceCompanionView infiniSurfaceCompanionView = this.f13228t;
        if (infiniSurfaceCompanionView != null) {
            infiniSurfaceCompanionView.LJ();
        }
    }

    public final void LJIJJLI() {
        C767180TwP c767180TwP;
        InfiniWindowNativeFrameView infiniWindowNativeFrameView = this.s;
        if (infiniWindowNativeFrameView != null) {
            if (this.B != null && (c767180TwP = this.u) != null) {
                Intrinsics.checkNotNull(c767180TwP);
                C767190TwQ c767190TwQ = this.B;
                Intrinsics.checkNotNull(c767190TwQ);
                infiniWindowNativeFrameView.setOffsetInfo(c767180TwP.LIZ(c767190TwQ));
            } else {
                infiniWindowNativeFrameView.setOffsetInfo(null);
            }
            infiniWindowNativeFrameView.invalidate();
        }
    }

    public final void LJJIFFI() {
        int iHashCode;
        this.D = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window[");
        sb.append(this.d);
        sb.append("]: surface:");
        SurfaceView surfaceView = this.p;
        if (surfaceView != null) {
            iHashCode = surfaceView.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" surfaceDestroyed");
        StringBuilderCache.release(sb);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniWindow.class, "progressPerformanceMonitor", "getProgressPerformanceMonitor()Lcom/ss/android/ugc/tools/performance/ProgressPerformanceMonitor;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniWindow.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniWindow.class, "scenario", "getScenario()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniScenario;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniWindow.class, "resumeSurfaceApiComponent", "getResumeSurfaceApiComponent()Lcom/bytedance/ui_component/ReuseSurfaceApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        E = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.AbstractC767230TwU
    public final void LJIIJ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        LJIILJJIL(pack, "fastPreview", false, null, this.n.indexOf(pack));
    }

    @Override // X.AbstractC767230TwU
    public final void LJFF(int i) {
        this.v = Integer.valueOf(i);
        InfiniSurfaceCompanionView infiniSurfaceCompanionView = this.f13228t;
        if (infiniSurfaceCompanionView != null) {
            infiniSurfaceCompanionView.LIZJ(i);
        }
        if (i >= 0 && i < this.n.size() && !this.i && !this.h) {
            LJJII(i, "onBindData");
        }
    }

    @Override // X.AbstractC767230TwU
    public final void LJII(int i) {
        InfiniWindowNativeFrameView infiniWindowNativeFrameView = this.s;
        if (infiniWindowNativeFrameView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.d);
            sb.append(',');
            sb.append(i);
            String position = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(position, "position");
            infiniWindowNativeFrameView.d = position;
        }
    }

    public final void LJIJI(boolean z) {
        if (!z) {
            if (!this.C.isDisposed()) {
                this.C.dispose();
            }
            InfiniSurfaceCompanionView infiniSurfaceCompanionView = this.f13228t;
            if (infiniSurfaceCompanionView != null) {
                infiniSurfaceCompanionView.LIZLLL();
            }
        }
        InterfaceC704170Rcy interfaceC704170RcyLJIIZILJ = LJIIZILJ();
        if (interfaceC704170RcyLJIIZILJ != null) {
            interfaceC704170RcyLJIIZILJ.qJ0(this.A);
        }
    }

    public final void LJIJJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (EditorPerfOptSwitch.LIZ().getEditInfiniFakeFrameRemoveOpt()) {
            ThreadExtensionKt.LJFF(new ALambdaS36S1100100_18(this, from, jElapsedRealtime, 0));
        } else {
            C1395270mIs.LIZLLL(0L, new ALambdaS36S1100100_18(this, from, jElapsedRealtime, 1));
        }
    }

    public final void LJIL(C767190TwQ c767190TwQ) {
        int iHashCode;
        this.B = c767190TwQ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window[");
        sb.append(this.d);
        sb.append("]: surface:");
        SurfaceView surfaceView = this.p;
        if (surfaceView != null) {
            iHashCode = surfaceView.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" update expectScaleParams");
        StringBuilderCache.release(sb);
    }

    public final void LJJI(C761840Tnn c761840Tnn) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window[");
        sb.append(this.d);
        sb.append("]: surface:");
        SurfaceView surfaceView = this.p;
        if (surfaceView != null) {
            iHashCode = surfaceView.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" surfaceCreated");
        StringBuilderCache.release(sb);
        ProgressPerformanceMonitor progressPerformanceMonitorLJIILLIIL = LJIILLIIL();
        if (progressPerformanceMonitorLJIILLIIL != null) {
            C761740Tnd.LIZ(progressPerformanceMonitorLJIILLIIL, c761840Tnn);
        }
    }

    @Override // X.AbstractC767230TwU
    public final void LJIIJJI(InterfaceC741680SwN pack, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        LJIILJJIL(pack, "previewQuickly", true, function0, this.n.indexOf(pack));
    }

    public final void LJJII(int i, String str) {
        if (i >= 0 && i < this.n.size()) {
            LJIILJJIL(this.n.get(i), str, false, null, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniWindow(ObjectContainer diContainer, List<? extends InterfaceC741680SwN> packs) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(packs, "packs");
        this.f13227m = diContainer;
        this.n = packs;
        this.w = C680170QfM.LIZIZ(diContainer, ProgressPerformanceMonitor.class);
        this.x = C680170QfM.LIZ(diContainer, CreationData.class);
        this.y = C680170QfM.LIZ(diContainer, InfiniScenario.class);
        this.z = C680170QfM.LIZIZ(diContainer, InterfaceC704170Rcy.class);
        this.C = new CompositeDisposable();
    }

    public final void LJJ(int i, int i2) {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window[");
        sb.append(this.d);
        sb.append("]: surface:");
        SurfaceView surfaceView = this.p;
        if (surfaceView != null) {
            iHashCode = surfaceView.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" surfaceChanged width ");
        sb.append(i);
        sb.append(" , height ");
        sb.append(i2);
        StringBuilderCache.release(sb);
    }

    public final void LJIILIIL(InterfaceC741680SwN interfaceC741680SwN, Bitmap bitmap, Function0 function0) {
        InfiniPackFrameMode frameMode;
        boolean zIs9to16;
        InfiniPackData data;
        C767180TwP c767180TwP;
        if (LIZLLL(interfaceC741680SwN)) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        InfiniWindowNativeFrameView infiniWindowNativeFrameView = this.s;
        if (infiniWindowNativeFrameView != null) {
            boolean z = false;
            infiniWindowNativeFrameView.setVisibility(0);
            if (LJIJ() == InfiniScenario.EDIT_COMMON && CreationReviewerExtKt.LLLZ(LJIILL())) {
                PreviewRenderInfo previewInfo = interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo();
                zIs9to16 = RatioUtils.INSTANCE.is9to16(previewInfo.getCanvasWidthOnSurface(), previewInfo.getCanvasHeightOnSurface());
            } else {
                InterfaceC741680SwN interfaceC741680SwN2 = this.k;
                if (interfaceC741680SwN2 != null && (data = interfaceC741680SwN2.getData()) != null) {
                    frameMode = data.getFrameMode();
                } else {
                    frameMode = null;
                }
                if (frameMode == InfiniPackFrameMode.FIT_HEIGHT) {
                    zIs9to16 = true;
                } else {
                    zIs9to16 = false;
                }
            }
            if (LJIILL().getEditDuetModel().isDuet()) {
                if (bitmap.getWidth() / bitmap.getHeight() == 0.5625f) {
                    z = true;
                }
                zIs9to16 = z;
            }
            if (this.B != null && (c767180TwP = this.u) != null) {
                Intrinsics.checkNotNull(c767180TwP);
                C767190TwQ c767190TwQ = this.B;
                Intrinsics.checkNotNull(c767190TwQ);
                infiniWindowNativeFrameView.setOffsetInfo(c767180TwP.LIZ(c767190TwQ));
            } else {
                infiniWindowNativeFrameView.setOffsetInfo(null);
            }
            infiniWindowNativeFrameView.LIZ(bitmap, Boolean.valueOf(zIs9to16));
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LJIILJJIL(InterfaceC741680SwN interfaceC741680SwN, String str, boolean z, Function0<Unit> function0, int i) {
        Pair<Integer, Integer> pairLIZJ;
        if (this.s == null) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (interfaceC741680SwN.getMode() == InfiniPackMode.NONE) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Context context = null;
        boolean z2 = true;
        if (LIZLLL(interfaceC741680SwN)) {
            InfiniWindowNativeFrameView infiniWindowNativeFrameView = this.s;
            if (infiniWindowNativeFrameView != null) {
                infiniWindowNativeFrameView.setVisibility(8);
            }
            InfiniWindowNativeFrameView infiniWindowNativeFrameView2 = this.s;
            if (infiniWindowNativeFrameView2 != null) {
                infiniWindowNativeFrameView2.c = true;
                Bitmap bitmap = infiniWindowNativeFrameView2.a;
                if (bitmap != null) {
                    Intrinsics.checkNotNull(bitmap);
                    bitmap.recycle();
                    infiniWindowNativeFrameView2.a = null;
                }
                infiniWindowNativeFrameView2.invalidate();
            }
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.D, interfaceC741680SwN)) {
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (!this.h && !this.i) {
            InfiniWindowNativeFrameView infiniWindowNativeFrameView3 = this.s;
            Intrinsics.checkNotNull(infiniWindowNativeFrameView3);
            Bitmap bitmap2 = infiniWindowNativeFrameView3.a;
            if (bitmap2 != null) {
                Intrinsics.checkNotNull(bitmap2);
                if (!bitmap2.isRecycled()) {
                    InfiniWindowNativeFrameView infiniWindowNativeFrameView4 = this.s;
                    Intrinsics.checkNotNull(infiniWindowNativeFrameView4);
                    infiniWindowNativeFrameView4.setVisibility(0);
                }
            }
            InfiniWindowNativeFrameView infiniWindowNativeFrameView5 = this.s;
            Intrinsics.checkNotNull(infiniWindowNativeFrameView5);
            infiniWindowNativeFrameView5.c = true;
            Bitmap bitmap3 = infiniWindowNativeFrameView5.a;
            if (bitmap3 != null) {
                Intrinsics.checkNotNull(bitmap3);
                bitmap3.recycle();
                infiniWindowNativeFrameView5.a = null;
            }
            infiniWindowNativeFrameView5.invalidate();
        }
        this.D = interfaceC741680SwN;
        if (z) {
            C760850TmC c760850TmC = C760850TmC.LIZIZ;
            Context context2 = this.o;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            PreviewFrameConfig.TaskFrom taskFrom = PreviewFrameConfig.TaskFrom.INFINI_WINDOW_DISPLAY_QUICKLY;
            if (LJIJ() != InfiniScenario.EDIT_COMMON || !CreationReviewerExtKt.LLLZ(LJIILL())) {
                z2 = false;
            }
            Pair surfaceSize = C2276561Dwx.LIZJ(z2);
            c760850TmC.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(taskFrom, "taskFrom");
            Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
            BaseInfiniPreviewBmpHelper baseInfiniPreviewBmpHelper = c760850TmC.LIZ;
            baseInfiniPreviewBmpHelper.getClass();
            Observable<R> observableFlatMap = interfaceC741680SwN.getEditor().LJIIJ().LLIIII(context, new PreviewFrameConfig(1.0f, 4, i, surfaceSize, taskFrom, true)).flatMap(new AFunctionS451S0100000_18(new ALambdaS69S0201000_18(baseInfiniPreviewBmpHelper, i, interfaceC741680SwN, 6), 14));
            Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
            this.C.add(observableFlatMap.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS2S1311000_18(this, (InfiniWindow) interfaceC741680SwN, (InterfaceC741680SwN) function0, (Function0<Unit>) str, (String) z, (boolean) i, 1), 49), new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, (InfiniWindow) function0, (Function0<Unit>) 193), 49)));
            return;
        }
        if (CreationReviewerExtKt.LLLZ(LJIILL())) {
            PreviewRenderInfo previewInfo = interfaceC741680SwN.getEditor().LJIIJ().LJJIII().getPreviewInfo();
            if (Intrinsics.areEqual(previewInfo.getStyle(), "NoteStructUpdateStrategy")) {
                pairLIZJ = TuplesKt.to(Integer.valueOf(previewInfo.getCanvasWidthOnSurface()), Integer.valueOf(previewInfo.getCanvasHeightOnSurface()));
            } else {
                if (LJIJ() != InfiniScenario.EDIT_COMMON || !CreationReviewerExtKt.LLLZ(LJIILL())) {
                    z2 = false;
                }
                pairLIZJ = C2276561Dwx.LIZJ(z2);
            }
        } else {
            if (LJIJ() != InfiniScenario.EDIT_COMMON || !CreationReviewerExtKt.LLLZ(LJIILL())) {
                z2 = false;
            }
            pairLIZJ = C2276561Dwx.LIZJ(z2);
        }
        C760850TmC c760850TmC2 = C760850TmC.LIZIZ;
        Context context3 = this.o;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        this.C.add(c760850TmC2.LIZ(i, context3, interfaceC741680SwN, PreviewFrameConfig.TaskFrom.INFINI_WINDOW_DISPLAY, pairLIZJ).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS2S1311000_18(this, (InfiniWindow) interfaceC741680SwN, (InterfaceC741680SwN) function0, (Function0<Unit>) str, (String) z, (boolean) i, 2), 49), new AConsumerS105S0100000_18((Function1) new ALambdaS491S0200000_18(this, (InfiniWindow) function0, (Function0<Unit>) 194), 49)));
    }
}

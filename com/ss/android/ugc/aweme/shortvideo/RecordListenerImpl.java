package com.ss.android.ugc.aweme.shortvideo;

import X.C0R00;
import X.C0R0T;
import X.C0R1G;
import X.C0R50;
import X.C0R9Z;
import X.C0RBW;
import X.C688400Qsd;
import X.C701330RWe;
import X.InterfaceC2384731IGu;
import X.InterfaceC419010GOi;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class RecordListenerImpl implements InterfaceC2384731IGu {
    public final ObjectContainer a;
    public final C0R00 b;
    public final ShortVideoContext c;
    public final Function0<InterfaceC692890Qzs> d;
    public final InterfaceC687550QrG e;
    public final Function1<View, Unit> f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public Function0<Unit> j;
    public boolean k;
    public final Lazy l;

    @Override // X.InterfaceC2384731IGu
    public final void LJ() {
        LJI(false);
    }

    @Override // X.InterfaceC2384731IGu
    public final void LIZIZ() {
        CreativeMonitorExperiment.LJII("tool_performance_press_record_button", new ALambdaS900S0100000_16(this, 408));
    }

    public final C0R9Z LJIIIZ() {
        return (C0R9Z) this.g.getValue();
    }

    @Override // X.InterfaceC2384731IGu
    public final void LIZJ() {
        LJIIIZ().getClass();
        CreativeMonitorExperiment.LJII("tool_performance_press_record_button", AFLambdaS367S0000000_13.get$arr$(196));
    }

    @Override // X.InterfaceC2384731IGu
    public final void LIZLLL() {
        LJIIIZ().getClass();
        this.b.setCurrentScaleMode(0);
        this.e.cameraScaleEnd();
    }

    @Override // X.InterfaceC2384731IGu
    public final void shotScreen() {
        if (((C688400Qsd) this.h.getValue()).LIZ(this.b)) {
            return;
        }
        LJIIIZ().getClass();
        this.f.invoke(this.b);
    }

    @Override // X.InterfaceC2384731IGu
    public final void onRecordStart() {
        if (this.b.LJIIIZ()) {
            return;
        }
        this.b.setIsRecording(true);
        RuntimeBehaviorManager.LIZ.getClass();
        if (RuntimeBehaviorManager.LIZJ) {
            RuntimeBehaviorManager.LIZJ = false;
            RuntimeBehaviorManager.LJII("record_start");
        }
        CameraVBoost.LIZ();
        if (((C688400Qsd) this.h.getValue()).LIZ(this.b)) {
            return;
        }
        ((C0R1G) this.i.getValue()).onRecordStart();
        this.k = true;
        this.d.invoke().hJ();
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJIIIIZZ(int i) {
        LJIIIZ().LJIIIIZZ(i);
    }

    @Override // X.InterfaceC2384731IGu
    public final boolean LJII(int i) {
        if (((C0R1G) this.i.getValue()).LJII(i)) {
            return true;
        }
        LJIIIZ().getClass();
        return false;
    }

    @Override // X.InterfaceC2384731IGu
    public final void LIZ(int i) {
        if (C701330RWe.LJJJJ(this.c) && !C701330RWe.LJJLI(this.c)) {
            return;
        }
        this.d.invoke().E20(new C0R0T(i, null, 30));
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJFF(float f) {
        LJIIIZ().getClass();
        this.b.setHasBeenMoveScaled(true);
        Object objLJII = ((C0R1G) this.i.getValue()).a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RBW c0rbw = (C0RBW) ((InterfaceC419010GOi) objLJII).B41(C0RBW.class);
        if (c0rbw != null && c0rbw.vL()) {
            return;
        }
        this.e.wR0(f, ((Number) this.l.getValue()).floatValue());
    }

    @Override // X.InterfaceC2384731IGu
    public final void LJI(boolean z) {
        if (!this.b.LJIIIZ()) {
            return;
        }
        this.b.setIsRecording(false);
        C0R50 c0r50 = new C0R50("record end");
        Object objLJII = ((C0R1G) this.i.getValue()).a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RBW c0rbw = (C0RBW) ((InterfaceC419010GOi) objLJII).B41(C0RBW.class);
        if (z && c0rbw != null && c0rbw.OW()) {
            return;
        }
        if (this.b.LJII() && !z) {
            AVPerformance.a.start("av_video_edit_first_frame", "quickRecordToEditStart");
            this.d.invoke().NT0().LIZIZ();
            c0r50.LIZ = 5;
            this.d.invoke().a81(c0r50);
            this.b.setVisibility(8);
            Function0<Unit> function0 = this.j;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        this.d.invoke().a81(c0r50);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecordListenerImpl(ObjectContainer diContainer, C0R00 recordLayout, ShortVideoContext shortVideoContext, Function0<? extends InterfaceC692890Qzs> recordControlApi, InterfaceC687550QrG cameraApi, Function1<? super View, Unit> takePhotoListener) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(recordLayout, "recordLayout");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(recordControlApi, "recordControlApi");
        Intrinsics.checkNotNullParameter(cameraApi, "cameraApi");
        Intrinsics.checkNotNullParameter(takePhotoListener, "takePhotoListener");
        this.a = diContainer;
        this.b = recordLayout;
        this.c = shortVideoContext;
        this.d = recordControlApi;
        this.e = cameraApi;
        this.f = takePhotoListener;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 427));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 429));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 426));
        this.l = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS847S0100000_16(this, 428));
    }
}

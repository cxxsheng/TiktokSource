package com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine;

import X.C0R45;
import X.C0R48;
import X.C0R4D;
import X.C0R4I;
import X.C0R4L;
import X.C0R4M;
import X.C0R4O;
import X.C0R4S;
import X.C0R4U;
import X.C0R4W;
import X.C0R50;
import X.C0R56;
import X.C0R5U;
import X.C0RE4;
import X.C1339120kqJ;
import X.C1G59;
import X.C680160QfL;
import X.C680170QfM;
import X.C685670QoE;
import X.C694010R4a;
import X.C694030R4c;
import X.C694040R4d;
import X.C694230R4w;
import X.InterfaceC419010GOi;
import X.InterfaceC688730QtA;
import X.InterfaceC690230Qva;
import X.InterfaceC690730QwO;
import X.InterfaceC691210QxA;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.VideoJumper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class QuickRecordFlowMachine extends VideoRecordFlowMachine {
    public static final /* synthetic */ KProperty<Object>[] x;

    /* renamed from: t, reason: collision with root package name */
    public final C680160QfL f12477t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;

    @Override // X.C0R46
    public final void LJII() {
        super.LJII();
        this.a.LIZIZ = C0R48.LIZ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(QuickRecordFlowMachine.class, "lifecycleOwner", "getLifecycleOwner()Landroidx/lifecycle/LifecycleOwner;", 0);
        Reflection.property1(propertyReference1Impl);
        x = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0R46, X.C0R44
    public final void onExit() {
        super.onExit();
        if (this.a.LIZLLL && ((Boolean) LJFF().y1.getValue()).booleanValue()) {
            C0R4I.LIZIZ = true;
            ((RecordService) this.w.getValue()).LIZLLL(C694230R4w.LIZ(new ALambdaS900S0100000_16(this, 484)));
        }
    }

    @Override // X.C0R46
    public final C0R4D LJIIIZ(C0R4S event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return C0R48.LIZ;
    }

    @Override // X.C0R46
    public final C0R4D LJIILIIL(C0R4U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return C0R48.LIZ;
    }

    @Override // X.C0R46
    public final C0R4D LJIIJJI(C694010R4a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.a.LIZIZ, C0R4M.LIZ)) {
            LJJ(new C0R50("record end"));
            return C0R4L.LIZ;
        }
        return null;
    }

    @Override // X.C0R46
    public final C0R4D LJIILL(C694040R4d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.a.LIZIZ, C0R48.LIZ)) {
            LJIJI(event, new C0R56(LIZLLL().getSpeed()));
            return C0R4M.LIZ;
        }
        return null;
    }

    public final void LJJ(C0R50 c0r50) {
        C0R4O c0r4oWt;
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, "QuickRecordFlowMachine", "readyToFinishRecord");
        AVPerformance.a.start("av_video_edit_first_frame", "quickRecordToEditStart");
        LJFF().U.LIZIZ();
        c0r50.LIZ = 5;
        LJIJJ(c0r50);
        InterfaceC690730QwO interfaceC690730QwOLJ = LJ();
        if (interfaceC690730QwOLJ != null && (c0r4oWt = interfaceC690730QwOLJ.Wt()) != null) {
            c0r4oWt.LIZ();
        }
    }

    @Override // X.C0R46
    public final C0R4D LJIIJ(C0R4W event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(this.a.LIZIZ, C0R48.LIZ)) {
            C0R56 c0r56 = new C0R56(LIZLLL().getSpeed());
            event.getClass();
            c0r56.LIZIZ = C0R4W.LIZIZ;
            Bundle bundle = c0r56.LIZLLL;
            bundle.putString("record_location", "count_down_panel");
            bundle.putInt("count_down_type", C0R4W.LIZIZ);
            bundle.putString("count_down_by_hand", ProfileManager.VERSION);
            LJIJI(event, c0r56);
            return C0R4M.LIZ;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0R46
    public final C0R4D LJIILJJIL(C694030R4c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (((Boolean) LJFF().y1.getValue()).booleanValue()) {
            this.a.LIZIZ = C0R4M.LIZ;
        }
        C0R4D c0r4d = this.a.LIZIZ;
        if (c0r4d instanceof C0R48) {
            LJIJI(event, new C0R56(LIZLLL().getSpeed()));
            return C0R4M.LIZ;
        }
        if (c0r4d instanceof C0R4M) {
            LJJ(new C0R50("record end"));
            return C0R4L.LIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine.VideoRecordFlowMachine
    public final void LJIJJ(C0R50 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ShortVideoContext shortVideoContextLJI = LJI();
        if (shortVideoContextLJI == null) {
            ((RecordService) this.q.getValue()).LIZLLL(C694230R4w.LIZ(new ALambdaS489S0200000_16(event, this, 191)));
            return;
        }
        C0RE4.LJJI(shortVideoContextLJI);
        AwemeRecordControlComponent awemeRecordControlComponentLJFF = LJFF();
        awemeRecordControlComponentLJFF.getClass();
        awemeRecordControlComponentLJFF.R = C685670QoE.class;
        ((VideoJumper) this.r.getValue()).LIZIZ("SINGLE_VIDEO_NET", event, (C0R5U) this.v.getValue(), LJI());
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine.VideoRecordFlowMachine
    public final void LJIJJLI(C0R56 event) {
        InterfaceC691210QxA interfaceC691210QxA;
        ObjectContainer objectContainer;
        Intrinsics.checkNotNullParameter(event, "event");
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC690230Qva interfaceC690230Qva = (InterfaceC690230Qva) ((InterfaceC419010GOi) objLJII).B41(InterfaceC690230Qva.class);
        if (interfaceC690230Qva != null && (objectContainer = interfaceC690230Qva.getObjectContainer()) != null) {
            interfaceC691210QxA = (InterfaceC691210QxA) ObjectContainerExtensionsKt.LIZ(objectContainer, InterfaceC688730QtA.class);
        } else {
            interfaceC691210QxA = null;
        }
        IPM.LIZ.LJI("tool_perf_start_record", "call_ve", null, null);
        if (interfaceC691210QxA != null && (interfaceC691210QxA.jF() || interfaceC691210QxA.Cu())) {
            interfaceC691210QxA.vY0(new ALambdaS541S0200000_16(this, event, 43));
        } else {
            super.LJIJJLI(event);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    @Override // X.C0R46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0R4D LJIIIIZZ(X.C0R4X r4) {
        /*
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent r0 = r3.LJFF()
            X.0Qyv r0 = r0.y1
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1d
            X.0R45 r1 = r3.a
            X.0R4M r0 = X.C0R4M.LIZ
            r1.LIZIZ = r0
        L1d:
            X.0R45 r0 = r3.a
            X.0R4D r1 = r0.LIZIZ
            X.0R4M r0 = X.C0R4M.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L87
            r4.getClass()
            java.lang.String r2 = X.C0R4X.LIZIZ
            int r1 = r2.hashCode()
            r0 = -1865589982(0xffffffff90cd5b22, float:-8.0998655E-29)
            if (r1 == r0) goto L6c
            r0 = 182458514(0xae01892, float:2.1579658E-32)
            if (r1 == r0) goto L59
            r0 = 1723800823(0x66bf1cf7, float:4.5125315E23)
            if (r1 != r0) goto L7f
            java.lang.String r0 = "MAX_DURATION_REACHED_RETAKE"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7f
            X.0R50 r1 = new X.0R50
            java.lang.String r0 = "max duration reached in retake mode"
            r1.<init>(r0)
        L50:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r3.LJJ(r1)
            X.0R4L r0 = X.C0R4L.LIZ
            return r0
        L59:
            java.lang.String r0 = "AUTO_STOP"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7f
            X.0R50 r1 = new X.0R50
            java.lang.String r0 = "shouldAutoStop"
            r1.<init>(r0)
            r0 = 1
            r1.LIZJ = r0
            goto L50
        L6c:
            java.lang.String r0 = "MAX_DURATION_REACHED"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L7f
            X.0R50 r1 = new X.0R50
            java.lang.String r0 = "max duration reached"
            r1.<init>(r0)
            r0 = 2
            r1.LIZ = r0
            goto L50
        L7f:
            X.0R50 r1 = new X.0R50
            java.lang.String r0 = "auto stop"
            r1.<init>(r0)
            goto L50
        L87:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine.QuickRecordFlowMachine.LJIIIIZZ(X.0R4X):X.0R4D");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuickRecordFlowMachine(C0R45 context, ObjectContainer diContainer) {
        super(context, diContainer);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.f12477t = C680170QfM.LIZIZ(this.b, LifecycleOwner.class);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(diContainer, this, 42));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 476));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 477));
    }
}

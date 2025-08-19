package com.ss.android.ugc.aweme.shortvideo.flowcontrol.machine;

import X.C0R00;
import X.C0R45;
import X.C0R46;
import X.C0R4O;
import X.C0R50;
import X.C0R56;
import X.C0R5P;
import X.C0RBW;
import X.C1339120kqJ;
import X.C1G59;
import X.C680160QfL;
import X.C680170QfM;
import X.C688400Qsd;
import X.C694230R4w;
import X.C701330RWe;
import X.InterfaceC419010GOi;
import X.InterfaceC690230Qva;
import X.InterfaceC690730QwO;
import X.InterfaceC690810QwW;
import X.InterfaceC690940Qwj;
import X.InterfaceC694670R6o;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.service.RecordService;
import com.ss.android.ugc.aweme.utils.CameraVBoost;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public class VideoRecordFlowMachine extends C0R46 {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final C680160QfL i;
    public final C680160QfL j;
    public final C680160QfL k;
    public final LifecycleOwner l;

    /* renamed from: m, reason: collision with root package name */
    public final Intent f12480m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    public boolean LJIJ(C0R5P goNextUiEvent) {
        Intrinsics.checkNotNullParameter(goNextUiEvent, "goNextUiEvent");
        return false;
    }

    public void LJIJJ(C0R50 event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public final CameraComponentModel LJIIZILJ() {
        return (CameraComponentModel) this.n.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(VideoRecordFlowMachine.class, "recordPageUIApiComponent", "getRecordPageUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/RecordPageUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(VideoRecordFlowMachine.class, "creationXBizRecordApi", "getCreationXBizRecordApi()Lcom/ss/android/ugc/aweme/shortvideo/xbiz/ICreationXBizRecordApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(VideoRecordFlowMachine.class, "beautyApi", "getBeautyApi()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public void LJIJJLI(C0R56 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((RecordService) this.q.getValue()).LIZJ(C694230R4w.LIZ(new ALambdaS239S0300000_16(event, this, LJFF(), 179)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoRecordFlowMachine(C0R45 context, ObjectContainer diContainer) {
        super(context, diContainer);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.i = C680170QfM.LIZIZ(this.b, InterfaceC690230Qva.class);
        this.j = C680170QfM.LIZIZ(this.b, InterfaceC694670R6o.class);
        this.k = C680170QfM.LIZIZ(this.b, InterfaceC690940Qwj.class);
        this.l = (LifecycleOwner) this.b.LJII(null, LifecycleOwner.class);
        this.f12480m = (Intent) this.b.LJII(null, Intent.class);
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 492));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 488));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(diContainer, 489));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 490));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, diContainer, 50));
    }

    public final void LJIJI(InterfaceC690810QwW shootEvent, C0R56 startRecordingCommandEvent) {
        boolean zLJIILLIIL;
        C0R4O c0r4oWt;
        C0R00 c0r00Ie;
        Intrinsics.checkNotNullParameter(shootEvent, "shootEvent");
        Intrinsics.checkNotNullParameter(startRecordingCommandEvent, "startRecordingCommandEvent");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("readyToRecord by main shoot from ");
        sb.append(C701330RWe.LJJJLIIL(LJI()));
        sb.append(", shootSource: ");
        sb.append(shootEvent);
        C1G59.LJIILJJIL(c1339120kqJ, "VideoRecordFlowMachine", StringBuilderCache.release(sb));
        RuntimeBehaviorManager.LIZ.getClass();
        if (RuntimeBehaviorManager.LIZJ) {
            RuntimeBehaviorManager.LIZJ = false;
            RuntimeBehaviorManager.LJII("record_start");
        }
        CameraVBoost.LIZ();
        InterfaceC690730QwO interfaceC690730QwOLJ = LJ();
        if (interfaceC690730QwOLJ != null && (c0r4oWt = interfaceC690730QwOLJ.Wt()) != null && (c0r00Ie = c0r4oWt.Ie()) != null && ((C688400Qsd) this.p.getValue()).LIZ(c0r00Ie)) {
            return;
        }
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RBW c0rbw = (C0RBW) ((InterfaceC419010GOi) objLJII).B41(C0RBW.class);
        if (c0rbw != null) {
            c0rbw.onRecordStart();
        }
        ShortVideoSegments shortVideoSegmentsLIZ = LIZLLL().vD0().LIZ();
        if (shortVideoSegmentsLIZ != null && !shortVideoSegmentsLIZ.isEmpty()) {
            zLJIILLIIL = C701330RWe.LJIILLIIL(shortVideoSegmentsLIZ);
        } else {
            zLJIILLIIL = true;
        }
        LIZLLL().l0().getMediaController().LJJJJLI(new ALambdaS26S0010000_16(zLJIILLIIL, 35));
        Bundle bundle = startRecordingCommandEvent.LIZLLL;
        if (bundle != null) {
            String string = bundle.getString("record_location");
            if (string == null || string.length() == 0) {
                bundle.putString("record_location", "general");
            }
            if (zLJIILLIIL) {
                bundle.putString("record_draft_mp4_path", C701330RWe.LJ(LJI()));
            }
        }
        if (LJI().LJLLLL()) {
            LIZLLL().l0().getMediaController().LJJIJIIJI(LJI().b.b);
        }
        LJFF().Gd1(false, false);
        LJFF().g.LJI(null);
        LJIJJLI(startRecordingCommandEvent);
    }
}

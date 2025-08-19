package com.ss.android.ugc.aweme.shortvideo.recordcontrol;

import X.AbstractC694370R5k;
import X.C08VT;
import X.C0MAT;
import X.C0R1H;
import X.C0R4K;
import X.C0R4X;
import X.C0R50;
import X.C0R56;
import X.C0R5P;
import X.C0RE4;
import X.C1339120kqJ;
import X.C1G59;
import X.C567970M9g;
import X.C680160QfL;
import X.C680170QfM;
import X.C683600Qkt;
import X.C685670QoE;
import X.C686240Qp9;
import X.C689890Qv2;
import X.C690140QvR;
import X.C692560QzL;
import X.C694190R4s;
import X.C701330RWe;
import X.InterfaceC383470Ety;
import X.InterfaceC683580Qkr;
import X.InterfaceC685810QoS;
import X.InterfaceC687550QrG;
import X.InterfaceC688730QtA;
import X.InterfaceC690230Qva;
import X.InterfaceC690800QwV;
import X.InterfaceC690940Qwj;
import X.InterfaceC691210QxA;
import X.InterfaceC692890Qzs;
import X.InterfaceC694090R4i;
import X.InterfaceC694670R6o;
import Y.AConsumerS103S0100000_16;
import Y.AObjectS286S0100000_16;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.extensions.ObjectContainerExtensionsKt;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.editframe.InfiniRecordVideoPauseOptimize;
import com.ss.android.ugc.aweme.property.RecordCameraFlowRefactor;
import com.ss.android.ugc.aweme.property.ToolDeleteRecordFile;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoSegments;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.ipm.IPM;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.jumper.VideoJumper;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEInfo;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.ALambdaS14S1110000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class AwemeRecordControlComponent extends RecordControlCoreComponent<InterfaceC683580Qkr> implements InterfaceC683580Qkr {
    public static final /* synthetic */ KProperty<Object>[] C4;
    public final MutableLiveData<Integer> A4;
    public final Lazy B4;
    public boolean n4;
    public volatile boolean o4;
    public final C680160QfL p4;
    public final C680160QfL q4;
    public final C680160QfL r4;
    public final C680160QfL s4;
    public final C680160QfL t4;
    public final FragmentActivity u4;
    public final Lazy v4;
    public final Intent w4;
    public final LifecycleOwner x4;
    public final CompositeDisposable y4;
    public final ExecutorService z4;

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent
    /* renamed from: O0 */
    public final InterfaceC692890Qzs getApiComponent() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    public final InterfaceC690230Qva ac() {
        return (InterfaceC690230Qva) this.r4.getValue(this, C4[3]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.p4.getValue(this, C4[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.y4.clear();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        C690140QvR.LIZIZ(this, new ALambdaS847S0100000_16(this, 540));
        this.n4 = false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, X.InterfaceC692890Qzs
    public final void yE0() {
        ShortVideoSegments shortVideoSegmentsLIZLLL;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext != null && (shortVideoSegmentsLIZLLL = shortVideoContext.LIZLLL()) != null) {
            Iterator<TimeSpeedModelExtension> it = shortVideoSegmentsLIZLLL.iterator();
            while (it.hasNext()) {
                k1(it.next());
            }
        }
        super.yE0();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AwemeRecordControlComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AwemeRecordControlComponent.class, "beautyApi", "getBeautyApi()Lcom/bytedance/creativex/recorder/beauty/api/BeautyApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AwemeRecordControlComponent.class, "musicApi", "getMusicApi()Lcom/ss/android/ugc/gamora/recorder/choosemusic/groupedfeatureapi/RecordMusicRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AwemeRecordControlComponent.class, "recordPageUIApiComponent", "getRecordPageUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/RecordPageUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AwemeRecordControlComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AwemeRecordControlComponent.class, "creationXBizRecordApi", "getCreationXBizRecordApi()Lcom/ss/android/ugc/aweme/shortvideo/xbiz/ICreationXBizRecordApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        C4 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        this.V3.observe(this, new AObjectS286S0100000_16(this, 226));
        this.v1.observe(this, new AObjectS286S0100000_16(this, 227));
        this.V3.observe(this, new AObjectS286S0100000_16(this, 228));
        this.v2.observe(this, new C08VT() { // from class: X.0R4e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C1G59.LIZJ(C1339120kqJ.LIZIZ, "clearRecordingSegmentEvent observed");
                ((LinkedHashMap) C738390Sr4.LIZ).clear();
                C0RXV.LIZLLL();
            }
        });
        this.G3.observe(this, new AObjectS286S0100000_16(this, 229));
        Observable<AbstractC694370R5k> observableXj1 = xj1();
        AConsumerS103S0100000_16 aConsumerS103S0100000_16 = new AConsumerS103S0100000_16(this, 30);
        C0MAT c0mat = C567970M9g.LIZ;
        Disposable disposableSubscribe = observableXj1.subscribe(aConsumerS103S0100000_16, c0mat);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.y4.add(disposableSubscribe);
        this.P3.LIZJ(this, new C08VT() { // from class: X.0GE9
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (obj != null) {
                    C1G59.LIZJ(C1339120kqJ.LIZIZ, "after recordProgressSegment changed");
                }
            }
        });
        this.H3.observe(this, new AObjectS286S0100000_16(this, 218));
        this.o3.observe(this, new AObjectS286S0100000_16(this, 219));
        this.b4.observe(this, new AObjectS286S0100000_16(this, 220));
        this.x2.observe(this, new AObjectS286S0100000_16(this, 221));
        this.y2.observe(this, new AObjectS286S0100000_16(this, 222));
        P0().VX0().observe(this, new AObjectS286S0100000_16(this, 223));
        P0().C71().observe(this, new AObjectS286S0100000_16(this, 224));
        this.C3.observe(this, new AObjectS286S0100000_16(this, 225));
        Disposable disposableSubscribe2 = KC0().subscribe(new AConsumerS103S0100000_16(this, 29), c0mat);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        this.y4.add(disposableSubscribe2);
        ((ICaptureSessionProtoService) this.v4.getValue()).getRecordCallbackRegistry().registerExternalOnInfoCallback(new ALambdaS1003S0100000_16(this, 2));
        ((ICaptureSessionProtoService) this.v4.getValue()).getRecordCallbackRegistry().LJIIIZ(new InterfaceC694090R4i() { // from class: com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent.onCreate.2
            @Override // com.ss.android.vesdk.VECommonCallback
            public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
            }

            @Override // com.ss.android.vesdk.VECommonCallback
            public final void onCallback(int i, int i2, float f, String str) {
                if (VEInfo.TE_MSG_RECORD_HW_ENCODE_FAIL == i) {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS847S0100000_16(AwemeRecordControlComponent.this, 539));
                }
            }
        });
        this.o4 = false;
        this.n4 = false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, X.InterfaceC692890Qzs
    public final void h01(boolean z) {
        this.n4 = false;
        super.h01(z);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent
    public final boolean U0(long j) {
        if (!super.U0(j) && !this.n4) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, X.InterfaceC692890Qzs
    public final void on0(C0R50 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.n4 = false;
        super.on0(event);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent
    public final boolean a1(C0R50 stopEvent) {
        ObjectContainer objectContainer;
        Intrinsics.checkNotNullParameter(stopEvent, "stopEvent");
        if (!RecordCameraFlowRefactor.LIZJ()) {
            a81(stopEvent);
            return true;
        }
        InterfaceC690230Qva interfaceC690230QvaAc = ac();
        if (interfaceC690230QvaAc != null) {
            objectContainer = interfaceC690230QvaAc.getObjectContainer();
        } else {
            objectContainer = null;
        }
        InterfaceC690800QwV interfaceC690800QwVLIZ = C683600Qkt.LIZ(objectContainer);
        if (interfaceC690800QwVLIZ != null) {
            C0R4X c0r4x = C0R4X.LIZ;
            c0r4x.getClass();
            C0R4X.LIZIZ = "AUTO_STOP";
            interfaceC690800QwVLIZ.JN(c0r4x);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, X.InterfaceC692890Qzs
    public final void iE0(C0R50 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZLLL) {
            return;
        }
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext != null && (shortVideoContext.x2 == 15 || shortVideoContext.a5)) {
            if (event.LIZ != 0) {
                super.iE0(event);
                return;
            } else {
                LLZLI(false);
                return;
            }
        }
        super.iE0(event);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, X.InterfaceC692890Qzs
    public final void a81(C0R50 event) {
        ObjectContainer objectContainer;
        InterfaceC691210QxA interfaceC691210QxA;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC690230Qva interfaceC690230Qva = (InterfaceC690230Qva) findReadyComponent(this, InterfaceC690230Qva.class);
        if (interfaceC690230Qva != null && (objectContainer = interfaceC690230Qva.getObjectContainer()) != null && (interfaceC691210QxA = (InterfaceC691210QxA) ObjectContainerExtensionsKt.LIZ(objectContainer, InterfaceC688730QtA.class)) != null && (interfaceC691210QxA.jF() || interfaceC691210QxA.Cu())) {
            interfaceC691210QxA.vY0(new ALambdaS541S0200000_16(this, event, 57));
        } else {
            if (n1(event)) {
                return;
            }
            super.a81(event);
        }
    }

    public final boolean m1(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext == null) {
            return false;
        }
        if (((Boolean) InfiniRecordVideoPauseOptimize.LIZ.getValue()).booleanValue() && shortVideoContext.b.y == 1 && i == 0) {
            return false;
        }
        if (C686240Qp9.LIZLLL(shortVideoContext) && (i == 5 || i == 0 || i == 2 || i == 10)) {
            z = true;
        } else {
            z = false;
        }
        if (C686240Qp9.LIZIZ(shortVideoContext) && (i == 5 || i == 0 || i == 2 || i == 4 || i == 10)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C701330RWe.LJJJJJL(shortVideoContext) && (i == 2 || i == 4 || i == 10)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z && !z2 && !z3) {
            return false;
        }
        return true;
    }

    public final boolean n1(C0R50 c0r50) {
        ShortVideoContext shortVideoContext;
        boolean z;
        boolean z2;
        String str;
        if (!m1(c0r50.LIZ) || getShortVideoContext() == null || (shortVideoContext = getShortVideoContext()) == null) {
            return false;
        }
        if (!C686240Qp9.LIZLLL(shortVideoContext) && !C686240Qp9.LIZIZ(shortVideoContext)) {
            z = false;
        } else {
            C0RE4.LJJI(shortVideoContext);
            z = true;
        }
        if (C701330RWe.LJJJJJL(shortVideoContext) && C0R4K.LIZ(shortVideoContext)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (c0r50.LIZ == 10 && C701330RWe.LJJJJJL(shortVideoContext)) {
            ShortVideoContext shortVideoContext2 = getShortVideoContext();
            Intrinsics.checkNotNull(shortVideoContext2);
            shortVideoContext2.x2 = 15;
        }
        if (z || z2) {
            this.R = C685670QoE.class;
            if (!C686240Qp9.LIZIZ(shortVideoContext) && !C686240Qp9.LIZLLL(shortVideoContext)) {
                str = "MULTI_VIDEO_NET";
            } else {
                str = "SINGLE_VIDEO_NET";
            }
            ((VideoJumper) this.B4.getValue()).LIZIZ(str, c0r50, this.b, shortVideoContext);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, X.InterfaceC692890Qzs
    public final void uv0(C692560QzL event) {
        ShortVideoContext shortVideoContext;
        DemonstrationContent demonstrationContent;
        Long totalDuration;
        Intrinsics.checkNotNullParameter(event, "event");
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isRecordTemplateVideoPreviewEnable() && (shortVideoContext = getShortVideoContext()) != null && (demonstrationContent = shortVideoContext.h7) != null && Intrinsics.areEqual(demonstrationContent.getHasTemplateVideo(), Boolean.TRUE) && (totalDuration = demonstrationContent.getTotalDuration()) != null && totalDuration.longValue() > 0) {
            ShortVideoContext shortVideoContext2 = getShortVideoContext();
            if (shortVideoContext2 != null) {
                shortVideoContext2.LJJLJ(totalDuration.longValue());
            }
            ShortVideoContext shortVideoContext3 = getShortVideoContext();
            if (shortVideoContext3 != null) {
                shortVideoContext3.i7 = event.LIZ;
            }
            super.uv0(new C692560QzL(totalDuration.longValue()));
            return;
        }
        super.uv0(event);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent
    public final void x0(C0R56 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C694190R4s c694190R4s = (C694190R4s) this.f12515X.getValue();
        if (c694190R4s.LIZLLL.LIZJ() >= c694190R4s.LIZLLL.LIZLLL()) {
            C0R5P c0r5p = new C0R5P("record_full");
            ShortVideoContext shortVideoContext = getShortVideoContext();
            if (shortVideoContext != null && C701330RWe.LJJJJJL(shortVideoContext) && C0R4K.LIZ(getShortVideoContext())) {
                this.U.LIZIZ();
                this.R = C689890Qv2.class;
                ShortVideoContext shortVideoContext2 = getShortVideoContext();
                if (shortVideoContext2 == null) {
                    return;
                }
                ((VideoJumper) this.B4.getValue()).LIZ(c0r5p, shortVideoContext2);
                return;
            }
            f91(c0r5p);
            return;
        }
        super.x0(event);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, X.InterfaceC692890Qzs
    public final void Bl(C0R56 event) {
        ShortVideoSegments shortVideoSegmentsLIZ;
        boolean zLJIILLIIL;
        InterfaceC691210QxA interfaceC691210QxA;
        ObjectContainer objectContainer;
        String strLJ;
        ICaptureSessionProtoService iCaptureSessionProtoServiceL0;
        IMediaController mediaController;
        CameraComponentModel cameraComponentModelVD0;
        Intrinsics.checkNotNullParameter(event, "event");
        IPM ipm = IPM.LIZ;
        ipm.LJFF("tool_perf_start_record", "click_record", null, null, null, new ALambdaS900S0100000_16(this, 541));
        C680160QfL c680160QfL = this.s4;
        KProperty<?>[] kPropertyArr = C4;
        C0R1H c0r1h = (C0R1H) c680160QfL.getValue(this, kPropertyArr[4]);
        if (c0r1h != null && (cameraComponentModelVD0 = c0r1h.vD0()) != null) {
            shortVideoSegmentsLIZ = cameraComponentModelVD0.LIZ();
        } else {
            shortVideoSegmentsLIZ = null;
        }
        if (shortVideoSegmentsLIZ != null && !shortVideoSegmentsLIZ.isEmpty()) {
            zLJIILLIIL = C701330RWe.LJIILLIIL(shortVideoSegmentsLIZ);
        } else {
            zLJIILLIIL = true;
        }
        C0R1H c0r1h2 = (C0R1H) this.s4.getValue(this, kPropertyArr[4]);
        if (c0r1h2 != null && (iCaptureSessionProtoServiceL0 = c0r1h2.l0()) != null && (mediaController = iCaptureSessionProtoServiceL0.getMediaController()) != null) {
            mediaController.LJJJJLI(new ALambdaS26S0010000_16(zLJIILLIIL, 36));
        }
        Bundle bundle = event.LIZLLL;
        if (bundle != null) {
            String string = bundle.getString("record_location");
            if (string == null || string.length() == 0) {
                bundle.putString("record_location", "general");
            }
            if (zLJIILLIIL) {
                ShortVideoContext shortVideoContext = getShortVideoContext();
                if (shortVideoContext != null) {
                    strLJ = C701330RWe.LJ(shortVideoContext);
                } else {
                    strLJ = null;
                }
                bundle.putString("record_draft_mp4_path", strLJ);
            }
        }
        ShortVideoContext shortVideoContext2 = getShortVideoContext();
        if (shortVideoContext2 != null && shortVideoContext2.LJLLLL()) {
            ((ICaptureSessionProtoService) this.v4.getValue()).getMediaController().LJJIJIIJI(shortVideoContext2.b.b);
        }
        InterfaceC690230Qva interfaceC690230Qva = (InterfaceC690230Qva) findReadyComponent(this, InterfaceC690230Qva.class);
        if (interfaceC690230Qva != null && (objectContainer = interfaceC690230Qva.getObjectContainer()) != null) {
            interfaceC691210QxA = (InterfaceC691210QxA) ObjectContainerExtensionsKt.LIZ(objectContainer, InterfaceC688730QtA.class);
        } else {
            interfaceC691210QxA = null;
        }
        ipm.LJI("tool_perf_start_record", "call_ve", null, null);
        if (interfaceC691210QxA != null && (interfaceC691210QxA.jF() || interfaceC691210QxA.Cu())) {
            interfaceC691210QxA.vY0(new ALambdaS541S0200000_16(this, event, 55));
        } else {
            super.Bl(event);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent, X.InterfaceC692890Qzs
    public final void C80(String str) {
        String str2;
        if (((Boolean) this.x1.getValue()).booleanValue() && !((Boolean) this.y1.getValue()).booleanValue()) {
            C0R5P c0r5p = new C0R5P("click_next");
            ShortVideoContext shortVideoContext = getShortVideoContext();
            if (shortVideoContext != null && C701330RWe.LJJJJJL(shortVideoContext) && C0R4K.LIZ(getShortVideoContext())) {
                this.R = C689890Qv2.class;
                ShortVideoContext shortVideoContext2 = getShortVideoContext();
                if (shortVideoContext2 == null) {
                    return;
                }
                ((VideoJumper) this.B4.getValue()).LIZ(c0r5p, shortVideoContext2);
                return;
            }
            f91(c0r5p);
            return;
        }
        if (!((Boolean) this.x1.getValue()).booleanValue()) {
            if (str == null) {
                str = "handleGoNext";
            }
            C0R50 c0r50 = new C0R50(str);
            c0r50.LIZ = 4;
            ShortVideoContext shortVideoContext3 = getShortVideoContext();
            if (shortVideoContext3 != null && C701330RWe.LJJJJJL(shortVideoContext3) && C0R4K.LIZ(getShortVideoContext())) {
                this.R = C685670QoE.class;
                ShortVideoContext shortVideoContext4 = getShortVideoContext();
                if (shortVideoContext4 == null) {
                    return;
                }
                if (!C686240Qp9.LIZIZ(shortVideoContext4) && !C686240Qp9.LIZLLL(shortVideoContext4)) {
                    str2 = "MULTI_VIDEO_NET";
                } else {
                    str2 = "SINGLE_VIDEO_NET";
                }
                VideoJumper videoJumper = (VideoJumper) this.B4.getValue();
                Intrinsics.checkNotNull(c0r50);
                videoJumper.LIZIZ(str2, c0r50, this.b, shortVideoContext4);
                return;
            }
            Intrinsics.checkNotNull(c0r50);
            a81(c0r50);
        }
    }

    public final void k1(TimeSpeedModelExtension timeSpeedModelExtension) {
        String str;
        String str2;
        ShortVideoContext shortVideoContext = getShortVideoContext();
        if (shortVideoContext != null && shortVideoContext.b.k) {
            return;
        }
        ShortVideoContext shortVideoContext2 = getShortVideoContext();
        if ((shortVideoContext2 != null && shortVideoContext2.u1) || !((Boolean) ToolDeleteRecordFile.LIZ.getValue()).booleanValue()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String stackTraceString = Log.getStackTraceString(new Throwable());
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZIZ()) {
            String str3 = null;
            if (timeSpeedModelExtension != null) {
                str = timeSpeedModelExtension.recordMp4Path;
            } else {
                str = null;
            }
            if (FileUtils.LIZJ(str)) {
                if (timeSpeedModelExtension != null) {
                    str2 = timeSpeedModelExtension.recordMp4Path;
                } else {
                    str2 = null;
                }
                boolean zLJIJI = FileUtils.LJIJI(str2);
                CreativeMonitorExperiment.LJII("delete_record_file", new ALambdaS14S1110000_16(stackTraceString, true, this, 0));
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("xmq-removeFile sync path=");
                if (timeSpeedModelExtension != null) {
                    str3 = timeSpeedModelExtension.recordMp4Path;
                }
                sb.append(str3);
                sb.append(", ret=");
                sb.append(zLJIJI);
                sb.append(", time=");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AwemeRecordControlComponent$deleteSegmentOriginFile$1(timeSpeedModelExtension, this, stackTraceString, jCurrentTimeMillis, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent
    public final boolean b1(C0R50 stopEvent, boolean z) {
        ObjectContainer objectContainer;
        String str;
        Intrinsics.checkNotNullParameter(stopEvent, "stopEvent");
        if (!RecordCameraFlowRefactor.LIZJ()) {
            a81(stopEvent);
            return true;
        }
        InterfaceC690230Qva interfaceC690230QvaAc = ac();
        if (interfaceC690230QvaAc != null) {
            objectContainer = interfaceC690230QvaAc.getObjectContainer();
        } else {
            objectContainer = null;
        }
        InterfaceC690800QwV interfaceC690800QwVLIZ = C683600Qkt.LIZ(objectContainer);
        if (interfaceC690800QwVLIZ != null) {
            C0R4X c0r4x = C0R4X.LIZ;
            if (z) {
                str = "MAX_DURATION_REACHED_RETAKE";
            } else {
                str = "MAX_DURATION_REACHED";
            }
            c0r4x.getClass();
            C0R4X.LIZIZ = str;
            interfaceC690800QwVLIZ.JN(c0r4x);
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeRecordControlComponent(Function1 function1, ObjectContainer diContainer) {
        super(function1, diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.p4 = C680170QfM.LIZIZ(this.a, ShortVideoContext.class);
        this.q4 = C680170QfM.LIZIZ(this.a, InterfaceC690940Qwj.class);
        C680170QfM.LIZIZ(this.a, InterfaceC685810QoS.class);
        this.r4 = C680170QfM.LIZIZ(this.a, InterfaceC690230Qva.class);
        this.s4 = C680170QfM.LIZIZ(this.a, InterfaceC687550QrG.class);
        this.t4 = C680170QfM.LIZIZ(this.a, InterfaceC694670R6o.class);
        this.u4 = (FragmentActivity) this.a.LJII(null, FragmentActivity.class);
        this.v4 = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 538));
        this.w4 = (Intent) this.a.LJII(null, Intent.class);
        this.x4 = (LifecycleOwner) this.a.LJII(null, LifecycleOwner.class);
        this.y4 = new CompositeDisposable();
        this.z4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        this.A4 = new MutableLiveData<>();
        new MutableLiveData();
        this.B4 = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, diContainer, 58));
    }
}

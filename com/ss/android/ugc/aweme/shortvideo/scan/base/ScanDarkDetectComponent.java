package com.ss.android.ugc.aweme.shortvideo.scan.base;

import X.C0R1H;
import X.C0RM8;
import X.C0RM9;
import X.C0RMA;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684260Qlx;
import X.InterfaceC687550QrG;
import X.InterfaceC698430RLa;
import X.InterfaceC698560RLn;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.scan.base.ScanDarkDetectComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.lens.VELumaDetectParams;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanDarkDetectComponent extends LogicComponent<InterfaceC684260Qlx> implements InterfaceC684260Qlx, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy d;
    public C0RMA e;
    public final VELumaDetectParams f;
    public C0RM9 g;
    public ScheduledExecutorService h;
    public final Lazy i;
    public final C0RM8 j;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanDarkDetectComponent.class, "cameraApi", "getCameraApi()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanDarkDetectComponent.class, "scanContext", "getScanContext()Lcom/ss/android/ugc/aweme/shortvideo/scan/IScanBaseContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        ((InterfaceC698560RLn) this.d.getValue()).e("DarkDetect stopDarkDetectService...");
        this.h.shutdownNow();
        ((C0R1H) this.b.getValue(this, k[0])).l0().getEffectController().setLensParams(this.f, null);
        this.g = null;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        ((InterfaceC698560RLn) this.d.getValue()).e("DarkDetect startDarkDetectService...");
        if (this.h.isShutdown()) {
            ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
            Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool, "newScheduledThreadPool(...)");
            this.h = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        }
        this.h.scheduleWithFixedDelay(this.j, 0L, ((Number) this.i.getValue()).longValue(), TimeUnit.MILLISECONDS);
    }

    @Override // X.InterfaceC684260Qlx
    public final void Wg0(C0RMA c0rma) {
        this.e = c0rma;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0RM8] */
    public ScanDarkDetectComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC698430RLa.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 583));
        VELumaDetectParams vELumaDetectParams = new VELumaDetectParams();
        vELumaDetectParams.algorithmFlag = 27;
        vELumaDetectParams.detectFrames = 1;
        this.f = vELumaDetectParams;
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool, "newScheduledThreadPool(...)");
        this.h = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 582));
        this.j = new Runnable() { // from class: X.0RM8
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v7, types: [X.0RM9] */
            @Override // java.lang.Runnable
            public final void run() {
                final ScanDarkDetectComponent scanDarkDetectComponent = this.a;
                if (scanDarkDetectComponent.g == null) {
                    scanDarkDetectComponent.g = new VERecorder.VERecorderLensCallback() { // from class: X.0RM9
                        @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                        public final void onError(int i, int i2, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC698560RLn interfaceC698560RLn = (InterfaceC698560RLn) scanDarkDetectComponent.d.getValue();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("DarkDetect error,msg = ");
                            sb.append(msg);
                            interfaceC698560RLn.e(StringBuilderCache.release(sb));
                        }

                        @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                        public final void onSuccess(int i, float f, int i2) {
                            C0RMA c0rma;
                            InterfaceC698560RLn interfaceC698560RLn = (InterfaceC698560RLn) scanDarkDetectComponent.d.getValue();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("DarkDetect success,result = ");
                            sb.append(f);
                            interfaceC698560RLn.e(StringBuilderCache.release(sb));
                            if (f == 1.0f) {
                                C0RMA c0rma2 = scanDarkDetectComponent.e;
                                if (c0rma2 != null) {
                                    c0rma2.LLLIIII(false);
                                    return;
                                }
                                return;
                            }
                            if (f != 0.0f || (c0rma = scanDarkDetectComponent.e) == null) {
                                return;
                            }
                            c0rma.LLLIIII(true);
                        }

                        @Override // com.ss.android.vesdk.VERecorder.VERecorderLensCallback
                        public final void onInfo(int i, int i2, int i3, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC698560RLn interfaceC698560RLn = (InterfaceC698560RLn) scanDarkDetectComponent.d.getValue();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("DarkDetect invalid,msg = ");
                            sb.append(msg);
                            interfaceC698560RLn.e(StringBuilderCache.release(sb));
                        }
                    };
                }
                ((C0R1H) scanDarkDetectComponent.b.getValue(scanDarkDetectComponent, ScanDarkDetectComponent.k[0])).l0().getEffectController().setLensParams(scanDarkDetectComponent.f, scanDarkDetectComponent.g);
            }
        };
    }
}

package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.AbstractC2274651Dts;
import X.C0R1H;
import X.C0RMA;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C684220Qlt;
import X.C684230Qlu;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC684120Qlj;
import X.InterfaceC684260Qlx;
import X.InterfaceC684270Qly;
import X.InterfaceC684310Qm2;
import X.InterfaceC687550QrG;
import Y.AObjectS286S0100000_16;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIStateComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.scan.record.ScanDarkFlashLightComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.ScanUiTagToolStyleExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanDarkFlashLightComponent extends UIStateComponent<InterfaceC684310Qm2, C684220Qlt, C684230Qlu> implements InterfaceC684310Qm2, InterfaceC680210QfQ, C0RMA {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final ScanDarkFlashLightComponent d;
    public final Function0<C684220Qlt> e;
    public final Function0<C684230Qlu> f;
    public final Lazy g;
    public final C680150QfK h;
    public boolean i;
    public final C680150QfK j;
    public final C680150QfK k;
    public final C680160QfL l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f12524m;
    public final C680160QfL n;
    public boolean o;
    public final Lazy p;

    @Override // com.bytedance.als.ui.UIStateComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C684220Qlt> getDefaultStates() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C684230Qlu> getSceneActions() {
        return this.f;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        s0(false);
        super.onPause();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        C694510R5y c694510R5yR0;
        super.onCreate();
        if (ScanUiTagToolStyleExp.LIZIZ) {
            ff0(true);
        }
        InterfaceC684120Qlj interfaceC684120Qlj = (InterfaceC684120Qlj) this.n.getValue(this, q[4]);
        if (interfaceC684120Qlj != null && (c694510R5yR0 = interfaceC684120Qlj.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 238));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanDarkFlashLightComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanDarkFlashLightComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanDarkFlashLightComponent.class, "scanDarkDetectApi", "getScanDarkDetectApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanDarkDetectApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanDarkFlashLightComponent.class, "toolsApi", "getToolsApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tools/ScanToolsApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ScanDarkFlashLightComponent.class, "bottomTabApiComponent", "getBottomTabApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tab/ScanBottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        q = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C0RMA
    public final void LLLIIII(final boolean z) {
        this.f12524m.post(new Runnable() { // from class: X.0Qlw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ScanDarkFlashLightComponent scanDarkFlashLightComponent = this.a;
                if (scanDarkFlashLightComponent.i) {
                    return;
                }
                scanDarkFlashLightComponent.df(z);
            }
        });
    }

    @Override // X.InterfaceC684310Qm2
    public final void rb(boolean z) {
        this.i = z;
        setState(new ALambdaS26S0010000_16(z, 40));
    }

    @Override // X.InterfaceC684310Qm2
    public final void ff0(boolean z) {
        if (z) {
            ((InterfaceC684260Qlx) this.k.getValue(this, q[2])).Wg0(this);
        } else {
            ((InterfaceC684260Qlx) this.k.getValue(this, q[2])).Wg0(null);
        }
    }

    @Override // X.InterfaceC684310Qm2
    public final void df(boolean z) {
        if (this.o) {
            return;
        }
        if (z) {
            if (!this.a.isAdded((Scene) this.g.getValue())) {
                this.a.add(this.c, (Scene) this.g.getValue(), "ScanDarkFlashLightScene");
            }
            this.a.show((Scene) this.g.getValue());
        } else {
            if (this.i) {
                s0(false);
            }
            if (!this.a.isAdded((Scene) this.g.getValue())) {
                return;
            }
            this.a.hide((Scene) this.g.getValue());
        }
    }

    public final void s0(boolean z) {
        this.i = z;
        if (z) {
            ((C0R1H) this.h.getValue(this, q[0])).NM0(2);
        } else {
            ((C0R1H) this.h.getValue(this, q[0])).NM0(0);
        }
        setState(new ALambdaS26S0010000_16(z, 39));
        InterfaceC684270Qly interfaceC684270Qly = (InterfaceC684270Qly) this.l.getValue(this, q[3]);
        if (interfaceC684270Qly != null) {
            interfaceC684270Qly.rb(z);
        }
    }

    public ScanDarkFlashLightComponent(ObjectContainer diContainer, ScanRecordRootScene parentScene) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.vo9;
        this.d = this;
        this.e = AFLambdaS314S0000000_16.get$arr$(576);
        this.f = new ALambdaS847S0100000_16(this, 611);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 610));
        this.h = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.j = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.k = C680170QfM.LIZ(diContainer, InterfaceC684260Qlx.class);
        this.l = C680170QfM.LIZIZ(diContainer, InterfaceC684270Qly.class);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScanDarkFlashLightComponent_<init>_mainHandler");
        this.f12524m = transmitHandler;
        this.n = C680170QfM.LIZIZ(diContainer, InterfaceC684120Qlj.class);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 609));
    }
}

package com.ss.android.ugc.aweme.teen;

import X.AbstractC694000R3z;
import X.C0R40;
import X.C512560Jwh;
import X.C680150QfK;
import X.C680170QfM;
import X.C680250QfU;
import X.C683250QkK;
import X.HandlerC285110Azi;
import X.InterfaceC383470Ety;
import X.InterfaceC429680GmJ;
import X.InterfaceC429690GmK;
import X.InterfaceC429720GmN;
import X.InterfaceC429730GmO;
import X.InterfaceC429750GmQ;
import X.InterfaceC680210QfQ;
import X.InterfaceC683150QkA;
import X.InterfaceC683350QkU;
import X.InterfaceC683580Qkr;
import X.InterfaceC688480Qsl;
import X.InterfaceC688550Qss;
import X.InterfaceC690560Qw7;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Looper;
import android.view.KeyEvent;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.AwemeRecordControlComponent;
import com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent;
import com.ss.android.ugc.aweme.teen.TeenRecordActivityDelegateComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class TeenRecordActivityDelegateComponent extends LogicComponent<InterfaceC683150QkA> implements InterfaceC683150QkA, InterfaceC429720GmN, InterfaceC429680GmJ, InterfaceC429750GmQ, InterfaceC429730GmO, InterfaceC429690GmK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final TeenRecordActivityDelegateComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680250QfU g;
    public final C680150QfK h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final C683250QkK k;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.InterfaceC429680GmJ
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // X.InterfaceC429720GmN
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // X.InterfaceC429730GmO
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
    }

    public final InterfaceC688480Qsl s0() {
        return (InterfaceC688480Qsl) this.c.getValue(this, l[0]);
    }

    public final InterfaceC683350QkU t0() {
        return (InterfaceC683350QkU) this.g.getValue(this, l[4]);
    }

    public final InterfaceC688550Qss u0() {
        return (InterfaceC688550Qss) this.d.getValue(this, l[1]);
    }

    public final RecordPageUIComponent x0() {
        return (RecordPageUIComponent) this.e.getValue(this, l[2]);
    }

    @Override // X.InterfaceC429750GmQ
    public final void onFinish() {
        if (x0() != null) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                RecordControlCoreComponent recordControlCoreComponent = (RecordControlCoreComponent) this.f.getValue(this, l[3]);
                if (recordControlCoreComponent != null) {
                    recordControlCoreComponent.LLZLI(false);
                    return;
                }
                return;
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Qsr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TeenRecordActivityDelegateComponent teenRecordActivityDelegateComponent = this.a;
                    RecordControlCoreComponent recordControlCoreComponent2 = (RecordControlCoreComponent) teenRecordActivityDelegateComponent.f.getValue(teenRecordActivityDelegateComponent, TeenRecordActivityDelegateComponent.l[3]);
                    if (recordControlCoreComponent2 != null) {
                        recordControlCoreComponent2.LLZLI(false);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        long jAU;
        long j;
        super.onStop();
        if (t0() != null) {
            InterfaceC683350QkU interfaceC683350QkUT0 = t0();
            if (interfaceC683350QkUT0 != null && interfaceC683350QkUT0.aU() == -1) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC683350QkU interfaceC683350QkUT02 = t0();
            if (interfaceC683350QkUT02 != null) {
                jAU = interfaceC683350QkUT02.aU();
                j = jAU;
            } else {
                jAU = 0;
                j = -1;
            }
            if (jCurrentTimeMillis - jAU < ImSdkSlowDbOpCostLimitSettings.DEFAULT && j != -1) {
                this.k.LIZ(j, "click_close_camera", false);
            }
            InterfaceC683350QkU interfaceC683350QkUT03 = t0();
            if (interfaceC683350QkUT03 == null) {
                return;
            }
            interfaceC683350QkUT03.W51();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TeenRecordActivityDelegateComponent.class, "activityApi", "getActivityApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TeenRecordActivityDelegateComponent.class, "recordLogicApi", "getRecordLogicApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TeenRecordActivityDelegateComponent.class, "recordPageUIComponent", "getRecordPageUIComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/RecordPageUIComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TeenRecordActivityDelegateComponent.class, "recordControlApi", "getRecordControlApi()Lcom/ss/android/ugc/aweme/shortvideo/recordcontrol/AwemeRecordControlComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TeenRecordActivityDelegateComponent.class, "exitApiComponent", "getExitApiComponent()Lcom/ss/android/ugc/gamora/recorder/exit/ExitApiComponent;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TeenRecordActivityDelegateComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(TeenRecordActivityDelegateComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(TeenRecordActivityDelegateComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl8);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0().mt().LIZIZ(this);
        s0().O4().LIZIZ(this);
        s0().lI().LIZIZ(this);
        s0().xo().LIZIZ(this);
        s0().sy0().LIZIZ(this);
        u0().X6().observe(this, new C512560Jwh(new ALambdaS900S0100000_16(this, 920)));
        u0().J9().observe(this, new C512560Jwh(new ALambdaS900S0100000_16(this, 921)));
        u0().sa().observe(this, new C512560Jwh(new ALambdaS900S0100000_16(this, 922)));
        u0().Hj0().observe(this, new C512560Jwh(new ALambdaS900S0100000_16(this, 924)));
        if (this.a.LIZLLL(InterfaceC683580Qkr.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC683580Qkr.class, new ALambdaS900S0100000_16(this, 919));
        }
    }

    @Override // X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        x0().he();
    }

    public TeenRecordActivityDelegateComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        QmiHandler.setName2(new HandlerC285110Azi(this), "TeenRecordActivityDelegateComponent_<init>_mSafeHandler");
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC688480Qsl.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC688550Qss.class);
        this.e = C680170QfM.LIZ(diContainer, RecordPageUIComponent.class);
        this.f = C680170QfM.LIZ(diContainer, AwemeRecordControlComponent.class);
        this.g = new C680250QfU(diContainer);
        this.h = C680170QfM.LIZ(diContainer, InterfaceC690560Qw7.class);
        this.i = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.j = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.k = new C683250QkK();
    }
}

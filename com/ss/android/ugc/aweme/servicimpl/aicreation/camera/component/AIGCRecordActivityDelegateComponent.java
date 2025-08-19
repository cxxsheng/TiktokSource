package com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component;

import X.AbstractC694000R3z;
import X.C0R40;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC383470Ety;
import X.InterfaceC429680GmJ;
import X.InterfaceC429690GmK;
import X.InterfaceC429720GmN;
import X.InterfaceC429750GmQ;
import X.InterfaceC680210QfQ;
import X.InterfaceC683150QkA;
import X.InterfaceC684500QmL;
import X.InterfaceC688480Qsl;
import X.InterfaceC688550Qss;
import X.InterfaceC692890Qzs;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Looper;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.AIGCRecordActivityDelegateComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class AIGCRecordActivityDelegateComponent extends LogicComponent<InterfaceC683150QkA> implements InterfaceC683150QkA, InterfaceC429720GmN, InterfaceC429680GmJ, InterfaceC429750GmQ, InterfaceC429690GmK, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final AIGCRecordActivityDelegateComponent b;
    public final C680150QfK c;
    public final C680150QfK d;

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

    @Override // com.bytedance.als.LogicComponent
    public final void onStop() {
        super.onStop();
    }

    public final InterfaceC688480Qsl s0() {
        return (InterfaceC688480Qsl) this.c.getValue(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIGCRecordActivityDelegateComponent.class, "activityApi", "getActivityApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIGCRecordActivityDelegateComponent.class, "recordControlApi", "getRecordControlApi()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC429750GmQ
    public final void onFinish() {
        if (findReadyComponent(this, InterfaceC684500QmL.class) != null) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) this.d.getValue(this, e[1]);
                if (interfaceC692890Qzs != null) {
                    interfaceC692890Qzs.LLZLI(false);
                    return;
                }
                return;
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Qsn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AIGCRecordActivityDelegateComponent aIGCRecordActivityDelegateComponent = this.a;
                    InterfaceC692890Qzs interfaceC692890Qzs2 = (InterfaceC692890Qzs) aIGCRecordActivityDelegateComponent.d.getValue(aIGCRecordActivityDelegateComponent, AIGCRecordActivityDelegateComponent.e[1]);
                    if (interfaceC692890Qzs2 != null) {
                        interfaceC692890Qzs2.LLZLI(false);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0().mt().LIZIZ(this);
        s0().O4().LIZIZ(this);
        s0().lI().LIZIZ(this);
        s0().sy0().LIZIZ(this);
        if (this.a.LIZLLL(InterfaceC688550Qss.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC688550Qss.class, new ALambdaS900S0100000_16(this, 373));
        }
    }

    public AIGCRecordActivityDelegateComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InterfaceC688480Qsl.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
    }

    @Override // X.InterfaceC429690GmK
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        InterfaceC684500QmL interfaceC684500QmL = (InterfaceC684500QmL) findReadyComponent(this, InterfaceC684500QmL.class);
        if (interfaceC684500QmL != null) {
            interfaceC684500QmL.he();
        }
    }
}

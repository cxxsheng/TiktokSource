package com.ss.android.ugc.aweme.tools.infini.moment.component;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C0T60;
import X.C1374980lm9;
import X.C1375010lmC;
import X.C679470QeE;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.InterfaceC1374990lmA;
import X.InterfaceC1375000lmB;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import Y.AObjectS289S0100000_29;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.property.PinchCanvasSwitch;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class InfiniMomentImportGuideComponent extends UISlotComponent<InterfaceC383470Ety, InfiniMomentImportGuideScene, C1374980lm9, C1375010lmC> implements InterfaceC680210QfQ, InterfaceC762870TpS {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680160QfL b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final Lazy e;
    public final Function0<C1374980lm9> f;
    public final Function0<C1375010lmC> g;
    public final C679470QeE h;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.h;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1374980lm9> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1375010lmC> getSceneActions() {
        return this.g;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniMomentImportGuideComponent.class, "gestureApi", "getGestureApi()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniPreviewGestureApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniMomentImportGuideComponent.class, "gestureApiV2", "getGestureApiV2()Lcom/ss/android/ugc/aweme/tools/infini/gestures/InfiniPreviewGestureV2Api;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniMomentImportGuideComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvU5;
        C692300Qyv c692300QyvU52;
        super.onCreate();
        if (!((C0T60) this.e.getValue()).LIZIZ()) {
            getState().LIZ = true;
            ((C0T60) this.e.getValue()).LIZJ();
            if (PinchCanvasSwitch.LIZ()) {
                InterfaceC1375000lmB interfaceC1375000lmB = (InterfaceC1375000lmB) this.c.getValue(this, i[1]);
                if (interfaceC1375000lmB != null && (c692300QyvU52 = interfaceC1375000lmB.u5()) != null) {
                    c692300QyvU52.observe(this, new AObjectS289S0100000_29(this, 59));
                    return;
                }
                return;
            }
            InterfaceC1374990lmA interfaceC1374990lmA = (InterfaceC1374990lmA) this.b.getValue(this, i[0]);
            if (interfaceC1374990lmA == null || (c692300QyvU5 = interfaceC1374990lmA.u5()) == null) {
                return;
            }
            c692300QyvU5.observe(this, new AObjectS289S0100000_29(this, 60));
        }
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        MutableLiveData mutableLiveDataF9;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            show();
            InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.d.getValue(this, i[2]);
            if (infiniWindowsPreviewApi != null && (mutableLiveDataF9 = infiniWindowsPreviewApi.f9()) != null) {
                mutableLiveDataF9.observe(this, new AObjectS289S0100000_29(this, 61));
                return true;
            }
            return true;
        }
        show();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniMomentImportGuideComponent(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZIZ(diContainer, InterfaceC1374990lmA.class);
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC1375000lmB.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(784));
        this.f = AFLambdaS327S0000000_29.get$arr$(694);
        this.g = AFLambdaS327S0000000_29.get$arr$(695);
        this.h = new C679470QeE(AreaType.UNKNOWN, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}

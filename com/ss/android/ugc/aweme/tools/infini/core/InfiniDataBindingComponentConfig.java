package com.ss.android.ugc.aweme.tools.infini.core;

import X.C0SMM;
import X.C0SMP;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.adveditor.ADVEditorSupportEffect;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.vivo.push.BuildConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniDataBindingComponentConfig extends LogicComponent<C0SMP> implements C0SMP, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final String c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniDataBindingComponentConfig.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        s0(new ALambdaS848S0100000_17(this, 497));
        s0(new ALambdaS848S0100000_17(this, 498));
        s0(new ALambdaS848S0100000_17(this, 499));
        s0(new ALambdaS848S0100000_17(this, LivePhotoEditExperiments.DEFAULT));
        s0(new ALambdaS848S0100000_17(this, 501));
        s0(new ALambdaS848S0100000_17(this, 502));
        s0(new ALambdaS848S0100000_17(this, 503));
        s0(new ALambdaS848S0100000_17(this, BuildConfig.VERSION_CODE));
        s0(new ALambdaS848S0100000_17(this, 505));
        s0(new ALambdaS848S0100000_17(this, 491));
        s0(new ALambdaS848S0100000_17(this, 492));
        if (ExtensionKt.LJIIJ()) {
            s0(new ALambdaS848S0100000_17(this, 493));
        }
        s0(new ALambdaS848S0100000_17(this, 494));
        ADVEditorSupportEffect.LIZ.getClass();
        if (ADVEditorSupportEffect.LIZ().LIZJ()) {
            s0(new ALambdaS848S0100000_17(this, 495));
        }
        s0(new ALambdaS848S0100000_17(this, 496));
    }

    public InfiniDataBindingComponentConfig(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C0SMM.class);
        this.c = "InfiniDataBindingComponentConfig";
    }

    public final void s0(Function0<? extends DataBinding> function0) {
        ((C0SMM) this.b.getValue(this, d[0])).yu(function0.invoke());
    }
}

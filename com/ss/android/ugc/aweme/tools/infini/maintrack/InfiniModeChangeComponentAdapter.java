package com.ss.android.ugc.aweme.tools.infini.maintrack;

import X.C0GNE;
import X.C1029210cmS;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730580SeT;
import X.InterfaceC741680SwN;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniModeChangeComponentAdapter extends LogicComponent<C0GNE> implements C0GNE, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final MutableLiveData<InterfaceC741680SwN> b;
    public final InfiniModeChangeComponentAdapter c;
    public final String d;
    public final C680150QfK e;

    @Override // X.C0GNE
    public final LiveData Kg() {
        return this.b;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniModeChangeComponentAdapter.class, "modeChangeApi", "getModeChangeApi()Lcom/ss/android/ugc/aweme/tools/infini/core/mode/ModeChangeApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    public InfiniModeChangeComponentAdapter(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new MutableLiveData<>();
        this.c = this;
        this.d = "InfiniModeChangeComponentAdapter";
        C680150QfK c680150QfKLIZ = C680170QfM.LIZ(diContainer, InterfaceC730580SeT.class);
        this.e = c680150QfKLIZ;
        ((InterfaceC730580SeT) c680150QfKLIZ.getValue(this, f[0])).Kg().observe(this, new C1029210cmS(new ALambdaS901S0100000_17(this, 489)));
    }

    @Override // X.C0GNE
    public final void UR(InterfaceC741680SwN pack, String reason) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(reason, "reason");
        ((InterfaceC730580SeT) this.e.getValue(this, f[0])).El0(pack, reason);
    }
}

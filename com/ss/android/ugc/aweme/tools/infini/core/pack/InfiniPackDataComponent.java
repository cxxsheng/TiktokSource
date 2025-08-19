package com.ss.android.ugc.aweme.tools.infini.core.pack;

import X.C680150QfK;
import X.C680170QfM;
import X.C717750Rys;
import X.C764020TrJ;
import X.C764100TrR;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC717760Ryt;
import X.InterfaceC717770Ryu;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.component.AbsInfiniPackDataComponent;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniPackDataComponent extends AbsInfiniPackDataComponent<InterfaceC717770Ryu> implements InterfaceC717770Ryu, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer e;
    public final InfiniPackDataComponent f;
    public final C680150QfK g;
    public InterfaceC741680SwN h;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniPackDataComponent";
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.bytedance.creationmodel.lite.DataComponent
    public final C717750Rys s0() {
        return (C717750Rys) this.g.getValue(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniPackDataComponent.class, "creationModelManager", "getCreationModelManager()Lcom/bytedance/creationmodel/lite/CreationModelManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniPackDataComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC717770Ryu
    public final void tN0(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        this.h = pack;
    }

    public InfiniPackDataComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.e = diContainer;
        this.f = this;
        this.g = C680170QfM.LIZ(diContainer, C717750Rys.class);
        C680170QfM.LIZ(diContainer, CreationData.class);
    }

    public final void u0(C717750Rys manager, final InterfaceC756950Tfu infProject) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(infProject, "infProject");
        final MutableLiveData mutableLiveData = new MutableLiveData();
        C764100TrR c764100TrR = new C764100TrR();
        new C764020TrJ(mutableLiveData, new ALambdaS848S0100000_17(this, 518), new ALambdaS490S0200000_17(this, (InfiniPackDataComponent) mutableLiveData, (MutableLiveData<InfiniPackData>) 274)).LIZ(c764100TrR);
        InterfaceC717760Ryt interfaceC717760Ryt = new InterfaceC717760Ryt() { // from class: com.ss.android.ugc.aweme.tools.infini.core.pack.InfiniPackDataComponent$init$packFlowBuilder$1
            @Override // X.InterfaceC717760Ryt
            public final C764100TrR build(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                C764100TrR c764100TrR2 = new C764100TrR();
                for (InterfaceC741680SwN interfaceC741680SwN : infProject.LJJIJLIJ()) {
                    if (Intrinsics.areEqual(interfaceC741680SwN.getData().getUuid(), key)) {
                        new C764020TrJ(mutableLiveData, new ALambdaS848S0100000_17(interfaceC741680SwN, 519), new ALambdaS240S0300000_17(interfaceC741680SwN, (InterfaceC741680SwN) this, (InfiniPackDataComponent) mutableLiveData, (MutableLiveData<InfiniPackData>) 123)).LIZ(c764100TrR2);
                        return c764100TrR2;
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        };
        manager.getClass();
        manager.LIZ = c764100TrR;
        manager.LIZIZ = interfaceC717760Ryt;
    }
}

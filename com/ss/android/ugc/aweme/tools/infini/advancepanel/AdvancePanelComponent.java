package com.ss.android.ugc.aweme.tools.infini.advancepanel;

import X.C0TDE;
import X.C0TE8;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429680GmJ;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC761570TnM;
import android.app.Activity;
import android.content.Intent;
import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.publish.settingsmanager.BaseSettingsManager;
import com.ss.android.ugc.aweme.publish.settingsmanager.display.AdvanceSettingsPanel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class AdvancePanelComponent extends LogicComponent<InterfaceC761570TnM> implements InterfaceC680210QfQ, InterfaceC761570TnM, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final Lazy d;
    public final C0TE8 e;
    public final SparseArray<C0TDE> f;
    public final String g;
    public final AdvancePanelComponent h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC429780GmT) this.c.getValue(this, i[1])).ii1().LIZIZ(this.e);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        ((InterfaceC429780GmT) this.c.getValue(this, i[1])).ii1().LIZJ(this.e);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AdvancePanelComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AdvancePanelComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0TE8] */
    public AdvancePanelComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 398));
        this.e = new InterfaceC429680GmJ() { // from class: X.0TE8
            @Override // X.InterfaceC429660GmH
            public final void LLIIII() {
            }

            @Override // X.InterfaceC429660GmH
            public final AbstractC694000R3z getPriority() {
                return C0R40.LIZIZ;
            }

            @Override // X.InterfaceC429680GmJ
            public final boolean onActivityResult(int i2, int i3, Intent intent) {
                C0TDE c0tde = this.a.f.get(i2);
                if (c0tde != null) {
                    c0tde.LIZ(i3, intent);
                    return true;
                }
                return false;
            }
        };
        this.f = new SparseArray<>();
        this.g = "AdvancePanelComponent";
        this.h = this;
    }

    @Override // X.InterfaceC761570TnM
    public final void Vf(Function0<Unit> function0) {
        AdvanceSettingsPanel.Companion companion = AdvanceSettingsPanel.Companion;
        Activity activityLJ = C2274291DtI.LJ(this);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        BaseSettingsManager baseSettingsManager = (BaseSettingsManager) this.d.getValue();
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(function0, (Function0<Unit>) 394);
        companion.getClass();
        AdvanceSettingsPanel.Companion.LIZ((AppCompatActivity) activityLJ, baseSettingsManager, null, aLambdaS886S0100000_2);
    }
}

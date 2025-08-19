package com.ss.android.ugc.aweme.tools.infini.more;

import X.AbstractC1373430lje;
import X.AbstractC2274651Dts;
import X.C1368405Hb;
import X.C425600Gfj;
import X.C425610Gfk;
import X.C679470QeE;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC425630Gfm;
import X.InterfaceC425640Gfn;
import X.InterfaceC680210QfQ;
import X.InterfaceC762870TpS;
import Y.AObjectS282S0100000_9;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class IninfiMoreSettingComponent extends UISlotComponent<InterfaceC425630Gfm, C425600Gfj, C425610Gfk, C1368405Hb> implements InterfaceC680210QfQ, InterfaceC425630Gfm, InterfaceC762870TpS, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680150QfK f;

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "IninfiMoreSettingComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C425610Gfk> getDefaultStates() {
        return new ALambdaS840S0100000_9(this, 489);
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1368405Hb> getSceneActions() {
        return new ALambdaS840S0100000_9(this, 490);
    }

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return new C679470QeE(AreaType.EDITOR_TOP, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }

    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, g[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(IninfiMoreSettingComponent.class, "infiniMoreSettingLogicApi", "getInfiniMoreSettingLogicApi()Lcom/ss/android/ugc/aweme/tools/infini/more/InfiniMoreSettingLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(IninfiMoreSettingComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(IninfiMoreSettingComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IninfiMoreSettingComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.e2l;
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC425640Gfn.class);
        this.e = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            show();
            ((InfiniWindowsPreviewApi) this.e.getValue(this, g[1])).f9().observe(this, new AObjectS282S0100000_9(this, 50));
            return true;
        }
        show();
        return true;
    }
}

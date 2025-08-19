package com.ss.android.ugc.aweme.tools.infini.flow;

import X.C0QV1;
import X.C0QXA;
import X.C0SG4;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC674470QQw;
import X.InterfaceC679710Qec;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class InfiniFlowControlComponent extends LogicComponent<InterfaceC679710Qec> implements InterfaceC679710Qec, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final InfiniFlowControlComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;
    public final FragmentActivity h;
    public final C694510R5y<Unit> i;
    public final String j;

    @Override // X.InterfaceC679710Qec
    public final FragmentActivity getActivity() {
        return this.h;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.j;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC679710Qec
    public final EditStickerAdaptApi Bg1() {
        return (EditStickerAdaptApi) this.e.getValue(this, k[2]);
    }

    @Override // X.InterfaceC679710Qec
    public final C0SG4 ZO0() {
        return (C0SG4) this.d.getValue(this, k[1]);
    }

    @Override // X.InterfaceC679710Qec
    public final CreationData getCreationData() {
        return (CreationData) this.f.getValue(this, k[3]);
    }

    @Override // X.InterfaceC679710Qec
    public final InfiniWindowsPreviewApi ik() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, k[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.i.LJI(Unit.INSTANCE);
    }

    @Override // X.InterfaceC679710Qec
    public final InterfaceC756950Tfu vd0() {
        return (InterfaceC756950Tfu) this.g.getValue(this, k[4]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        InterfaceC674470QQw interfaceC674470QQwLJL = C2268221DjV.LIZ().LJL();
        ALambdaS900S0100000_16 aLambdaS900S0100000_16 = new ALambdaS900S0100000_16(this, 1032);
        C0QV1 c0qv1 = new C0QV1(interfaceC674470QQwLJL);
        aLambdaS900S0100000_16.invoke(c0qv1);
        getLifecycle().addObserver(new C0QXA(c0qv1, this));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniFlowControlComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniFlowControlComponent.class, "dataDiffService", "getDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniFlowControlComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniFlowControlComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniFlowControlComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl5);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public InfiniFlowControlComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, C0SG4.class);
        this.e = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.f = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.h = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.i = new C694510R5y<>();
        this.j = "InfiniFlowControlComponent";
    }
}

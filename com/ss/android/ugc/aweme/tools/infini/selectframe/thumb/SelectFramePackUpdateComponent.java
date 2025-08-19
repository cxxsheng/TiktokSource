package com.ss.android.ugc.aweme.tools.infini.selectframe.thumb;

import X.C0SG4;
import X.C0U8H;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC756950Tfu;
import X.InterfaceC764460Ts1;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class SelectFramePackUpdateComponent extends LogicComponent<InterfaceC764460Ts1> implements InterfaceC764460Ts1, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;
    public final C680150QfK h;
    public final Lazy i;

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
        return this.b;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InterfaceC429780GmT) this.c.getValue(this, j[0])).ii1().LIZIZ((InterfaceC429660GmH) this.i.getValue());
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        ((InterfaceC429780GmT) this.c.getValue(this, j[0])).ii1().LIZJ((InterfaceC429660GmH) this.i.getValue());
        super.onDestroy();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SelectFramePackUpdateComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SelectFramePackUpdateComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SelectFramePackUpdateComponent.class, "infProject", "getInfProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SelectFramePackUpdateComponent.class, "editSlideSlipBottomStickerApi", "getEditSlideSlipBottomStickerApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/EditSlideSlipBottomStickerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SelectFramePackUpdateComponent.class, "infiniSlideGroupApi", "getInfiniSlideGroupApi()Lcom/ss/android/ugc/gamora/editor/effectsticker/InfiniSlideGroupApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SelectFramePackUpdateComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(SelectFramePackUpdateComponent.class, "diffService", "getDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl7);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public SelectFramePackUpdateComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "SelectFramePackUpdateComponent";
        this.c = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.f = C680170QfM.LIZIZ(diContainer, EditSlideSlipBottomStickerApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, C0U8H.class);
        this.h = C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZIZ(diContainer, C0SG4.class);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 762));
    }
}

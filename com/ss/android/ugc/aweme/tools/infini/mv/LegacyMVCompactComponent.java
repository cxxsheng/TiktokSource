package com.ss.android.ugc.aweme.tools.infini.mv;

import X.C0GKN;
import X.C0GU1;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import Y.AObjectS282S0100000_9;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes2.dex */
public final class LegacyMVCompactComponent extends LogicComponent<C0GKN> implements C0GKN, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy<C0GU1> e;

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
    public final void onDestroy() {
        super.onDestroy();
        if (this.e.isInitialized()) {
            this.e.getValue().destroy();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LegacyMVCompactComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LegacyMVCompactComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = f;
        if (!Intrinsics.areEqual(((BaseShortVideoContext) c680150QfK.getValue(this, kPropertyArr[1])).getEditReportModel().getContentType(), "slideshow") || CreationReviewerExtKt.LLIILII((CreationData) this.d.getValue(this, kPropertyArr[1]))) {
            return;
        }
        ((InfiniWindowsPreviewApi) this.c.getValue(this, kPropertyArr[0])).PP0().observe(this, new AObjectS282S0100000_9(this, 52));
    }

    public LegacyMVCompactComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "LegacyMVCompactComponent";
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(802));
    }
}

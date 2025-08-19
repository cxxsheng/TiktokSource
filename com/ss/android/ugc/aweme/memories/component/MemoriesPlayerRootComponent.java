package com.ss.android.ugc.aweme.memories.component;

import X.AbstractC2274651Dts;
import X.C0SKJ;
import X.C1389970mAK;
import X.C1389980mAL;
import X.C2274291DtI;
import X.C442660HHh;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC429660GmH;
import X.InterfaceC429780GmT;
import X.InterfaceC756950Tfu;
import android.os.Bundle;
import android.view.View;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.als.ui.group.UIGroupLogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.data.MemoriesDataCenter;
import com.ss.android.ugc.aweme.memories.utils.MemoriesTimer;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesDataService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class MemoriesPlayerRootComponent extends UIGroupLogicComponent<InfiniBusinessRootApi> implements InfiniBusinessRootApi, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] s;
    public AbstractC2274651Dts j;
    public boolean k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f11219m;
    public final C680150QfK n;
    public final C680150QfK o;
    public final InterfaceC756950Tfu p;
    public final LaunchConfig q;
    public final Lazy r;

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final int A0() {
        return this.f11219m;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.l;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi
    public final Pair<Integer, Integer> getRootSize() {
        AbstractC2274651Dts abstractC2274651Dts = this.j;
        Intrinsics.checkNotNull(abstractC2274651Dts);
        View view = abstractC2274651Dts.getView();
        return TuplesKt.to(Integer.valueOf(view.getWidth()), Integer.valueOf(view.getHeight()));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MemoriesPlayerRootComponent.class, "activityEventDispatchApi", "getActivityEventDispatchApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MemoriesPlayerRootComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        s = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        ((InterfaceC429780GmT) this.n.getValue(this, s[0])).SY().LIZJ((InterfaceC429660GmH) this.r.getValue());
        IMemoriesDataService iMemoriesDataServiceDataService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService();
        String scene = this.q.getScene();
        if (scene == null) {
            scene = "";
        }
        iMemoriesDataServiceDataService.clearScene(scene);
        super.onDestroy();
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        MemoriesTimer.LIZIZ();
        List<Aweme> list = MemoriesDataCenter.LIZ;
        LaunchConfig launchConfig = this.q;
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        MemoriesDataCenter.LJII = launchConfig;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().dataService().prepareScene(C2274291DtI.LJ(this), this.q);
        C442660HHh.LIZLLL(C2274291DtI.LJ(this), new C1389970mAK());
        C442660HHh.LIZJ(C2274291DtI.LJ(this), new C1389980mAL());
        super.onCreate();
        ((InterfaceC429780GmT) this.n.getValue(this, s[0])).SY().LIZIZ((InterfaceC429660GmH) this.r.getValue());
    }

    @Override // com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi
    public final void enableSaveInstanceState(boolean z) {
        this.k = z;
    }

    @Override // com.ss.android.ugc.aweme.services.component.InfiniBusinessRootApi
    public final void saveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (this.k) {
            this.p.LIZ(false);
        }
    }

    @Override // com.bytedance.als.ui.group.UIGroupLogicComponent
    public final void u0(AbstractC2274651Dts childComponentsContainer) {
        Intrinsics.checkNotNullParameter(childComponentsContainer, "childComponentsContainer");
        UIGroupLogicComponent.x0(this, AFLambdaS387S0000000_29.get$arr$(113));
        AlsComponentBuilder alsComponentBuilderT0 = UIGroupLogicComponent.t0(this, new ALambdaS502S0200000_29(childComponentsContainer, this, 45));
        this.j = childComponentsContainer;
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.o.getValue(this, s[1]);
        List<LogicComponent<?>> listLIZLLL = alsComponentBuilderT0.LIZ.LIZLLL();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZLLL) {
            if (obj instanceof C0SKJ) {
                arrayList.add(obj);
            }
        }
        infiniWindowsPreviewApi.jr0(arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoriesPlayerRootComponent(AbstractC2274651Dts parentGroupScene, ObjectContainer diContainer) {
        super(parentGroupScene, diContainer);
        Intrinsics.checkNotNullParameter(parentGroupScene, "parentGroupScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.k = true;
        this.l = "MemoriesPlayerRootComponent";
        this.f11219m = R.layout.__res_0x7f0d2e49;
        this.n = C680170QfM.LIZ(this.b, InterfaceC429780GmT.class);
        this.o = C680170QfM.LIZ(this.b, InfiniWindowsPreviewApi.class);
        this.p = (InterfaceC756950Tfu) this.b.LJII(null, InterfaceC756950Tfu.class);
        this.b.LJII(null, CreationData.class);
        this.q = (LaunchConfig) this.b.LJII(null, LaunchConfig.class);
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 67));
    }
}

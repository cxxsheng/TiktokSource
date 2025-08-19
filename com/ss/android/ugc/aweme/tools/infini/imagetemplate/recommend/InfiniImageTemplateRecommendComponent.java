package com.ss.android.ugc.aweme.tools.infini.imagetemplate.recommend;

import X.C1776250wDM;
import X.C1G59;
import X.C23579095q;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC771530U8e;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.album.ilasdk.ILASDKInitializer;
import com.ss.android.ugc.aweme.port.in.imagetemplate.ImageTemplateRecommendData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes9.dex */
public final class InfiniImageTemplateRecommendComponent extends LogicComponent<InterfaceC771530U8e> implements InterfaceC771530U8e, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final InfiniImageTemplateRecommendComponent b;
    public final MutableLiveData<ImageTemplateRecommendData> c;
    public final C680150QfK d;
    public final C680150QfK e;
    public String f;
    public final Set<String> g;
    public final CompositeDisposable h;
    public final String i;

    @Override // X.InterfaceC771530U8e
    public final MutableLiveData Li() {
        return this.c;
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
        return this.i;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.e.getValue(this, j[1]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        this.f = null;
        this.g.clear();
        this.h.dispose();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniImageTemplateRecommendComponent.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniImageTemplateRecommendComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        C680150QfK c680150QfK = this.d;
        KProperty<?>[] kPropertyArr = j;
        ((InfiniWindowsPreviewApi) c680150QfK.getValue(this, kPropertyArr[0])).Yh().observe(this, new C23579095q(new ALambdaS900S0100000_16(this, 1062)));
        ((InfiniWindowsPreviewApi) this.d.getValue(this, kPropertyArr[0])).Ph().observe(this, new AObjectS286S0100000_16(this, 565));
    }

    @Override // X.InterfaceC771530U8e
    public final void Dt0(Set<String> set) {
        if (set != null && (!set.isEmpty())) {
            this.g.clear();
            this.g.addAll(set);
        } else {
            this.g.clear();
        }
    }

    @Override // X.InterfaceC771530U8e
    public final boolean I20(String str) {
        if (str != null && str.length() != 0 && !this.g.isEmpty() && this.g.contains(str)) {
            return true;
        }
        return false;
    }

    public InfiniImageTemplateRecommendComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = new MutableLiveData<>();
        this.d = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.g = new LinkedHashSet();
        this.h = new CompositeDisposable();
        this.i = "InfiniImageTemplateRecommendComponent";
    }

    public final void s0(Long l) {
        C1G59.LIZLLL(C1776250wDM.LIZIZ, "ImageTemplateRecommend", "initILASDK");
        ILASDKInitializer.LIZ.LIZIZ();
        BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(getLifecycle()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfiniImageTemplateRecommendComponent$tryStartScanImage$1(this, l, null), 2, null);
    }
}

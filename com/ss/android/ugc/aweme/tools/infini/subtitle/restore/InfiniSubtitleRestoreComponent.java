package com.ss.android.ugc.aweme.tools.infini.subtitle.restore;

import X.C0S4W;
import X.C0SMM;
import X.C2274291DtI;
import X.C513030JxS;
import X.C680150QfK;
import X.C680170QfM;
import X.C716340Rwb;
import X.C727830Sa2;
import X.C767150TwM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC719610S4m;
import X.InterfaceC741680SwN;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfiniSubtitleRestoreComponent extends LogicComponent<InterfaceC719610S4m> implements InterfaceC719610S4m, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final InfiniSubtitleRestoreComponent b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final String e;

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
        return this.e;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // X.InterfaceC719610S4m
    public final void Aa() {
        s0(((InfiniWindowsPreviewApi) this.c.getValue(this, f[0])).r5());
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniSubtitleRestoreComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniSubtitleRestoreComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniSubtitleRestoreComponent.class, "dataBindingApi", "getDataBindingApi()Lcom/ss/android/ugc/aweme/tools/infini/core/databinding/InfiniDataBindingApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        ((InfiniWindowsPreviewApi) this.c.getValue(this, f[0])).kP().observe(this, new C513030JxS(new ALambdaS901S0100000_17(this, 657)));
    }

    public InfiniSubtitleRestoreComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = this;
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        C680170QfM.LIZ(diContainer, C0SMM.class);
        this.e = "InfiniSubtitleRestoreComponent";
    }

    public final void s0(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfoStickerModel infoStickerModel = pack.getData().getStickerData().getInfoStickerModel();
        if (infoStickerModel != null) {
            ConcurrentHashMap<String, StickerItemModel> concurrentHashMap = C716340Rwb.LIZIZ;
            C0S4W.LIZ(infoStickerModel, concurrentHashMap);
            pack.getEditor().LJIILJJIL().LIZ().LJIIJJI(new C727830Sa2(new WeakReference(C2274291DtI.LJ(this)), infoStickerModel, concurrentHashMap), C767150TwM.LIZ((CreationData) this.d.getValue(this, f[1])));
        }
    }
}

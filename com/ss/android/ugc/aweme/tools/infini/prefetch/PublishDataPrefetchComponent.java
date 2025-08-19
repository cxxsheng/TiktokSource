package com.ss.android.ugc.aweme.tools.infini.prefetch;

import X.AbstractC758520TiR;
import X.AbstractC758560TiV;
import X.C0SG4;
import X.C0TXP;
import X.C512960JxL;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C756720TfX;
import X.C756760Tfb;
import X.C758370TiC;
import X.C758540TiT;
import X.C758550TiU;
import X.C767150TwM;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC748630TIc;
import X.InterfaceC756950Tfu;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class PublishDataPrefetchComponent extends LogicComponent<InterfaceC748630TIc> implements InterfaceC680210QfQ, InterfaceC748630TIc, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public boolean f;
    public final String g;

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
        return this.g;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onStart() {
        super.onStart();
        this.f = false;
    }

    @Override // X.InterfaceC748630TIc
    public final void Yp0() {
        C758540TiT.LIZ.onEditPageEvent(getCreationData(), new AbstractC758520TiR() { // from class: X.0TiQ
        });
    }

    public final CreationData getCreationData() {
        return (CreationData) this.b.getValue(this, h[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        if (!this.f) {
            C758540TiT.LIZ.LIZ(getCreationData());
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        LiveData<Long> liveDataYh;
        super.onCreate();
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.d.getValue(this, h[2]);
        if (infiniWindowsPreviewApi != null && (liveDataYh = infiniWindowsPreviewApi.Yh()) != null) {
            liveDataYh.observe(this, new C512960JxL(new ALambdaS902S0100000_18(this, 738)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishDataPrefetchComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PublishDataPrefetchComponent.class, "infiniProject", "getInfiniProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PublishDataPrefetchComponent.class, "windowsPreviewApi", "getWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PublishDataPrefetchComponent.class, "infiniDataDiffService", "getInfiniDataDiffService()Lcom/ss/android/ugc/aweme/port/in/edit/InfiniDataDiffService;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PublishDataPrefetchComponent.class, "payloadApi", "getPayloadApi()Lcom/ss/android/ugc/aweme/payload/PayloadApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC748630TIc
    public final void hj() {
        C0SG4 c0sg4;
        C0SG4 c0sg42;
        this.f = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (InterfaceC741680SwN interfaceC741680SwN : ((InterfaceC756950Tfu) this.c.getValue(this, h[1])).LJJIJLIJ()) {
            if (EditorNextStepOpt.LIZ().getDataPrefetchDataDiffOpt()) {
                if (interfaceC741680SwN.getData().getEditedData().getHasEditedFromStage() && (c0sg42 = (C0SG4) this.e.getValue(this, h[3])) != null && c0sg42.LIZIZ(interfaceC741680SwN.getData(), DataDiff$Stage.INIT, C756720TfX.LIZIZ)) {
                    arrayList.add(interfaceC741680SwN.getData().getUuid());
                }
            } else {
                C0SG4 c0sg43 = (C0SG4) this.e.getValue(this, h[3]);
                if (c0sg43 != null && c0sg43.LIZIZ(interfaceC741680SwN.getData(), DataDiff$Stage.INIT, C756720TfX.LIZIZ)) {
                    arrayList.add(interfaceC741680SwN.getData().getUuid());
                }
            }
            if (C767150TwM.LIZIZ(getCreationData()) && (c0sg4 = (C0SG4) this.e.getValue(this, h[3])) != null && c0sg4.LIZIZ(interfaceC741680SwN.getData(), DataDiff$Stage.COVER_COMPILE_OPT, C756760Tfb.LIZIZ)) {
                arrayList2.add(interfaceC741680SwN.getData().getUuid());
            }
        }
        C758540TiT c758540TiT = C758540TiT.LIZ;
        CreationData creationData = getCreationData();
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        C758370TiC c758370TiC = C758540TiT.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareGoPublish: ");
        sb.append(creationData.getEditContextModel().getCreationId());
        sb.append(',');
        sb.append(arrayList.size());
        c758370TiC.LIZ(StringBuilderCache.release(sb));
        C758550TiU c758550TiULIZIZ = c758540TiT.LIZIZ(creationData);
        if (c758550TiULIZIZ != null) {
            Iterator<T> it = c758550TiULIZIZ.LIZIZ.iterator();
            while (it.hasNext()) {
                ((AbstractC758560TiV) it.next()).LIZIZ(creationData, arrayList, arrayList2);
            }
        }
    }

    public PublishDataPrefetchComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.e = C680170QfM.LIZIZ(diContainer, C0SG4.class);
        this.g = "PublishDataPrefetchComponent";
        C680170QfM.LIZIZ(diContainer, C0TXP.class);
    }
}

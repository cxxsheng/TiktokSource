package com.ss.android.ugc.aweme.shortvideo.ui.common.components.checkpoint;

import X.C0SRB;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C759820TkX;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC701680RXn;
import X.InterfaceC748370THc;
import X.InterfaceC759760TkR;
import Y.AObjectS287S0100000_17;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CheckPointComponent extends LogicComponent<InterfaceC759760TkR> implements InterfaceC759760TkR, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final CheckPointComponent e;
    public CreationData f;
    public final Lazy g;
    public final String h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.h;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // X.InterfaceC759760TkR
    public final void I50() {
        String creationId;
        EditContextModel editContextModel;
        CreationData creationData;
        CreationData creationData2 = this.f;
        if (creationData2 == null || Integer.valueOf(creationData2.getRestoreType()) == null || ((creationData = this.f) != null && creationData.getRestoreType() == 0)) {
            InterfaceC701680RXn interfaceC701680RXnLJJJJJ = C2268221DjV.LIZ().LJJJJJ();
            CreationData creationData3 = this.f;
            if (creationData3 != null && (editContextModel = creationData3.getEditContextModel()) != null) {
                creationId = editContextModel.getCreationId();
            } else {
                creationId = null;
            }
            interfaceC701680RXnLJJJJJ.saveInfiniCheckPoint(creationData3, creationId, 5, null);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        CreationData creationData = this.f;
        if (creationData != null && CreationReviewerExtKt.i(creationData)) {
            C2268221DjV.LIZ().LJJJJJ().clearCheckPoint();
            C759820TkX c759820TkX = (C759820TkX) this.c.getValue(this, i[2]);
            Object value = this.g.getValue();
            if (value != null) {
                if (c759820TkX.LJFF.contains(value)) {
                    c759820TkX.LJFF.remove(value);
                    return;
                }
                return;
            }
            c759820TkX.getClass();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CheckPointComponent.class, "publishPrefMobApi", "getPublishPrefMobApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/publishprefmob/PublishPrefMobApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CheckPointComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CheckPointComponent.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CheckPointComponent.class, "componentsLoadConditions", "getComponentsLoadConditions()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/ComponentLoadConditions;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws UnsupportedBranchException {
        super.onCreate();
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = i;
        PublishData publishData = ((PublishPageParams) c680150QfK.getValue(this, kPropertyArr[1])).a;
        if (!(publishData instanceof EditModelPublishData)) {
            if (publishData instanceof CreationDataPublishData) {
                CreationData creationData = ((CreationDataPublishData) publishData).getCreationData();
                this.f = creationData;
                if (CreationReviewerExtKt.i(creationData)) {
                    C759820TkX c759820TkX = (C759820TkX) this.c.getValue(this, kPropertyArr[2]);
                    Object value = this.g.getValue();
                    if (value != null) {
                        if (!c759820TkX.LJFF.contains(value)) {
                            c759820TkX.LJFF.add(value);
                        }
                    } else {
                        c759820TkX.getClass();
                    }
                    ((C0SRB) this.d.getValue(this, kPropertyArr[3])).LIZ.observe(this, new AObjectS287S0100000_17(this, 39));
                    return;
                }
                I50();
                return;
            }
            throw new IllegalStateException();
        }
        ((EditModelPublishData) publishData).getEditModel();
        throw new UnsupportedBranchException();
    }

    public CheckPointComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        C680170QfM.LIZIZ(diContainer, InterfaceC748370THc.class);
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZ(diContainer, C759820TkX.class);
        this.d = C680170QfM.LIZ(diContainer, C0SRB.class);
        this.e = this;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 220));
        this.h = "CheckPointComponent";
    }
}

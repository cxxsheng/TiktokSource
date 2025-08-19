package com.ss.android.ugc.aweme.tools.infini.adjust;

import X.C03N9;
import X.C1368150lb8;
import X.C1368180lbB;
import X.C1748690vUu;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC1369110lcg;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC771650U8q;
import androidx.lifecycle.LiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class AdjustmentRestoreComponent extends LogicComponent<InterfaceC771650U8q> implements InterfaceC771650U8q, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "AdjustmentRestoreComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final CreationData getCreationData() {
        return (CreationData) this.d.getValue(this, f[2]);
    }

    public final InfiniWindowsPreviewApi s0() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, f[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        LiveData<Long> liveDataYh = s0().Yh();
        if (liveDataYh != null) {
            liveDataYh.observe(this, new C03N9(new ALambdaS913S0100000_29(this, 603)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AdjustmentRestoreComponent.class, "windowPreviewApi", "getWindowPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AdjustmentRestoreComponent.class, "project", "getProject()Lcom/ss/android/ugc/aweme/tools/infini/core/InfiniProject;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AdjustmentRestoreComponent.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AdjustmentRestoreComponent.class, "adjustmentApi", "getAdjustmentApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public AdjustmentRestoreComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC756950Tfu.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC1369110lcg.class);
    }

    @Override // X.InterfaceC771650U8q
    public final void J50(InterfaceC741680SwN interfaceC741680SwN) {
        List<AdjustmentData> adjustmentDataList;
        if (interfaceC741680SwN == null) {
            interfaceC741680SwN = s0().r5();
        }
        if (InfiniPackDataReviewerExtKt.LJJJJI(interfaceC741680SwN.getData())) {
            C1368180lbB.LIZIZ("AdjustmentRestoreComponent slotToTrack: isAdjustmentAppliedSeparately , return ");
            return;
        }
        if (C1748690vUu.LIZIZ(interfaceC741680SwN.getEditor().LJIIIZ().LJLJI())) {
            C1368180lbB.LIZIZ("AdjustmentRestoreComponent slotToTrack: already track , return ");
            return;
        }
        if (!interfaceC741680SwN.getEditor().LIZJ().LJJLIIIJLJLI().isEmpty()) {
            List<SlotAdjustment> listLIZ = C1368150lb8.LIZ(interfaceC741680SwN.getData().getSlotAdjustment());
            C1368180lbB.LIZIZ("AdjustmentRestoreComponent slotToTrack: 清空slot ");
            interfaceC741680SwN.getEditor().LIZJ().LJJJ();
            interfaceC741680SwN.getData().getSlotAdjustment().clear();
            SlotAdjustment slotAdjustment = (SlotAdjustment) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
            if (slotAdjustment != null && (adjustmentDataList = slotAdjustment.getAdjustmentDataList()) != null) {
                for (AdjustmentData adjustmentData : adjustmentDataList) {
                    C1368180lbB.LIZIZ("AdjustmentRestoreComponent slotToTrack: 重新把调节添加到独立轨道上 ");
                    InterfaceC1369110lcg interfaceC1369110lcg = (InterfaceC1369110lcg) this.e.getValue(this, f[3]);
                    if (interfaceC1369110lcg != null) {
                        interfaceC1369110lcg.iH(interfaceC741680SwN, adjustmentData, true);
                    }
                }
            }
        }
        getCreationData().getEditorData().getAdjustmentData().setSlotToTrack(true);
    }

    @Override // X.InterfaceC771650U8q
    public final void hG(InterfaceC741680SwN interfaceC741680SwN) {
        List<AdjustmentData> adjustmentDataList;
        if (interfaceC741680SwN == null) {
            interfaceC741680SwN = s0().r5();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdjustmentRestoreComponent trackToSlot: ");
        sb.append(getCreationData().getEditorData().getAdjustmentData().getSlotToTrack());
        sb.append(' ');
        C1368180lbB.LIZIZ(StringBuilderCache.release(sb));
        if (!interfaceC741680SwN.getEditor().LIZJ().LJJLIIIJLJLI().isEmpty()) {
            C1368180lbB.LIZIZ("AdjustmentRestoreComponent slotToTrack: already slot , return ");
            return;
        }
        if (getCreationData().getEditorData().getAdjustmentData().getSlotToTrack() && C1748690vUu.LIZIZ(interfaceC741680SwN.getEditor().LJIIIZ().LJLJI())) {
            List<SlotAdjustment> listLIZ = C1368150lb8.LIZ(interfaceC741680SwN.getData().getSlotAdjustment());
            C1368180lbB.LIZIZ("AdjustmentRestoreComponent trackToSlot: 移除轨道 ");
            InterfaceC1369110lcg interfaceC1369110lcg = (InterfaceC1369110lcg) this.e.getValue(this, f[3]);
            if (interfaceC1369110lcg != null) {
                interfaceC1369110lcg.S41(interfaceC741680SwN);
            }
            interfaceC741680SwN.getData().getSlotAdjustment().clear();
            C1368180lbB.LIZIZ("AdjustmentRestoreComponent trackToSlot: 加到slot上 ");
            SlotAdjustment slotAdjustment = (SlotAdjustment) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
            if (slotAdjustment != null && (adjustmentDataList = slotAdjustment.getAdjustmentDataList()) != null) {
                for (AdjustmentData adjustmentData : adjustmentDataList) {
                    InterfaceC1369110lcg interfaceC1369110lcg2 = (InterfaceC1369110lcg) this.e.getValue(this, f[3]);
                    if (interfaceC1369110lcg2 != null) {
                        interfaceC1369110lcg2.T91(interfaceC741680SwN, adjustmentData);
                    }
                }
            }
        }
        getCreationData().getEditorData().getAdjustmentData().setSlotToTrack(false);
    }
}

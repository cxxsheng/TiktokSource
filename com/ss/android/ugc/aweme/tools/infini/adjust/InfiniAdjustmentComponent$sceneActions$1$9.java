package com.ss.android.ugc.aweme.tools.infini.adjust;

import X.C0SPH;
import X.C1368180lbB;
import X.C1369130lci;
import X.C1369140lcj;
import X.C1369150lck;
import X.C2274291DtI;
import X.C677850Qbc;
import X.C712910Rr4;
import X.InterfaceC1386040m3z;
import X.InterfaceC732090Sgu;
import X.InterfaceC741680SwN;
import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bean.ShowEditorFrom;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor;
import defpackage.b2;
import defpackage.c2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniAdjustmentComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniAdjustmentComponent$sceneActions$1$9(Object obj) {
        super(0, obj, InfiniAdjustmentComponent.class, "onRightBottomBtnClicked", "onRightBottomBtnClicked()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        SlotAdjustment slotAdjustment;
        ArrayList arrayList;
        PackEditorRuntime editor;
        IAdjustmentEditor iAdjustmentEditorLIZJ;
        PackEditorRuntime editor2;
        IAdjustmentEditor iAdjustmentEditorLIZJ2;
        C712910Rr4 c712910Rr4LIZIZ;
        String name;
        InfiniPackData data;
        List<SlotAdjustment> slotAdjustment2;
        InfiniPackData data2;
        List<SlotAdjustment> slotAdjustment3;
        Object next;
        InfiniAdjustmentComponent infiniAdjustmentComponent = (InfiniAdjustmentComponent) this.receiver;
        if (!infiniAdjustmentComponent.x) {
            c2 c2Var = infiniAdjustmentComponent.y;
            if (!Intrinsics.areEqual(c2Var, C1369130lci.LIZ) && !Intrinsics.areEqual(c2Var, C1369150lck.LIZ)) {
                if (Intrinsics.areEqual(c2Var, C1369140lcj.LIZ)) {
                    CreativeMonitorExperiment.LJII("click_filter_segmented_entrance", new ALambdaS901S0100000_17(infiniAdjustmentComponent, 275));
                    infiniAdjustmentComponent.pause();
                    infiniAdjustmentComponent.T0();
                    InterfaceC1386040m3z interfaceC1386040m3z = infiniAdjustmentComponent.G;
                    if (interfaceC1386040m3z != null) {
                        interfaceC1386040m3z.dismiss();
                    }
                    C0SPH c0sphB0 = infiniAdjustmentComponent.B0();
                    if (c0sphB0 != null) {
                        c0sphB0.XB0(ShowEditorFrom.FILTER_PANEL);
                        return;
                    }
                    return;
                }
                return;
            }
            infiniAdjustmentComponent.pause();
            String strD0 = infiniAdjustmentComponent.D0();
            if (strD0 != null) {
                InterfaceC741680SwN interfaceC741680SwN = infiniAdjustmentComponent.u;
                if (interfaceC741680SwN != null && (data2 = interfaceC741680SwN.getData()) != null && (slotAdjustment3 = data2.getSlotAdjustment()) != null) {
                    Iterator<T> it = slotAdjustment3.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((SlotAdjustment) next).getSlotId(), strD0)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    slotAdjustment = (SlotAdjustment) next;
                } else {
                    slotAdjustment = null;
                }
                InterfaceC741680SwN interfaceC741680SwN2 = infiniAdjustmentComponent.u;
                if (interfaceC741680SwN2 != null && (data = interfaceC741680SwN2.getData()) != null && (slotAdjustment2 = data.getSlotAdjustment()) != null) {
                    arrayList = new ArrayList();
                    for (Object obj : slotAdjustment2) {
                        if (!Intrinsics.areEqual(((SlotAdjustment) obj).getSlotId(), strD0)) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (slotAdjustment != null) {
                    if (arrayList != null) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            SlotAdjustment slotAdjustment4 = (SlotAdjustment) it2.next();
                            if (((Boolean) FixAdjustmentApplyAllBug.LIZ.getValue()).booleanValue()) {
                                List<AdjustmentData> adjustmentDataList = slotAdjustment.getAdjustmentDataList();
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(adjustmentDataList, 10));
                                for (AdjustmentData adjustmentData : adjustmentDataList) {
                                    arrayList2.add(adjustmentData.copy(adjustmentData.filterBean, adjustmentData.intensity, adjustmentData.f68default, adjustmentData.slideTypeDoubleDirection, adjustmentData.state, adjustmentData.cancel));
                                }
                                List<AdjustmentData> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                                String slotId = slotAdjustment4.getSlotId();
                                InterfaceC741680SwN interfaceC741680SwN3 = infiniAdjustmentComponent.u;
                                if (interfaceC741680SwN3 != null && (editor = interfaceC741680SwN3.getEditor()) != null && (iAdjustmentEditorLIZJ = editor.LIZJ()) != null) {
                                    iAdjustmentEditorLIZJ.LJIL(slotId);
                                    for (AdjustmentData adjustmentData2 : mutableList) {
                                        C712910Rr4 c712910Rr4LIZIZ2 = b2.LIZIZ(adjustmentData2.getFilterBean(), adjustmentData2.getIntensity());
                                        if (c712910Rr4LIZIZ2 != null) {
                                            iAdjustmentEditorLIZJ.LLIIIZ(slotId, c712910Rr4LIZIZ2);
                                        }
                                    }
                                }
                                slotAdjustment4.setAdjustmentDataList(mutableList);
                            } else {
                                List<AdjustmentData> adjustmentDataList2 = slotAdjustment.getAdjustmentDataList();
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(adjustmentDataList2, 10));
                                for (AdjustmentData adjustmentData3 : adjustmentDataList2) {
                                    arrayList3.add(adjustmentData3.copy(adjustmentData3.filterBean, adjustmentData3.intensity, adjustmentData3.f68default, adjustmentData3.slideTypeDoubleDirection, adjustmentData3.state, adjustmentData3.cancel));
                                }
                                slotAdjustment4.setAdjustmentDataList(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
                                List<AdjustmentData> adjustmentDataList3 = slotAdjustment4.getAdjustmentDataList();
                                StringBuilder sb = new StringBuilder("[updateSlotAdjustmentList] list = ");
                                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(adjustmentDataList3, 10));
                                Iterator<T> it3 = adjustmentDataList3.iterator();
                                while (it3.hasNext()) {
                                    FilterBean filterBean = ((AdjustmentData) it3.next()).getFilterBean();
                                    if (filterBean != null) {
                                        name = filterBean.getName();
                                    } else {
                                        name = null;
                                    }
                                    arrayList4.add(name);
                                }
                                sb.append(arrayList4);
                                C1368180lbB.LIZIZ(sb.toString());
                                List<InterfaceC732090Sgu> listLLJ = infiniAdjustmentComponent.N0().r5().getEditor().LJIIJ().LLJ();
                                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLJ, 10));
                                Iterator<T> it4 = listLLJ.iterator();
                                while (it4.hasNext()) {
                                    arrayList5.add(((InterfaceC732090Sgu) it4.next()).LJJIJIIJI());
                                }
                                for (AdjustmentData adjustmentData4 : adjustmentDataList3) {
                                    InterfaceC741680SwN interfaceC741680SwN4 = infiniAdjustmentComponent.u;
                                    if (interfaceC741680SwN4 != null && (editor2 = interfaceC741680SwN4.getEditor()) != null && (iAdjustmentEditorLIZJ2 = editor2.LIZJ()) != null && (c712910Rr4LIZIZ = b2.LIZIZ(adjustmentData4.getFilterBean(), adjustmentData4.getIntensity())) != null) {
                                        iAdjustmentEditorLIZJ2.LLILLL(arrayList5, c712910Rr4LIZIZ);
                                    }
                                }
                            }
                        }
                    }
                    infiniAdjustmentComponent.u0();
                    infiniAdjustmentComponent.x0();
                }
            }
            infiniAdjustmentComponent.f13129t.setValue(Boolean.TRUE);
            Activity activityLJ = C2274291DtI.LJ(infiniAdjustmentComponent);
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = C2274291DtI.LJ(infiniAdjustmentComponent).getResources().getString(R.string.__res_0x7f114e43);
            CreativeStyleToastFactory.LIZ(activityLJ, c677850Qbc).show();
            CreativeMonitorExperiment.LJII("apply_video", new ALambdaS901S0100000_17(infiniAdjustmentComponent, 274));
        }
    }
}

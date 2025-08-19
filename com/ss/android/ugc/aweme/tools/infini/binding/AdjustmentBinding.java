package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C1368180lbB;
import X.C680160QfL;
import X.C680170QfM;
import X.C712910Rr4;
import X.InterfaceC1369110lcg;
import X.InterfaceC741680SwN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.infini.SlotAdjustment;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class AdjustmentBinding extends BaseDataBinding {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final DataBindingBizType b;
    public final C680160QfL c;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final DataBindingBizType getBizType() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AdjustmentBinding.class, "adjustmentApi", "getAdjustmentApi()Lcom/ss/android/ugc/aweme/tools/infini/adjust/InfiniAdjustmentApi;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public AdjustmentBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_ADJUSTMENT;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC1369110lcg.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        IAdjustmentEditor iAdjustmentEditorLIZJ = pack.getEditor().LIZJ();
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iAdjustmentEditorLIZJ.LJFF(nLEModelLJIIIZ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZJ(InterfaceC741680SwN pack) {
        Integer numValueOf;
        String name;
        Object next;
        boolean slideTypeDoubleDirection;
        FilterBean filterBean;
        Object objCreateFailure;
        int iIntValue;
        String string;
        Intrinsics.checkNotNullParameter(pack, "pack");
        pack.getData().getSlotAdjustment().clear();
        for (Map.Entry<String, List<C712910Rr4>> entry : pack.getEditor().LIZJ().LJJLIIIJLJLI().entrySet()) {
            List<SlotAdjustment> slotAdjustment = pack.getData().getSlotAdjustment();
            String key = entry.getKey();
            List<C712910Rr4> value = entry.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            for (C712910Rr4 c712910Rr4 : value) {
                Iterator it = ((ArrayList) C1368180lbB.LIZ).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        FilterBean filterBean2 = ((AdjustmentData) next).getFilterBean();
                        if (filterBean2 != null) {
                            string = Integer.valueOf(filterBean2.getId()).toString();
                        } else {
                            string = null;
                        }
                        if (Intrinsics.areEqual(string, c712910Rr4.LJFF)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                AdjustmentData adjustmentData = (AdjustmentData) next;
                if (adjustmentData != null) {
                    slideTypeDoubleDirection = adjustmentData.getSlideTypeDoubleDirection();
                } else {
                    slideTypeDoubleDirection = false;
                }
                AdjustmentData adjustmentData2 = new AdjustmentData(null, 0.0f, 0.0f, slideTypeDoubleDirection, FilterState.FILTER_STATE_UNKNOWN, false);
                if (adjustmentData == null || (filterBean = adjustmentData.getFilterBean()) == null) {
                    filterBean = new FilterBean();
                    filterBean.setName(c712910Rr4.LJIIJ);
                    try {
                        String str = c712910Rr4.LJFF;
                        if (str != null) {
                            objCreateFailure = NumberOperationKt.toInt(str);
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.bin1.adj3", "tadj3neone", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Integer num = (Integer) objCreateFailure;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    filterBean.setId(iIntValue);
                    filterBean.setFilterFolder(c712910Rr4.LJ);
                    filterBean.setFilterFilePath(c712910Rr4.LJ);
                    filterBean.setResId(c712910Rr4.LJI);
                }
                adjustmentData2.setFilterBean(filterBean);
                adjustmentData2.setIntensity(c712910Rr4.LJIIIZ);
                adjustmentData2.setState(FilterState.FILTER_STATE_DOWNLOAD_SUCCESS);
                arrayList.add(adjustmentData2);
            }
            slotAdjustment.add(new SlotAdjustment(key, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList)));
        }
        Iterator<T> it2 = pack.getData().getSlotAdjustment().iterator();
        while (it2.hasNext()) {
            for (AdjustmentData adjustmentData3 : ((SlotAdjustment) it2.next()).getAdjustmentDataList()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("adjustmentEditorImpl reloadModel: slot==> ");
                FilterBean filterBean3 = adjustmentData3.getFilterBean();
                if (filterBean3 != null) {
                    numValueOf = Integer.valueOf(filterBean3.getId());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" name:");
                FilterBean filterBean4 = adjustmentData3.getFilterBean();
                if (filterBean4 != null) {
                    name = filterBean4.getName();
                } else {
                    name = null;
                }
                sb.append(name);
                sb.append(' ');
                sb.append(adjustmentData3.getIntensity());
                StringBuilderCache.release(sb);
            }
        }
        InterfaceC1369110lcg interfaceC1369110lcg = (InterfaceC1369110lcg) this.c.getValue(this, d[0]);
        if (interfaceC1369110lcg != null) {
            interfaceC1369110lcg.Nw0(pack);
        }
    }
}

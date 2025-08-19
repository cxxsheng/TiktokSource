package com.ss.android.ugc.aweme.tools.infini.filter;

import X.C0R7Z;
import X.C0SYF;
import X.C2268221DjV;
import X.C712910Rr4;
import X.InterfaceC741680SwN;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.AdvKevaHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creative.FilterModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes10.dex */
public final class FilterExtKt {
    public static final boolean LJII(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        if ((!interfaceC741680SwN.getData().getFilterList().isEmpty()) && !LJFF(interfaceC741680SwN)) {
            return true;
        }
        return false;
    }

    public static final String LIZJ(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        return SequencesKt___SequencesKt.joinToString$default(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(interfaceC741680SwN.getData().getFilterList()), AFLambdaS373S0000000_17.get$arr$(172))), AFLambdaS353S0000000_1.get$arr$(433)), null, null, null, 0, null, null, 63, null);
    }

    public static final String LIZLLL(InterfaceC741680SwN interfaceC741680SwN) {
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        return SequencesKt___SequencesKt.joinToString$default(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(interfaceC741680SwN.getData().getFilterList()), AFLambdaS373S0000000_17.get$arr$(173))), AFLambdaS353S0000000_1.get$arr$(434)), null, null, null, 0, null, null, 63, null);
    }

    public static final FilterBean LJIIIIZZ(FilterModel filterModel) {
        Intrinsics.checkNotNullParameter(filterModel, "<this>");
        C0R7Z c0r7zLJIIL = C2268221DjV.LIZ().LJJZZI().LJI().LJIIL();
        String editFilterId = filterModel.getEditFilterId();
        if (editFilterId == null) {
            editFilterId = "";
        }
        FilterBean filterBeanLJFF = C0SYF.LJFF(c0r7zLJIIL, editFilterId);
        if (filterBeanLJFF != null) {
            return filterBeanLJFF;
        }
        List list = (List) C2268221DjV.LIZ().LJJZZI().LJI().LJIIL().C9().getValue();
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(String.valueOf(((FilterBean) next).getId()), filterModel.getEditFilterId())) {
                obj = next;
                break;
            }
        }
        return (FilterBean) obj;
    }

    public static final String LIZ(CreationData creationData) throws IOException {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : creationData.getEditorData().getPackData()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfiniPackData infiniPackData = (InfiniPackData) obj;
            FilterModel filterModel = infiniPackData.getFilterModel();
            if (filterModel != null) {
                arrayList.add(filterModel);
            }
            arrayList.addAll(infiniPackData.getFilterList());
            String strJoinToString$default = SequencesKt___SequencesKt.joinToString$default(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(arrayList), AFLambdaS373S0000000_17.get$arr$(170))), AFLambdaS353S0000000_1.get$arr$(431)), null, null, null, 0, null, null, 63, null);
            if (i > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(',');
                sb2.append(strJoinToString$default);
                sb.append(StringBuilderCache.release(sb2));
            } else {
                sb.append(strJoinToString$default);
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZIZ(CreationData creationData) throws IOException {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : creationData.getEditorData().getPackData()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfiniPackData infiniPackData = (InfiniPackData) obj;
            FilterModel filterModel = infiniPackData.getFilterModel();
            if (filterModel != null) {
                arrayList.add(filterModel);
            }
            arrayList.addAll(infiniPackData.getFilterList());
            String strJoinToString$default = SequencesKt___SequencesKt.joinToString$default(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(arrayList), AFLambdaS373S0000000_17.get$arr$(171))), AFLambdaS353S0000000_1.get$arr$(432)), null, null, null, 0, null, null, 63, null);
            if (i > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(',');
                sb2.append(strJoinToString$default);
                sb.append(StringBuilderCache.release(sb2));
            } else {
                sb.append(strJoinToString$default);
            }
            i = i2;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final boolean LJFF(InterfaceC741680SwN interfaceC741680SwN) {
        String selectedFilterResId;
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        InfiniPackData data = interfaceC741680SwN.getData();
        List<FilterModel> filterList = data.getFilterList();
        if (!filterList.isEmpty()) {
            if (interfaceC741680SwN.getEditor().LJIIJ().getClipCount() != filterList.size()) {
                return false;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterList, 10));
            Iterator<T> it = filterList.iterator();
            while (it.hasNext()) {
                arrayList.add(((FilterModel) it.next()).getSelectedFilterResId());
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (it2.next() == null) {
                        return false;
                    }
                }
            }
            if (interfaceC741680SwN.getEditor().LJIIJ().getClipCount() == filterList.size()) {
                int size = filterList.size();
                for (int i = 0; i < size; i++) {
                    if (!Intrinsics.areEqual(filterList.get(i).getSelectedFilterResId(), filterList.get(0).getSelectedFilterResId()) || !Intrinsics.areEqual(filterList.get(i).getFilterIntensity(), filterList.get(0).getFilterIntensity())) {
                        return false;
                    }
                }
            }
            return true;
        }
        FilterModel filterModel = data.getFilterModel();
        if (filterModel != null) {
            selectedFilterResId = filterModel.getSelectedFilterResId();
        } else {
            selectedFilterResId = null;
        }
        return StringExtKt.isNotNullOrEmpty(selectedFilterResId);
    }

    public static final boolean LJI(C712910Rr4 c712910Rr4, C712910Rr4 params) {
        Intrinsics.checkNotNullParameter(c712910Rr4, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!Intrinsics.areEqual(c712910Rr4.LIZIZ, params.LIZIZ) || !Intrinsics.areEqual(c712910Rr4.LJFF, params.LJFF) || c712910Rr4.LJIIIZ != params.LJIIIZ || !Intrinsics.areEqual(c712910Rr4.LJ, params.LJ)) {
            return false;
        }
        return true;
    }

    public static final FilterModel LJIIIZ(FilterBean filterBean, float f) {
        boolean z;
        Intrinsics.checkNotNullParameter(filterBean, "<this>");
        if (CreationModelRefactor.LIZ()) {
            int iLJII = C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL());
            String strValueOf = String.valueOf(filterBean.getId());
            String enName = filterBean.getEnName();
            return new FilterModel(strValueOf, Boolean.TRUE, Float.valueOf(f), null, iLJII, filterBean.getResId(), enName, null, null);
        }
        FilterModel filterModel = new FilterModel(null, null, null, null, 0, null, null, null, null);
        filterModel.setFilter(C0SYF.LJII(filterBean, C2268221DjV.LIZ().LJJZZI().LJI().LJIIL()));
        filterModel.setEditFilterId(String.valueOf(filterBean.getId()));
        String enName2 = filterBean.getEnName();
        if (enName2 != null) {
            filterModel.setEditFilterLabel(enName2);
        }
        filterModel.setSelectedFilterResId(filterBean.getResId());
        if (filterModel.getEditFilterId() != null) {
            z = true;
        } else {
            z = false;
        }
        filterModel.setEditedWithLightingFilter(Boolean.valueOf(z));
        filterModel.setFilterIntensity(Float.valueOf(f));
        return filterModel;
    }

    public static final float LJ(InterfaceC741680SwN interfaceC741680SwN, FilterBean filterBean, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(interfaceC741680SwN, "<this>");
        if (filterBean == null) {
            return 0.8f;
        }
        if (str == null) {
            str = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
        }
        Iterator<T> it = interfaceC741680SwN.getData().getFilterList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((FilterModel) next).getSlotId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        FilterModel filterModel = (FilterModel) next;
        if (filterModel != null && Intrinsics.areEqual(filterModel.getEditFilterId(), String.valueOf(filterBean.getId())) && filterModel.getFilterIntensity() != null) {
            Float filterIntensity = filterModel.getFilterIntensity();
            Intrinsics.checkNotNull(filterIntensity);
            return filterIntensity.floatValue();
        }
        Lazy lazy = AdvKevaHelper.LIZ;
        float fLIZIZ = AdvKevaHelper.LIZIZ(String.valueOf(filterBean.getId()));
        if (fLIZIZ < 0.0f) {
            return 0.8f;
        }
        return fLIZIZ;
    }
}

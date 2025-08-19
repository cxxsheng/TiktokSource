package com.bytedance.android.window.shop.repository.tab.datasource.mapping;

import X.C0NRB;
import X.C606810NkK;
import X.C606840NkN;
import X.C606850NkO;
import X.C606860NkP;
import X.C606900NkT;
import X.C606990Nkc;
import X.C607180Nkv;
import X.C607270Nl4;
import X.C607370NlE;
import X.C608290Nmi;
import X.C608310Nmk;
import X.C610750Nqg;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListStyleDTO;
import com.bytedance.android.window.shop.repository.tab.entity.WindowChildCategoryVO;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public /* synthetic */ class WindowDataMapper$customSingleTransformers$2 extends FunctionReferenceImpl implements Function1<C606990Nkc, C606810NkK> {
    public WindowDataMapper$customSingleTransformers$2(Object obj) {
        super(1, obj, C607370NlE.class, "create", "create(Lcom/bytedance/android/window/shop/repository/tab/entity/WindowHybridToolbarDTO;)Lcom/bytedance/android/window/shop/repository/tab/entity/WindowHybridToolBarVO;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final C606810NkK invoke(C606990Nkc p0) {
        WindowChildCategoryVO.ChildCategoryItemVO childCategoryItemVOLIZ;
        boolean zBooleanValue;
        ECHybridListStyleVO eCHybridListStyleVOTransform2VO;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        C606810NkK c606810NkK = new C606810NkK();
        C606850NkO c606850NkO = C606840NkN.f1880m;
        List<C0NRB> listLJ = p0.LJ();
        if (listLJ == null) {
            listLJ = CollectionsKt__CollectionsKt.emptyList();
        }
        C606900NkT c606900NkT = WindowLayoutType.Companion;
        Integer numLIZLLL = p0.LIZLLL();
        c606900NkT.getClass();
        WindowLayoutType windowLayoutTypeLIZ = C606900NkT.LIZ(numLIZLLL);
        if (windowLayoutTypeLIZ == null) {
            windowLayoutTypeLIZ = WindowLayoutType.SINGLECOLUMN;
        }
        List<C606860NkP> listLIZIZ = p0.LIZIZ();
        c606850NkO.getClass();
        c606810NkK.j = C606850NkO.LIZ(listLJ, windowLayoutTypeLIZ, listLIZIZ);
        Map<String, Map<Integer, ECHybridListStyleDTO>> mapLIZJ = p0.LIZJ();
        if (mapLIZJ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Map<Integer, ECHybridListStyleDTO>> entry : mapLIZJ.entrySet()) {
                String key = entry.getKey();
                Map<Integer, ECHybridListStyleDTO> value = entry.getValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<Integer, ECHybridListStyleDTO> entry2 : value.entrySet()) {
                    int iIntValue = entry2.getKey().intValue();
                    ECHybridListStyleDTO value2 = entry2.getValue();
                    C606900NkT c606900NkT2 = WindowLayoutType.Companion;
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    c606900NkT2.getClass();
                    WindowLayoutType windowLayoutTypeLIZ2 = C606900NkT.LIZ(numValueOf);
                    if (windowLayoutTypeLIZ2 != null && (eCHybridListStyleVOTransform2VO = ECHybridListStyleDTO.Companion.transform2VO(value2)) != null) {
                        linkedHashMap2.put(windowLayoutTypeLIZ2, eCHybridListStyleVOTransform2VO);
                    }
                }
                if (!linkedHashMap2.isEmpty()) {
                    linkedHashMap.put(key, linkedHashMap2);
                }
            }
            c606810NkK.k = linkedHashMap;
        }
        List<C610750Nqg> listLJFF = p0.LJFF();
        if (listLJFF == null) {
            listLJFF = CollectionsKt__CollectionsKt.emptyList();
        }
        WindowChildCategoryVO windowChildCategoryVO = null;
        c606810NkK.l = C607180Nkv.LIZ(null, listLJFF);
        List<C607270Nl4> listLIZ = p0.LIZ();
        if ((listLIZ != null || (listLIZ = CollectionsKt__CollectionsKt.emptyList()) != null) && !listLIZ.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (C607270Nl4 dto : listLIZ) {
                WindowChildCategoryVO.ChildCategoryVO.Companion.getClass();
                Intrinsics.checkNotNullParameter(dto, "dto");
                if (dto.LIZ() != null) {
                    C608290Nmi c608290Nmi = WindowChildCategoryVO.ChildCategoryItemVO.Companion;
                    C608310Nmk c608310NmkLIZJ = dto.LIZJ();
                    c608290Nmi.getClass();
                    WindowChildCategoryVO.ChildCategoryItemVO childCategoryItemVOLIZ2 = C608290Nmi.LIZ(c608310NmkLIZJ);
                    if (childCategoryItemVOLIZ2 != null && (childCategoryItemVOLIZ = C608290Nmi.LIZ(dto.LIZLLL())) != null) {
                        Boolean boolLIZIZ = dto.LIZIZ();
                        if (boolLIZIZ != null) {
                            zBooleanValue = boolLIZIZ.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        arrayList.add(new WindowChildCategoryVO.ChildCategoryVO(childCategoryItemVOLIZ2, childCategoryItemVOLIZ, zBooleanValue, dto.LIZ()));
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                windowChildCategoryVO = new WindowChildCategoryVO(arrayList);
            }
        }
        c606810NkK.f1879m = windowChildCategoryVO;
        return c606810NkK;
    }
}

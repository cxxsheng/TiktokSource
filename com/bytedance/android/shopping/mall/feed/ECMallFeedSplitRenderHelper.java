package com.bytedance.android.shopping.mall.feed;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.shopping.api.mall.feed.ECMallFeedSplitRenderConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECMallFeedSplitRenderHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(241));

    public static Pair LIZ(String str, ECHybridListVO listVO) {
        int iIntValue;
        ArrayList<ECHybridListSectionVO> sections;
        ECHybridListSectionVO next;
        ArrayList<ECHybridListItemVO> items;
        ECHybridListSectionVO next2;
        Intrinsics.checkNotNullParameter(listVO, "listVO");
        Integer numSizeOf = ((ECMallFeedSplitRenderConfig) LIZ.getValue()).sizeOf(str);
        if (numSizeOf != null) {
            iIntValue = numSizeOf.intValue();
        } else {
            iIntValue = -1;
        }
        ECHybridListSectionVO eCHybridListSectionVO = null;
        if (iIntValue > 0 && (sections = listVO.getSections()) != null) {
            Iterator<ECHybridListSectionVO> it = sections.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getSectionId(), "favorite_section")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            ECHybridListSectionVO eCHybridListSectionVO2 = next;
            if (eCHybridListSectionVO2 != null && (items = eCHybridListSectionVO2.getItems()) != null && items.size() > iIntValue) {
                List<ECHybridListItemVO> listSubList = items.subList(0, iIntValue);
                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                List<ECHybridListItemVO> listSubList2 = items.subList(iIntValue, items.size());
                Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
                ArrayList<ECHybridListSectionVO> sections2 = listVO.getSections();
                if (sections2 != null) {
                    Iterator<ECHybridListSectionVO> it2 = sections2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (Intrinsics.areEqual(next2.getSectionId(), "favorite_section")) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    ECHybridListSectionVO eCHybridListSectionVO3 = next2;
                    if (eCHybridListSectionVO3 != null) {
                        eCHybridListSectionVO3.setItems(new ArrayList<>(listSubList));
                    }
                }
                ECHybridListVO eCHybridListVOM262clone = listVO.m262clone();
                ArrayList<ECHybridListSectionVO> sections3 = eCHybridListVOM262clone.getSections();
                if (sections3 != null) {
                    Iterator<ECHybridListSectionVO> it3 = sections3.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        ECHybridListSectionVO next3 = it3.next();
                        if (Intrinsics.areEqual(next3.getSectionId(), "favorite_section")) {
                            eCHybridListSectionVO = next3;
                            break;
                        }
                    }
                    ECHybridListSectionVO eCHybridListSectionVO4 = eCHybridListSectionVO;
                    if (eCHybridListSectionVO4 != null) {
                        eCHybridListSectionVO4.setItems(new ArrayList<>(listSubList2));
                        ArrayList<ECHybridListSectionVO> arrayList = new ArrayList<>();
                        arrayList.add(eCHybridListSectionVO4);
                        eCHybridListVOM262clone.setSections(arrayList);
                    }
                }
                return TuplesKt.to(listVO, eCHybridListVOM262clone);
            }
        }
        return null;
    }
}

package com.bytedance.android.window.shop.home.tab.presenter;

import X.C0NJI;
import X.C0NL2;
import X.C0NPE;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECWindowHybridTabPresenter$initHybridContainer$1 extends FunctionReferenceImpl implements Function2<C0NPE, Integer, Boolean> {
    public ECWindowHybridTabPresenter$initHybridContainer$1(Object obj) {
        super(2, obj, ECWindowHybridTabPresenter.class, "checkHybridListRangeHasDynamicInsertCard", "checkHybridListRangeHasDynamicInsertCard(Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;I)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Boolean invoke(C0NPE c0npe, Integer num) {
        return invoke(c0npe, num.intValue());
    }

    public final Boolean invoke(C0NPE p0, int i) {
        boolean zLIZ;
        ArrayList<ECHybridListSectionVO> sections;
        C0NPE c0npe;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ECWindowHybridTabPresenter eCWindowHybridTabPresenter = (ECWindowHybridTabPresenter) this.receiver;
        if (i <= 0) {
            eCWindowHybridTabPresenter.getClass();
            zLIZ = C0NL2.LIZ(p0);
        } else {
            ECHybridListVO data = eCWindowHybridTabPresenter.LLJL().getData();
            if (data != null && (sections = data.getSections()) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<ECHybridListSectionVO> it = sections.iterator();
                while (it.hasNext()) {
                    ArrayList<ECHybridListItemVO> items = it.next().getItems();
                    if (items == null) {
                        items = new ArrayList<>();
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList, items);
                }
                Iterator it2 = arrayList.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((ECHybridListItemVO) it2.next()).getItemData(), p0)) {
                        if (i2 >= 0) {
                            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i2 - i, 0);
                            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2 + i, arrayList.size());
                            if (iCoerceAtMost > iCoerceAtLeast) {
                                while (iCoerceAtLeast < iCoerceAtMost) {
                                    ECHybridListItemVO eCHybridListItemVO = (ECHybridListItemVO) CollectionsKt___CollectionsKt.getOrNull(arrayList, iCoerceAtLeast);
                                    Object objLIZJ = null;
                                    if (eCHybridListItemVO != null) {
                                        objLIZJ = C0NJI.LIZJ(eCHybridListItemVO);
                                    }
                                    if (!(objLIZJ instanceof C0NPE) || (c0npe = (C0NPE) objLIZJ) == null || !C0NL2.LIZ(c0npe)) {
                                        iCoerceAtLeast++;
                                    }
                                }
                            }
                            zLIZ = true;
                            break;
                        } else {
                            break;
                        }
                    } else {
                        i2++;
                    }
                }
                zLIZ = false;
            } else {
                zLIZ = false;
            }
        }
        return Boolean.valueOf(zLIZ);
    }
}

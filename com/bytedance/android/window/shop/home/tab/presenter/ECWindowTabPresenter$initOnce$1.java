package com.bytedance.android.window.shop.home.tab.presenter;

import X.C0NPE;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECWindowTabPresenter$initOnce$1 extends FunctionReferenceImpl implements Function2<C0NPE, Integer, List<? extends String>> {
    public ECWindowTabPresenter$initOnce$1(Object obj) {
        super(2, obj, WindowTypeSeparatedAdapter.class, "getSurroundedProductIds", "getSurroundedProductIds(Lcom/bytedance/android/window/shop/repository/tab/entity/ShopWindowItemVO;I)Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ List<? extends String> invoke(C0NPE c0npe, Integer num) {
        return invoke(c0npe, num.intValue());
    }

    public final List<String> invoke(C0NPE p0, int i) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        WindowTypeSeparatedAdapter windowTypeSeparatedAdapter = (WindowTypeSeparatedAdapter) this.receiver;
        windowTypeSeparatedAdapter.getClass();
        int iIndexOf = ((ArrayList) windowTypeSeparatedAdapter.l).indexOf(p0);
        if (iIndexOf < 0) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIndexOf - i, 0);
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIndexOf + i, ((ArrayList) windowTypeSeparatedAdapter.l).size());
        List<C0NPE> list = windowTypeSeparatedAdapter.l;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        int i2 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0NPE c0npe = (C0NPE) next;
            if (iCoerceAtLeast <= i2 && i2 < iCoerceAtMost && (strLIZ = c0npe.LIZ()) != null) {
                arrayList.add(strLIZ);
            }
            i2 = i3;
        }
        return arrayList;
    }
}

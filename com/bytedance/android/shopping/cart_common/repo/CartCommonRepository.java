package com.bytedance.android.shopping.cart_common.repo;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS55S1000000_4;

/* loaded from: classes53.dex */
public final class CartCommonRepository {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ecom_cart_search_storage", 1);
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ecom_cart_common_storage", 1);

    public static List LIZ(String str) {
        List arrayList;
        String[] stringArray = LIZ.getStringArray("search_history", new String[0]);
        if (stringArray == null || (arrayList = ArraysKt___ArraysKt.toMutableList(stringArray)) == null) {
            arrayList = new ArrayList();
        }
        CollectionsKt__MutableCollectionsKt.removeAll(arrayList, (Function1) new ALambdaS55S1000000_4(str, 1));
        arrayList.add(0, str);
        if (arrayList.size() > 10) {
            CollectionsKt__MutableCollectionsKt.removeLastOrNull(arrayList);
        }
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }
}

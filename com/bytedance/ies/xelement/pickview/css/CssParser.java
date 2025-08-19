package com.bytedance.ies.xelement.pickview.css;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class CssParser {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(38));

    public static List LIZ(String cssString) {
        Pair pair;
        Intrinsics.checkNotNullParameter(cssString, "cssString");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) cssString, new String[]{";"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default2.size() == 2) {
                pair = new Pair(StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(0)).toString(), StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(1)).toString());
            } else {
                pair = null;
            }
            arrayList.add(pair);
        }
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listFilterNotNull) {
            if (((List) LIZ.getValue()).contains(((Pair) obj).getFirst())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }
}

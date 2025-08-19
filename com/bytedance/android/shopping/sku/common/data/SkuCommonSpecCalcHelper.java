package com.bytedance.android.shopping.sku.common.data;

import X.C354610DoW;
import X.C354620DoX;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS136S1200000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes53.dex */
public final class SkuCommonSpecCalcHelper {
    public final Map<String, Sku> LIZ;
    public final SkuYataSpecFieldVO LIZIZ;
    public final C354620DoX LIZJ;
    public final List<C354610DoW> LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0145 A[EDGE_INSN: B:81:0x0145->B:46:0x0145 BREAK  A[LOOP:6: B:48:0x014c->B:82:?]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, X.C353180DmD> LIZ() {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.sku.common.data.SkuCommonSpecCalcHelper.LIZ():java.util.Map");
    }

    public final String LIZJ(String str) {
        String strReplace$default = str;
        Iterator<C354610DoW> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, String> entry : it.next().LIZIZ.entrySet()) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, entry.getKey(), entry.getValue(), false, 4, (Object) null);
            }
        }
        return strReplace$default;
    }

    public final String LIZLLL(String str) {
        Iterator<C354610DoW> it = this.LIZLLL.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C354610DoW next = it.next();
            if (next.LIZIZ.containsKey(str)) {
                String str2 = next.LIZIZ.get(str);
                if (str2 != null) {
                    return str2;
                }
            }
        }
        return "";
    }

    public static String LIZIZ(int i, String str) {
        if (i > 60) {
            i = 60;
        }
        int length = i - str.length();
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        StringBuilder sb2 = new StringBuilder();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(" ");
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        return sb.toString();
    }

    public SkuCommonSpecCalcHelper(Map<String, Sku> skuInfoMap, SkuYataSpecFieldVO fieldVO, C354620DoX defaultSpecItemStatus) {
        Intrinsics.checkNotNullParameter(skuInfoMap, "skuInfoMap");
        Intrinsics.checkNotNullParameter(fieldVO, "fieldVO");
        Intrinsics.checkNotNullParameter(defaultSpecItemStatus, "defaultSpecItemStatus");
        this.LIZ = skuInfoMap;
        this.LIZIZ = fieldVO;
        this.LIZJ = defaultSpecItemStatus;
        ArrayList arrayList = new ArrayList();
        for (Spec spec : fieldVO.LJI()) {
            List<SpecItem> specItemList = spec.getSpecItemList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(specItemList, 10));
            Iterator<T> it = specItemList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((SpecItem) it.next()).getSpecItemId());
            }
            List<SpecItem> specItemList2 = spec.getSpecItemList();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(specItemList2, 10)), 16));
            for (SpecItem specItem : specItemList2) {
                Pair pair = TuplesKt.to(specItem.getSpecItemId(), specItem.getName());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            Map<String, SpecState> mapLJII = this.LIZIZ.LJII();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, SpecState> entry : mapLJII.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), spec.getSpecIndex())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
            Iterator it2 = linkedHashMap2.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList3.add(((SpecState) ((Map.Entry) it2.next()).getValue()).getSelectedSpecItemId());
            }
            arrayList.add(new C354610DoW(arrayList2, linkedHashMap, arrayList3));
        }
        this.LIZLLL = arrayList;
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataSpecCalcHelper", AFLambdaS303S0000000_7.get$arr$(656));
        for (Map.Entry<String, Sku> entry2 : this.LIZ.entrySet()) {
            String key = entry2.getKey();
            Sku value = entry2.getValue();
            Lazy lazy2 = SkuCommonLog.LIZ;
            SkuCommonLog.LIZ("SkuYataSpecCalcHelper", new ALambdaS136S1200000_7(key, this, value, 12));
        }
    }
}

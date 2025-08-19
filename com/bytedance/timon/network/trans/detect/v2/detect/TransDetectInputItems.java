package com.bytedance.timon.network.trans.detect.v2.detect;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.network.api.model.TMContentDetectionItemType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;

/* loaded from: classes21.dex */
public final class TransDetectInputItems {
    public final String LIZ;
    public final String LIZIZ;
    public final TMContentDetectionItemType LIZJ;
    public final Map<String, List<String>> LIZLLL;
    public final Map<String, List<String>> LJ;
    public final String LJFF;
    public final String LJI;
    public final Map<String, String> LJII;

    public TransDetectInputItems() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransDetectInputItems(host=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(", itemType=");
        sb.append(this.LIZJ);
        sb.append(", query=");
        sb.append(this.LIZLLL);
        sb.append(", header=");
        sb.append(this.LJ);
        sb.append(", body=");
        sb.append(this.LJFF);
        sb.append(", detectItem=");
        sb.append(this.LJI);
        sb.append(", extraInfo=");
        sb.append(this.LJII);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        String strJoinToString$default;
        SortedMap sortedMap;
        Map<String, String> map = this.LJII;
        if (map != null && (sortedMap = MapsKt__MapsJVMKt.toSortedMap(map)) != null) {
            ArrayList arrayList = new ArrayList(sortedMap.size());
            for (Map.Entry entry : sortedMap.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('=');
                sb.append(str2);
                arrayList.add(StringBuilderCache.release(sb));
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS385S0000000_27.get$arr$(23), 31, null);
        } else {
            strJoinToString$default = null;
        }
        return Objects.hash(this.LIZ, this.LIZIZ, strJoinToString$default, this.LIZJ.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r13 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r13.LJII
            if (r0 == 0) goto L5b
            java.util.SortedMap r1 = kotlin.collections.MapsKt.toSortedMap(r0)
            if (r1 == 0) goto L5b
            java.util.ArrayList r4 = new java.util.ArrayList
            int r0 = r1.size()
            r4.<init>(r0)
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r3 = r0.iterator()
        L1b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r1 = r3.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getKey()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            r0 = 58
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.add(r0)
            goto L1b
        L4a:
            java.lang.String r5 = "/"
            r6 = 0
            r8 = 0
            r11 = 62
            r7 = r6
            r9 = r6
            r10 = r6
            r12 = r6
            java.lang.String r3 = kotlin.collections.CollectionsKt.joinToString$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r3 == 0) goto L5b
            goto L5d
        L5b:
            java.lang.String r3 = ""
        L5d:
            int r0 = r3.length()
            if (r0 <= 0) goto L73
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 47
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L73:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "/item_type:"
            r1.append(r0)
            com.bytedance.timon.network.api.model.TMContentDetectionItemType r0 = r13.LIZJ
            java.lang.String r0 = r0.getValue()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r13.LIZ
            r1.append(r0)
            java.lang.String r0 = r13.LIZIZ
            r1.append(r0)
            r1.append(r3)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.network.trans.detect.v2.detect.TransDetectInputItems.LIZ():java.lang.String");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransDetectInputItems)) {
            return false;
        }
        return LIZ().equals(((TransDetectInputItems) obj).LIZ());
    }

    public TransDetectInputItems(String str, String str2, TMContentDetectionItemType tMContentDetectionItemType, Map map, Map map2, String str3, String str4, Map map3, int i) {
        map = (i & 8) != 0 ? null : map;
        map2 = (i & 16) != 0 ? null : map2;
        str3 = (i & 32) != 0 ? null : str3;
        str4 = (i & 64) != 0 ? null : str4;
        map3 = (i & 128) != 0 ? null : map3;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = tMContentDetectionItemType;
        this.LIZLLL = map;
        this.LJ = map2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = map3;
    }
}

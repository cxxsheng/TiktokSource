package com.bytedance.squirtle.security.classify;

import X.C01UJ;
import X.C5625021c;
import X.C5626021d;
import X.C5627021e;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes.dex */
public final class KeyPathClassifier {
    public final List<C01UJ> LIZ;

    public KeyPathClassifier(List<C01UJ> list) {
        this.LIZ = list;
    }

    public final Map<String, String> LIZ(C5626021d c5626021d) {
        return MapsKt__MapsKt.toMap(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(MapsKt___MapsKt.asSequence(LIZIZ(c5626021d)), (KeyPathClassifier$classifyForTags$1) new Function1<Map.Entry<? extends Integer, ? extends C5625021c>, Boolean>() { // from class: com.bytedance.squirtle.security.classify.KeyPathClassifier$classifyForTags$1
            /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.util.Map.Entry<? extends java.lang.Integer, ? extends X.C5625021c> r3) {
                /*
                    r2 = this;
                    java.util.Map$Entry r3 = (java.util.Map.Entry) r3
                    java.lang.Object r0 = r3.getValue()
                    X.021c r0 = (X.C5625021c) r0
                    float r1 = r0.LIZ
                    r0 = 1056964608(0x3f000000, float:0.5)
                    int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                    if (r0 <= 0) goto L26
                    java.lang.Object r0 = r3.getValue()
                    X.021c r0 = (X.C5625021c) r0
                    java.util.Map<java.lang.String, java.lang.Object> r0 = r0.LIZLLL
                    boolean r0 = r0.isEmpty()
                    r1 = 1
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L26
                L21:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
                    return r0
                L26:
                    r1 = 0
                    goto L21
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.squirtle.security.classify.KeyPathClassifier$classifyForTags$1.invoke(java.lang.Object):java.lang.Object");
            }
        }), (KeyPathClassifier$classifyForTags$2) new Function1<Map.Entry<? extends Integer, ? extends C5625021c>, Pair<? extends String, ? extends String>>() { // from class: com.bytedance.squirtle.security.classify.KeyPathClassifier$classifyForTags$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Pair<? extends String, ? extends String> invoke(Map.Entry<? extends Integer, ? extends C5625021c> entry) {
                Map.Entry<? extends Integer, ? extends C5625021c> entry2 = entry;
                return TuplesKt.to(C5627021e.LIZ(entry2.getValue().LIZIZ), CollectionsKt___CollectionsKt.joinToString$default(entry2.getValue().LIZLLL.keySet(), "|", null, null, 0, null, null, 62, null));
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List<X.01UJ>] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.021a] */
    public final Map<Integer, C5625021c> LIZIZ(C5626021d c5626021d) {
        final ?? arrayList;
        final int i = c5626021d.LIZJ;
        Set<Integer> set = c5626021d.LIZ;
        if (set != null) {
            List<C01UJ> list = this.LIZ;
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (set.contains(Integer.valueOf(((C01UJ) obj).LIZ))) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = this.LIZ;
        }
        return new Object(i, arrayList) { // from class: X.021a
            public final int LIZ;
            public final List<C01UJ> LIZIZ;

            {
                this.LIZ = i;
                this.LIZIZ = arrayList;
            }

            public static String LIZ(String str, String str2) {
                if (str.length() == 0) {
                    return str2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("::");
                sb.append(str2);
                return StringBuilderCache.release(sb);
            }

            public final Map LIZIZ(int i2, Object obj2, String str) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i3 = this.LIZ;
                int i4 = 1;
                if (1 <= i3 && i2 >= i3) {
                    return linkedHashMap;
                }
                if (obj2 instanceof Map) {
                    Map<String, ?> mapLIZ = C021R.LIZ((Map) obj2);
                    if (mapLIZ != null) {
                        for (Map.Entry<String, ?> entry : mapLIZ.entrySet()) {
                            C5624021b.LIZ(linkedHashMap, LIZIZ(i2 + 1, entry.getValue(), LIZ(str, entry.getKey())));
                        }
                    }
                } else {
                    int i5 = 0;
                    if (obj2 instanceof List) {
                        for (Object obj3 : (Iterable) obj2) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("<idx-");
                            sb.append(i5);
                            sb.append('>');
                            C5624021b.LIZ(linkedHashMap, LIZIZ(i2 + 1, obj3, LIZ(str, StringBuilderCache.release(sb))));
                            i5 = i6;
                        }
                    } else if (obj2 instanceof Uri) {
                        Uri uri = (Uri) obj2;
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        Intrinsics.checkExpressionValueIsNotNull(queryParameterNames, "target.queryParameterNames");
                        for (String key : queryParameterNames) {
                            String queryParameter = uri.getQueryParameter(key);
                            if (queryParameter != null) {
                                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                C5624021b.LIZ(linkedHashMap, LIZIZ(i2 + 1, queryParameter, LIZ(str, key)));
                            }
                        }
                    } else {
                        String strValueOf = String.valueOf(obj2);
                        for (C01UJ c01uj : this.LIZIZ) {
                            Pair<Float, Object> pairInvoke = c01uj.LIZIZ.invoke(strValueOf);
                            if (pairInvoke.getSecond() != null) {
                                C5624021b.LIZ(linkedHashMap, LIZIZ(i2, pairInvoke.getSecond(), str));
                            }
                            float fFloatValue = pairInvoke.getFirst().floatValue();
                            if (fFloatValue >= 0) {
                                int i7 = c01uj.LIZ;
                                Pair[] pairArr = new Pair[i4];
                                pairArr[0] = TuplesKt.to(str, strValueOf);
                                C5625021c c5625021c = new C5625021c(fFloatValue, i7, obj2, MapsKt__MapsKt.mutableMapOf(pairArr), 16);
                                C5625021c c5625021c2 = (C5625021c) linkedHashMap.get(Integer.valueOf(c01uj.LIZ));
                                if (c5625021c2 == null) {
                                    linkedHashMap.put(Integer.valueOf(c01uj.LIZ), c5625021c);
                                } else {
                                    float f = c5625021c.LIZ;
                                    if (f > c5625021c2.LIZ) {
                                        c5625021c2.LIZ = f;
                                    }
                                    c5625021c2.LIZLLL.putAll(c5625021c.LIZLLL);
                                    linkedHashMap.put(Integer.valueOf(c01uj.LIZ), c5625021c2);
                                }
                            }
                            i4 = 1;
                        }
                    }
                }
                return linkedHashMap;
            }
        }.LIZIZ(0, c5626021d.LIZIZ, "");
    }
}

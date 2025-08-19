package com.ss.android.ugc.aweme.dito.plugin;

import X.C1522540pc9;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class PoiTempoFullExperiment {
    public static final Map<String, List<C1522540pc9>> LIZ = new LinkedHashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type LIBRA;
        public static final Type SETTINGS;
        public final String value;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("LIBRA", 0, "libra");
            LIBRA = type;
            Type type2 = new Type("SETTINGS", 1, "settings");
            SETTINGS = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static List LIZIZ(String bizCode) {
        List listLIZ;
        Intrinsics.checkNotNullParameter(bizCode, "bizCode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poi_tempo_preload_");
        sb.append("poi_detail_ng");
        sb.append('_');
        sb.append(bizCode);
        String strRelease = StringBuilderCache.release(sb);
        Map<String, List<C1522540pc9>> map = LIZ;
        if (map.containsKey(strRelease)) {
            List list = (List) ((LinkedHashMap) map).get(strRelease);
            if (list == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return list;
        }
        ArrayList arrayList = new ArrayList();
        List listLIZ2 = LIZ(strRelease, Type.LIBRA);
        if (listLIZ2 != null) {
            arrayList.addAll(listLIZ2);
        }
        if (arrayList.isEmpty() && (listLIZ = LIZ(strRelease, Type.SETTINGS)) != null) {
            arrayList.addAll(listLIZ);
        }
        map.put(strRelease, arrayList);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(java.lang.String r8, com.ss.android.ugc.aweme.dito.plugin.PoiTempoFullExperiment.Type r9) {
        /*
            r5 = 2
            r2 = 1
            r7 = 0
            int[] r1 = X.C1499220p0X.LIZ     // Catch: java.lang.Throwable -> L70
            int r0 = r9.ordinal()     // Catch: java.lang.Throwable -> L70
            r0 = r1[r0]     // Catch: java.lang.Throwable -> L70
            if (r0 == r2) goto L10
            if (r0 != r5) goto L2e
            goto L30
        L10:
            com.bytedance.ies.abmock.ConfigCenter r0 = com.bytedance.ies.abmock.ConfigCenter.getInstance()     // Catch: java.lang.Throwable -> L70
            java.lang.Object r0 = r0.getValueByKey(r8)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L2e
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L70
            X.0p0Y r0 = new X.0p0Y     // Catch: java.lang.Throwable -> L70
            r0.<init>()     // Catch: java.lang.Throwable -> L70
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> L70
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L70
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L70
            goto L6c
        L2e:
            r1 = r7
            goto L6c
        L30:
            com.bytedance.ies.abmock.ConfigCenter r1 = com.bytedance.ies.abmock.ConfigCenter.getInstance()     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = "poi_tempo_settings"
            java.lang.Object r0 = r1.getValueByKey(r0)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L2e
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L70
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L70
            java.util.Iterator r1 = r2.keys()     // Catch: java.lang.Throwable -> L70
        L49:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L70
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L49
            java.lang.String r1 = r2.optString(r8)     // Catch: java.lang.Throwable -> L70
            X.0p0Z r0 = new X.0p0Z     // Catch: java.lang.Throwable -> L70
            r0.<init>()     // Catch: java.lang.Throwable -> L70
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Throwable -> L70
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L70
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L70
        L6c:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L70
            goto L83
        L70:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.dit.plu.poi224"
            java.lang.String r2 = "gconf"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L83:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L8a
            r1 = r7
        L8a:
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L92
            java.util.List r7 = kotlin.collections.CollectionsKt.filterNotNull(r1)
        L92:
            if (r7 == 0) goto Le2
            java.util.Iterator r6 = r7.iterator()
        L98:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Le2
            java.lang.Object r0 = r6.next()
            X.0pc9 r0 = (X.C1522540pc9) r0
            X.0p0a[] r4 = r0.LIZ()
            if (r4 == 0) goto L98
            int r3 = r4.length
            r2 = 0
        Lac:
            if (r2 >= r3) goto L98
            r0 = r4[r2]
            if (r0 == 0) goto Ldd
            java.lang.String r1 = r0.LIZIZ()
            if (r1 == 0) goto Ldd
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto Ldd
            int r0 = r0.intValue()
            if (r0 != r5) goto Ldd
            X.1GFB r0 = X.C1GFB.LIZ
            r0.getClass()
            java.lang.String r1 = X.C1GFB.LJII(r1)
            if (r1 == 0) goto Le0
            int r0 = r1.length()
            if (r0 == 0) goto Le0
            r0 = 0
        Ld6:
            if (r0 != 0) goto Le2
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener> r0 = com.bytedance.ies.ugc.aweme.cube.Cube.LIZ
            com.bytedance.ies.ugc.aweme.cube.Cube.LJIIIZ(r1)
        Ldd:
            int r2 = r2 + 1
            goto Lac
        Le0:
            r0 = 1
            goto Ld6
        Le2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.dito.plugin.PoiTempoFullExperiment.LIZ(java.lang.String, com.ss.android.ugc.aweme.dito.plugin.PoiTempoFullExperiment$Type):java.util.List");
    }
}

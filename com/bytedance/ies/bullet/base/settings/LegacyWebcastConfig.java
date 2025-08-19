package com.bytedance.ies.bullet.base.settings;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes.dex */
public final class LegacyWebcastConfig {

    @SerializedName("enable")
    public final boolean LIZ = true;

    @SerializedName("domain_white_list")
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, ? extends Integer>>() { // from class: com.bytedance.ies.bullet.base.settings.LegacyWebcastConfig$domainWhiteMap$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, ? extends Integer> invoke() {
            List<String> listLIZ = this.this$0.LIZ();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10)), 16));
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), 1);
            }
            return linkedHashMap;
        }
    });

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }
}

package com.bytedance.squirtle.security.logbook.solidify;

import X.C607502Ik;
import X.InterfaceC1241000iI3;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public abstract class AbsKevaAccessor {
    public final Lazy LIZ;

    public final Map<String, String> LIZ() {
        Map<String, ?> all = ((InterfaceC1241000iI3) this.LIZ.getValue()).getAll();
        if (all != null) {
            ArrayList arrayList = new ArrayList(all.size());
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                arrayList.add(TuplesKt.to(entry.getKey(), String.valueOf(entry.getValue())));
            }
            Map<String, String> map = MapsKt__MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public AbsKevaAccessor(final String str, final int i) {
        this.LIZ = LazyKt__LazyJVMKt.lazy(new Function0<InterfaceC1241000iI3>() { // from class: com.bytedance.squirtle.security.logbook.solidify.AbsKevaAccessor$keva$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ InterfaceC1241000iI3 invoke() {
                return C607502Ik.LIZIZ(i, str);
            }
        });
    }
}

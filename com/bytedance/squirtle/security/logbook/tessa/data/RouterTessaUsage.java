package com.bytedance.squirtle.security.logbook.tessa.data;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Date;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class RouterTessaUsage {
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((RouterTessaUsage$Companion$todayNumber$2) new Function0<Integer>() { // from class: com.bytedance.squirtle.security.logbook.tessa.data.RouterTessaUsage$Companion$todayNumber$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(new Date(System.currentTimeMillis()).getDay() % 7);
        }
    });
    public CopyOnWriteArrayList<Long> LIZ = new CopyOnWriteArrayList<>(CollectionsKt__CollectionsKt.mutableListOf(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L));

    public final String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public final void LIZ() {
        CopyOnWriteArrayList<Long> copyOnWriteArrayList = this.LIZ;
        int iIntValue = ((Number) LIZIZ.getValue()).intValue();
        copyOnWriteArrayList.set(iIntValue, Long.valueOf(copyOnWriteArrayList.get(iIntValue).longValue() + 1));
    }
}

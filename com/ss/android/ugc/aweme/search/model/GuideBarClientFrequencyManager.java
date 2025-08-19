package com.ss.android.ugc.aweme.search.model;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class GuideBarClientFrequencyManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((GuideBarClientFrequencyManager$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.search.model.GuideBarClientFrequencyManager$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            return Keva.getRepo("GuideBarFrequencyManager");
        }
    });

    public static Keva LIZJ() {
        return (Keva) LIZ.getValue();
    }

    public static String LIZIZ() {
        Calendar calendar = Calendar.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(calendar.get(1));
        sb.append('-');
        sb.append(calendar.get(2) + 1);
        sb.append('-');
        sb.append(calendar.get(5));
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZ(int i, String awemeId, boolean z) {
        boolean z2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        String strLIZIZ = LIZIZ();
        Set<String> linkedHashSet = new LinkedHashSet<>();
        String strLIZIZ2 = LIZIZ();
        String string = LIZJ().getString("show_count", null);
        if (string != null && StringsKt__StringsJVMKt.startsWith$default(string, strLIZIZ2, false, 2, null)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfter$default(string, "_", (String) null, 2, (Object) null));
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 0;
            }
            linkedHashSet = LIZJ().getStringSet("shown_aweme_ids", new LinkedHashSet());
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
        } else {
            LIZJ().storeString("show_count", null);
            LIZJ().storeStringSet("shown_aweme_ids", new LinkedHashSet());
            iIntValue = 0;
        }
        Pair pair = new Pair(Integer.valueOf(iIntValue), linkedHashSet);
        int iIntValue2 = ((Number) pair.getFirst()).intValue();
        Set<String> set = (Set) pair.getSecond();
        if ((!set.isEmpty()) && set.contains(awemeId)) {
            return true;
        }
        int i2 = iIntValue2 + 1;
        if (i2 > i) {
            return false;
        }
        if (z) {
            return true;
        }
        set.add(awemeId);
        LIZJ().storeStringSet("shown_aweme_ids", set);
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append('_');
        sb.append(i2);
        kevaLIZJ.storeString("show_count", StringBuilderCache.release(sb));
        return true;
    }
}

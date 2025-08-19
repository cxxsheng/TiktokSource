package com.ss.android.ugc.aweme.utils;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class FamiliarGlobalState {
    public static boolean LIZJ;
    public static final FamiliarGlobalState LIZ = new FamiliarGlobalState();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS316S0000000_18.get$arr$(691));
    public static final Map<String, Boolean> LIZLLL = new LinkedHashMap();

    public final void LIZIZ(String str, boolean z) {
        if (str != null && str.length() != 0) {
            LIZLLL.put(str, Boolean.valueOf(z));
            Keva keva = (Keva) LIZIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bottom_story_last_show_");
            sb.append(str);
            keva.storeBoolean(StringBuilderCache.release(sb), z);
        }
    }

    public final boolean LIZ(String str, boolean z) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Map<String, Boolean> map = LIZLLL;
        Boolean bool = (Boolean) ((LinkedHashMap) map).get(str);
        if (!z) {
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }
        Keva keva = (Keva) LIZIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottom_story_last_show_");
        sb.append(str);
        boolean z2 = keva.getBoolean(StringBuilderCache.release(sb), false);
        map.put(str, Boolean.valueOf(z2));
        return z2;
    }
}

package com.ss.android.ugc.aweme.payment.inneranniex;

import X.C1694530u5Y;
import Y.AComparatorS84S0000000_33;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS209S1100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AutoOpenAnnieXCardMonitor {
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static final Map<String, Set<C1694530u5Y>> LIZIZ = new LinkedHashMap();

    public static String LIZJ(String str) {
        boolean z;
        List listSortedWith;
        if (str != null) {
            try {
                int i = 0;
                if (str.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    Set set = (Set) ((LinkedHashMap) LIZIZ).get(str);
                    if (set != null) {
                        listSortedWith = CollectionsKt___CollectionsKt.sortedWith(set, new AComparatorS84S0000000_33(1));
                    } else {
                        listSortedWith = null;
                    }
                    StringBuilder sb = new StringBuilder();
                    if (listSortedWith != null) {
                        for (Object obj : listSortedWith) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C1694530u5Y c1694530u5Y = (C1694530u5Y) obj;
                            if (i >= 1 && i <= set.size() - 1) {
                                C1694530u5Y c1694530u5Y2 = (C1694530u5Y) listSortedWith.get(i - 1);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(c1694530u5Y2.LIZ.name());
                                sb2.append(" ~ ");
                                sb2.append(c1694530u5Y.LIZ.name());
                                sb2.append(": ");
                                sb2.append(c1694530u5Y.LIZIZ - c1694530u5Y2.LIZIZ);
                                sb.append(StringBuilderCache.release(sb2));
                                sb.append('\n');
                            }
                            i = i2;
                        }
                    }
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                }
                return "empty aid";
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.inneranniex.AutoOpenAnnieXCardMonitor", "reportAllStepCost", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("exception: ");
                sb3.append(e.getMessage());
                return StringBuilderCache.release(sb3);
            }
        }
        return "empty aid";
    }

    public static C1694530u5Y LIZ(AutoOpenAnnieCardStep autoOpenAnnieCardStep, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C1694530u5Y c1694530u5Y = (C1694530u5Y) it.next();
            if (autoOpenAnnieCardStep == c1694530u5Y.LIZ) {
                return c1694530u5Y;
            }
        }
        return null;
    }

    public static void LIZIZ(String str, AutoOpenAnnieCardStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS209S1100000_33(str, step, 27));
    }
}

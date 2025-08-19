package com.bytedance.android.shopping.feed.resourcecard.frequency;

import X.C0DHV;
import X.C0DI4;
import X.C0DIC;
import android.os.SystemClock;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes53.dex */
public final class ResourceCardFreqController {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(391));

    public static int LIZJ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZ(C0DHV c0dhv) {
        C0DIC c0dicLJIILLIIL;
        C0DIC c0dicLIZJ = null;
        if (c0dhv != null) {
            c0dicLJIILLIIL = c0dhv.LJIILLIIL();
        } else {
            c0dicLJIILLIIL = null;
        }
        C0DI4 c0di4 = C0DI4.LIZ;
        if (LIZIZ(c0dicLJIILLIIL, new ResourceCardFreqController$canShow$1(c0di4))) {
            if (c0dhv != null) {
                c0dicLIZJ = c0dhv.LIZJ();
            }
            if (LIZIZ(c0dicLIZJ, new ResourceCardFreqController$canShow$2(c0di4))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZLLL(Integer num) {
        if (num != null) {
            num.intValue();
            C0DI4 c0di4 = C0DI4.LIZ;
            int iIntValue = num.intValue();
            c0di4.getClass();
            List<String> listLIZ = C0DI4.LIZ(iIntValue);
            if (listLIZ.size() >= LIZJ()) {
                listLIZ.remove(0);
            }
            listLIZ.add(String.valueOf(SystemClock.elapsedRealtime()));
            int iIntValue2 = num.intValue();
            ECSPService eCSPService = ECSPService.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resource_card_click_freq_");
            sb.append(iIntValue2);
            eCSPService.setStringList(StringBuilderCache.release(sb), listLIZ);
        }
    }

    public static boolean LIZIZ(C0DIC c0dic, Function1 function1) {
        Long lLIZ;
        String str;
        Long longOrNull;
        if (c0dic == null || (lLIZ = c0dic.LIZ()) == null) {
            return true;
        }
        long jLongValue = lLIZ.longValue();
        Long lLIZJ = c0dic.LIZJ();
        if (lLIZJ == null) {
            return true;
        }
        long jLongValue2 = lLIZJ.longValue();
        Integer numLIZIZ = c0dic.LIZIZ();
        if (numLIZIZ == null) {
            return true;
        }
        int iIntValue = numLIZIZ.intValue();
        if (jLongValue < 0 || jLongValue2 <= 0 || LIZJ() <= 0) {
            return true;
        }
        long jMin = Math.min(jLongValue2, LIZJ());
        List list = (List) function1.invoke(Integer.valueOf(iIntValue));
        if (list.size() < jMin || (str = (String) CollectionsKt___CollectionsKt.getOrNull(list, list.size() - ((int) jMin))) == null || (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) == null) {
            return true;
        }
        if (SystemClock.elapsedRealtime() - longOrNull.longValue() > jLongValue) {
            return true;
        }
        return false;
    }
}

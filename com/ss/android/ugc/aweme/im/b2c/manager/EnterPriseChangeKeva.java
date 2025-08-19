package com.ss.android.ugc.aweme.im.b2c.manager;

import X.C1857550yKU;
import X.C1859830yOA;
import X.C205056155n;
import X.C205058155p;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class EnterPriseChangeKeva {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("enterprise_change_cell", 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(353));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExitMethod {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExitMethod[] $VALUES;
        public static final ExitMethod CLICK;
        public static final ExitMethod CLOSE;
        public static final ExitMethod SHOW;
        public final String value;

        public static EnumEntries<ExitMethod> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ExitMethod[] values() {
            return (ExitMethod[]) $VALUES.clone();
        }

        static {
            ExitMethod exitMethod = new ExitMethod("CLICK", 0, "click");
            CLICK = exitMethod;
            ExitMethod exitMethod2 = new ExitMethod("CLOSE", 1, "close");
            CLOSE = exitMethod2;
            ExitMethod exitMethod3 = new ExitMethod("SHOW", 2, "show");
            SHOW = exitMethod3;
            ExitMethod[] exitMethodArr = {exitMethod, exitMethod2, exitMethod3};
            $VALUES = exitMethodArr;
            $ENTRIES = EnumEntriesKt.enumEntries(exitMethodArr);
        }

        public static ExitMethod valueOf(String str) {
            return (ExitMethod) Enum.valueOf(ExitMethod.class, str);
        }

        public ExitMethod(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZ() {
        int iIntValue;
        Integer numLIZIZ;
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("setExit", true);
        C1859830yOA.LJIIIIZZ().getClass();
        C1859830yOA.LJFF("general_enterprise_change", traceLog);
        long serverTimeMillis = TimeUtils.getServerTimeMillis();
        C205056155n c205056155n = (C205056155n) LIZIZ.getValue();
        if (c205056155n != null && (numLIZIZ = c205056155n.LIZIZ()) != null) {
            iIntValue = numLIZIZ.intValue();
        } else {
            iIntValue = 0;
        }
        Keva keva = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1857550yKU.LIZIZ());
        sb.append("_exit_deadline");
        keva.storeLong(StringBuilderCache.release(sb), serverTimeMillis + (iIntValue * 86400000));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1857550yKU.LIZIZ());
        sb2.append("_click_count_");
        keva.storeInt(StringBuilderCache.release(sb2), 0);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C1857550yKU.LIZIZ());
        sb3.append("_show_count_");
        keva.storeInt(StringBuilderCache.release(sb3), 0);
    }

    public static void LIZIZ(ExitMethod source) {
        int iIntValue;
        Integer numLIZLLL;
        int iIntValue2;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        int i = C205058155p.LIZ[source.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LIZ();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            Keva keva = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1857550yKU.LIZIZ());
            sb.append("_click_count_");
            int i2 = keva.getInt(StringBuilderCache.release(sb), 0) + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1857550yKU.LIZIZ());
            sb2.append("_click_count_");
            keva.storeInt(StringBuilderCache.release(sb2), i2);
            C205056155n c205056155n = (C205056155n) LIZIZ.getValue();
            if (c205056155n != null && (numLIZ = c205056155n.LIZ()) != null) {
                iIntValue2 = numLIZ.intValue();
            } else {
                iIntValue2 = 1;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C1857550yKU.LIZIZ());
            sb3.append("_click_count_");
            if (keva.getInt(StringBuilderCache.release(sb3), 0) < iIntValue2) {
                return;
            }
            LIZ();
            return;
        }
        C205056155n c205056155n2 = (C205056155n) LIZIZ.getValue();
        if (c205056155n2 != null && (numLIZLLL = c205056155n2.LIZLLL()) != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 5;
        }
        Keva keva2 = LIZ;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(C1857550yKU.LIZIZ());
        sb4.append("_show_count_");
        if (keva2.getInt(StringBuilderCache.release(sb4), 0) < iIntValue) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(C1857550yKU.LIZIZ());
            sb5.append("_show_count_");
            int i3 = keva2.getInt(StringBuilderCache.release(sb5), 0) + 1;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(C1857550yKU.LIZIZ());
            sb6.append("_show_count_");
            keva2.storeInt(StringBuilderCache.release(sb6), i3);
            return;
        }
        LIZ();
    }
}

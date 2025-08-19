package com.ss.android.ugc.aweme.experiment;

import android.os.Build;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("hfreq_looper_printer")
/* loaded from: classes.dex */
public final class HFreqPrinterOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((HFreqPrinterOptAB$flags$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.experiment.HFreqPrinterOptAB$flags$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(Keva.getRepo("ab_repo_cold_boot").getInt("hfreq_looper_printer", 0));
        }
    });

    @JvmStatic
    public static final boolean LIZIZ() {
        boolean z;
        boolean z2 = false;
        if (((Number) LIZ.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            z2 = true;
        }
        return z & z2;
    }

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        int intValue = ABManager.getInstance().getIntValue(true, "hfreq_looper_printer", 31744, 0);
        System.out.println((Object) ("HFreqPrinterOptAB keva value " + intValue));
        keva.storeInt("hfreq_looper_printer", intValue);
    }
}

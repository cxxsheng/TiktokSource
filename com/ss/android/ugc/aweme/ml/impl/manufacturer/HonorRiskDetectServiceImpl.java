package com.ss.android.ugc.aweme.ml.impl.manufacturer;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.hihonor.android.os.Build;
import com.hihonor.android.security.riskdetect.TouchDetect;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class HonorRiskDetectServiceImpl {
    public static final Lazy<HonorRiskDetectServiceImpl> LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS338S0000000_40.get$arr$(649));
    public TouchDetect LIZ;
    public boolean LIZIZ;
    public float LIZJ = -100.0f;

    public static boolean LIZ() {
        try {
            String str = Build.MANUFACTURER;
            if (str == null) {
                return false;
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) upperCase, (CharSequence) "HONOR", false, 2, (Object) null) || Build.VERSION.SDK_INT < 31) {
                return false;
            }
            if (Build.VERSION.MAGIC_SDK_INT < 35) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.man2.hon", "gsup1", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}

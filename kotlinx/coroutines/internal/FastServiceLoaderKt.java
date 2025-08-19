package kotlinx.coroutines.internal;

import com.GlobalProxyLancet;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes3.dex */
public final class FastServiceLoaderKt {
    public static final boolean ANDROID_DETECTED;

    public static final boolean getANDROID_DETECTED() {
        return ANDROID_DETECTED;
    }

    static {
        Object objCreateFailure;
        try {
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Build");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        ANDROID_DETECTED = Result.m1873isSuccessimpl(objCreateFailure);
    }
}

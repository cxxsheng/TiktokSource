package com.ss.android.ugc.aweme.qrcode.scanner;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.plugin.api.ImplicitQRCodeDecodeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class ImplicitQRCodeDecoder {
    public static volatile ImplicitQRCodeDecodeService LIZIZ;
    public static final ImplicitQRCodeDecoder LIZ = new ImplicitQRCodeDecoder();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(848));

    public final void LIZ() {
        if (LIZIZ == null) {
            try {
                synchronized (this) {
                    if (LIZIZ == null) {
                        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.qrcode_pluginv2.DefaultImplicitQRCodeDecoder").newInstance();
                        if (objNewInstance instanceof ImplicitQRCodeDecodeService) {
                            LIZIZ = (ImplicitQRCodeDecodeService) objNewInstance;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.sca31.imp22", "indel2ifnee1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(5, "MediaQRCodeScanner", "create hidden-watermark decode service instance with exception");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}

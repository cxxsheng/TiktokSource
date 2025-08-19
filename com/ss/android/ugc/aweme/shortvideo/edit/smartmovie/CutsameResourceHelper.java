package com.ss.android.ugc.aweme.shortvideo.edit.smartmovie;

import X.C762600Tp1;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLETemplateMattingService;
import com.bytedance.ies.nleeditor.NLE;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.ugc.android.davinciresource.jni.DAVLogLevel;
import com.ss.ugc.android.davinciresource.jni.DAVLogger;
import com.ss.ugc.android.davinciresource.jni.DAVLoggerFunc;
import com.ss.ugc.android.davinciresource.jni.DAVNetworkClientDelegateWrapper;
import com.ss.ugc.android.davinciresource.jni.DAVUnZipFunc;
import com.ss.ugc.android.davinciresource.jni.DAVUnZipper;
import com.ss.ugc.android.davinciresource.jni.IDAVHTTPClientDelegateWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class CutsameResourceHelper {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static NLETemplateMattingService LJFF;

    static {
        TENativeLibsLoader.loadLibrary();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(409));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(410));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(413));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(412));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(411));
    }

    public static void LIZ() {
        NLE.LIZ.LIZIZ(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("DavinciResourceJni");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("NLEResourcesDAVJni");
        DAVNetworkClientDelegateWrapper.setHttpClientWrapper((IDAVHTTPClientDelegateWrapper) LIZ.getValue());
        DAVLogger.obtain().setDelegate((DAVLoggerFunc) LIZIZ.getValue());
        DAVUnZipper.setUnZipper((DAVUnZipFunc) LIZJ.getValue());
        DAVLogger.obtain().setLogLevel(DAVLogLevel.LEVEL_VERBOSE);
        C762600Tp1.LIZ = true;
    }
}

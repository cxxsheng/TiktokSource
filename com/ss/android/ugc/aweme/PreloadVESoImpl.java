package com.ss.android.ugc.aweme;

import X.C1766590vxm;
import X.C2268221DjV;
import X.C2317371Fga;
import X.InterfaceC527140Kf7;
import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Stopwatch;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.services.IPreloadVESo;
import com.ss.android.ugc.aweme.services.PreloadVESoStatus;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import dmt.av.video.loader.TELibraryLoaderManager;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PreloadVESoImpl implements IPreloadVESo {
    public static final Lazy<PreloadVESoImpl> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(284));
    public volatile PreloadVESoStatus LIZ = PreloadVESoStatus.UNLOAD;
    public volatile long LIZIZ = -1;
    public final Stopwatch LIZJ = Stopwatch.createUnstarted();
    public final InterfaceC527140Kf7 LIZLLL = C2317371Fga.LJJIIJ;
    public boolean LJ;

    @Override // com.ss.android.ugc.aweme.services.IPreloadVESo
    public final long getPreLoadVESoCostTime() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.IPreloadVESo
    public final PreloadVESoStatus getPreLoadVESoStatus() {
        return this.LIZ;
    }

    public static void LIZ() {
        TENativeLibsLoader.enableLoadOptLibrary(true);
        C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        c1766590vxm.LIZ(application).LIZ();
        TENativeLibsLoader.loadBase();
        DownloadableModelSupport.loadSo();
        C2268221DjV.LIZ().LJJJJLL().LIZ();
        C2268221DjV.LIZ().LJJJJLL().LIZIZ();
        if (StoryOptimizeSwitch.LJII()) {
            EffectPlatformExtension.LIZLLL();
            return;
        }
        Application applicationLIZIZ = C2268221DjV.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
        EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
    }

    @Override // com.ss.android.ugc.aweme.services.IPreloadVESo
    public final void preLoadVESo() {
        synchronized (this) {
            if (this.LJ) {
                return;
            }
            this.LJ = true;
            this.LIZJ.start();
            this.LIZ = PreloadVESoStatus.LOADING;
            this.LIZLLL.getClass();
            LIZ();
            NLE.LIZ.LIZIZ(true);
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameConsumerJni");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("CutSameJni");
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pre121", "pre1loveso", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.LIZ = PreloadVESoStatus.LOADED;
            this.LIZJ.stop();
            this.LIZIZ = this.LIZJ.elapsed(TimeUnit.MILLISECONDS);
            this.LIZJ.reset();
        }
    }
}

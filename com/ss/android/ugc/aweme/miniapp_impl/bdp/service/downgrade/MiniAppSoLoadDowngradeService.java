package com.ss.android.ugc.aweme.miniapp_impl.bdp.service.downgrade;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppSoLoadDowngradeService implements ISoLoadService {
    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService
    public final boolean shouldReportError(String str) {
        return ISoLoadService.DefaultImpls.shouldReportError(this, str);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService
    public final Throwable loadByLibName(String libName) {
        Intrinsics.checkNotNullParameter(libName, "libName");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load ");
            sb.append(libName);
            sb.append(" by downgrade service");
            BdpLogger.i("MiniAppSoLoadDowngradeService", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(libName);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load ");
            sb2.append(libName);
            sb2.append(" success by downgrade service");
            BdpLogger.i("MiniAppSoLoadDowngradeService", StringBuilderCache.release(sb2));
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.bd.se.dow5.min62", "loblib1na", "java/lang/Throwable", ProfileManager.VERSION);
            if (ISoLoadService.DefaultImpls.shouldReportError(this, libName)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load ");
                sb3.append(libName);
                sb3.append(" fail by downgrade service");
                BdpLogger.e("MiniAppSoLoadDowngradeService", StringBuilderCache.release(sb3), th);
                return th;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("load ");
            sb4.append(libName);
            sb4.append(" fail by downgrade service, ignored by rule");
            BdpLogger.d("MiniAppSoLoadDowngradeService", StringBuilderCache.release(sb4));
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ISoLoadService
    public final Throwable loadByPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load path ");
            sb.append(path);
            BdpLogger.i("MiniAppSoLoadDowngradeService", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(path);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("load path ");
            sb2.append(path);
            sb2.append(" success");
            BdpLogger.i("MiniAppSoLoadDowngradeService", StringBuilderCache.release(sb2));
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.bd.se.dow5.min62", "lobpat", "java/lang/Throwable", ProfileManager.VERSION);
            if (ISoLoadService.DefaultImpls.shouldReportError(this, path)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("load path ");
                sb3.append(path);
                sb3.append(" fail");
                BdpLogger.e("MiniAppSoLoadDowngradeService", StringBuilderCache.release(sb3), th);
                return th;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("load path ");
            sb4.append(path);
            sb4.append(" fail, ignored by rule");
            BdpLogger.d("MiniAppSoLoadDowngradeService", StringBuilderCache.release(sb4));
            return null;
        }
    }
}

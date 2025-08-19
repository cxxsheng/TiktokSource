package com.ss.android.ugc.aweme.social.utils;

import X.C2262561DaN;
import X.C2263821DcP;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.panda.network.response.CombineMixListResponse;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.social.experiment.PrivateTabDiskCacheSettings;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes21.dex */
public final class PrivateCacheUtil {
    public static final PrivateCacheUtil LIZ = new PrivateCacheUtil();

    public static void LIZIZ(CombineMixListResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!((Boolean) PrivateTabDiskCacheSettings.LIZ.getValue()).booleanValue()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PrivateCacheUtil$saveOnDiskAsync$1(response, null), 3, null);
    }

    public static File LIZ(String str) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir != null && fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir.getPath());
            sb.append(File.separator);
            sb.append("combine_mix_list");
            File file = new File(StringBuilderCache.release(sb));
            try {
                if (!file.exists() && !file.mkdirs()) {
                    PandaLog.LIZIZ("PrivateCacheUtil", "cacheFileOfCombineMixListResponse() cacheDir is null");
                    return null;
                }
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.ut.pri19", "cafiofcom14mixlires1", "java/lang/SecurityException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cacheFileOfCombineMixListResponse() error: ");
                sb2.append(e.getMessage());
                PandaLog.LIZIZ("PrivateCacheUtil", StringBuilderCache.release(sb2));
            }
            PandaLog.LIZLLL("PrivateCacheUtil", "cacheFileOfCombineMixListResponse() getFile success, uid: " + C2262561DaN.LIZ(str));
            StringBuilder sb3 = new StringBuilder();
            sb3.append(file.getPath());
            sb3.append(File.separator);
            C2263821DcP c2263821DcP = C2263821DcP.LIZIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("combine_file");
            sb4.append(str);
            sb3.append(c2263821DcP.LJIIIZ(StringBuilderCache.release(sb4)));
            return new File(sb3.toString());
        }
        PandaLog.LIZIZ("PrivateCacheUtil", "cacheFileOfCombineMixListResponse() cacheDir is null");
        return null;
    }
}

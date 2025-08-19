package com.ss.android.ugc.aweme.homepage.tetris.util;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class NewVersionUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NewVersionUtil$isNewVersionFirstColdLaunch$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.tetris.util.NewVersionUtil$isNewVersionFirstColdLaunch$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = NewVersionUtil.LIZ;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            boolean z = false;
            if (ProcessUtils.isMainProcess(appContextManager.getApplicationContext())) {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("prefs_feed_check", 1);
                long j = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("key_last_version_code", 0L);
                long updateVersionCode = appContextManager.getUpdateVersionCode();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isNewVersionFirstColdLaunch: ");
                sb.append(updateVersionCode);
                sb.append(", ");
                sb.append(j);
                ALog.d("NewHubbleHomePageSearchPlan", StringBuilderCache.release(sb));
                if (updateVersionCode != j) {
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("key_last_version_code", updateVersionCode);
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    });
}

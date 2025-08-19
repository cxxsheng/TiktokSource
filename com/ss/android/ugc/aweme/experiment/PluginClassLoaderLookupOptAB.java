package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("plugin_class_loader_lookup_opt_ab")
/* loaded from: classes.dex */
public final class PluginClassLoaderLookupOptAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PluginClassLoaderLookupOptAB$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.PluginClassLoaderLookupOptAB$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zLIZ = false;
            try {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = PluginClassLoaderLookupOptAB.LIZ;
                zLIZ = c385001UvLJ.LIZ("plugin_class_loader_lookup_opt_ab", "com/ss/android/ugc/aweme/experiment/PluginClassLoaderLookupOptAB", "ExpMira", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.PluginClassLoaderLookupOptAB$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zLIZ);
        }
    });
}

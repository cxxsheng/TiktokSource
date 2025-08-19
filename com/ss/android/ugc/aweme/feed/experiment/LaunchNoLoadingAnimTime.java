package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("launch_no_loading_anim_time")
/* loaded from: classes.dex */
public final class LaunchNoLoadingAnimTime {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.feed.experiment.LaunchNoLoadingAnimTime$time$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(Keva.getRepo("ab_repo_cold_boot").getLong("key_launch_no_loading_anim_time", 0L));
        }
    });

    @JvmStatic
    public static final void LIZ() {
        Keva.getRepo("ab_repo_cold_boot").storeLong("key_launch_no_loading_anim_time", ABManager.getInstance().getLongValue(true, "launch_no_loading_anim_time", 31744, 0L));
    }
}

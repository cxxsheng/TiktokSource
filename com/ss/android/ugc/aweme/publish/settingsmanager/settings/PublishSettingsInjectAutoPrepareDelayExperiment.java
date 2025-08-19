package com.ss.android.ugc.aweme.publish.settingsmanager.settings;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("awe_publish_architecture_auto_prepare_delay")
/* loaded from: classes.dex */
public final class PublishSettingsInjectAutoPrepareDelayExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PublishSettingsInjectAutoPrepareDelayExperiment$delay$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.publish.settingsmanager.settings.PublishSettingsInjectAutoPrepareDelayExperiment$delay$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PublishSettingsInjectAutoPrepareDelayExperiment.LIZ;
            return Long.valueOf(c385001UvLJ.LIZLLL(3L, "awe_publish_architecture_auto_prepare_delay", "com/ss/android/ugc/aweme/publish/settingsmanager/settings/PublishSettingsInjectAutoPrepareDelayExperiment", "ExpGroup2"));
        }
    });
}

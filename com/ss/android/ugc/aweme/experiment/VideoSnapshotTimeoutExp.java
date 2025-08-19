package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("feed_video_snapshot_timeout")
/* loaded from: classes.dex */
public final class VideoSnapshotTimeoutExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((VideoSnapshotTimeoutExp$value$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.VideoSnapshotTimeoutExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = VideoSnapshotTimeoutExp.LIZ;
            return Long.valueOf(c385001UvLJ.LIZLLL(5000L, "feed_video_snapshot_timeout", "com/ss/android/ugc/aweme/experiment/VideoSnapshotTimeoutExp", "default"));
        }
    });
}

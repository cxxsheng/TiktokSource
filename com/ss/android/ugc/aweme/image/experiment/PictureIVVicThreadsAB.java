package com.ss.android.ugc.aweme.image.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("pic_vvic_threads")
/* loaded from: classes.dex */
public final class PictureIVVicThreadsAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((PictureIVVicThreadsAB$counts$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.image.experiment.PictureIVVicThreadsAB$counts$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = PictureIVVicThreadsAB.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(1, "pic_vvic_threads", "com/ss/android/ugc/aweme/image/experiment/PictureIVVicThreadsAB", "default"));
        }
    });
}

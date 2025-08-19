package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("jato_profile_installer_baseart_limit")
/* loaded from: classes.dex */
public final class ProfileInstallerBaseArtLimitAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ProfileInstallerBaseArtLimitAB$limit$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.experiment.ProfileInstallerBaseArtLimitAB$limit$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ProfileInstallerBaseArtLimitAB.LIZ;
            return Long.valueOf(c385001UvLJ.LIZLLL(0L, "jato_profile_installer_baseart_limit", "com/ss/android/ugc/aweme/experiment/ProfileInstallerBaseArtLimitAB", "default"));
        }
    });
}

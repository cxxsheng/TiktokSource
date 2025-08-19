package com.ss.android.ugc.aweme.nunki;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("familiar_story_task_degrade")
/* loaded from: classes.dex */
public final class FamiliarStoryTaskDegradeAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((FamiliarStoryTaskDegradeAB$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.nunki.FamiliarStoryTaskDegradeAB$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = FamiliarStoryTaskDegradeAB.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("familiar_story_task_degrade", "com/ss/android/ugc/aweme/nunki/FamiliarStoryTaskDegradeAB", "ExpGroup2", false));
        }
    });
}

package com.ss.android.ugc.aweme.property;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tools_alog_enable_level")
/* loaded from: classes.dex */
public final class ToolsALogEnableLevel {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ToolsALogEnableLevel$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.property.ToolsALogEnableLevel$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ToolsALogEnableLevel.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(2, "tools_alog_enable_level", "com/ss/android/ugc/aweme/property/ToolsALogEnableLevel", "ExpGroup2"));
        }
    });

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}

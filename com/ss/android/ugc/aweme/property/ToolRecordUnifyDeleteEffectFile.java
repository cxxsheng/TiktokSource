package com.ss.android.ugc.aweme.property;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("tool_record_unify_delete_effect_files")
/* loaded from: classes.dex */
public final class ToolRecordUnifyDeleteEffectFile {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ToolRecordUnifyDeleteEffectFile$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.property.ToolRecordUnifyDeleteEffectFile$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = ToolRecordUnifyDeleteEffectFile.LIZ;
            return Integer.valueOf(c385001UvLJ.LIZJ(0, "tool_record_unify_delete_effect_files", "com/ss/android/ugc/aweme/property/ToolRecordUnifyDeleteEffectFile", "ExpGroup2"));
        }
    });

    @JvmStatic
    public static final boolean LIZ(int i) {
        if ((i & ((Number) LIZ.getValue()).intValue()) != 0) {
            return true;
        }
        return false;
    }
}

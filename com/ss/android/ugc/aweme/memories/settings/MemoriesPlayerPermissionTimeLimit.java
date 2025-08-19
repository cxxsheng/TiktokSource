package com.ss.android.ugc.aweme.memories.settings;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@SettingsKey("past_memory_permission_dialog_time_limit")
/* loaded from: classes24.dex */
public final class MemoriesPlayerPermissionTimeLimit {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(407));

    public static long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }
}

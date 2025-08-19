package com.ss.android.ugc.aweme.property;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("tools_ai_creation_aisuite_maxcount")
/* loaded from: classes2.dex */
public final class AICreationSuiteMaxCount {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(407));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}

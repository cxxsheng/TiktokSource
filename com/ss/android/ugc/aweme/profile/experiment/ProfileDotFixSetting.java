package com.ss.android.ugc.aweme.profile.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@SettingsKey("profile_dot_memory_leak_fix")
/* loaded from: classes14.dex */
public final class ProfileDotFixSetting {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(535));
        LIZ = lazy;
        LIZIZ = ((Boolean) lazy.getValue()).booleanValue();
    }
}

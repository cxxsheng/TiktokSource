package com.bytedance.ies.security.settings;

import X.C1989007jx;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@SettingsKey("multi_platform_safe_settings_v3")
/* loaded from: classes14.dex */
public final class MultiPlatformSafeSettings {
    public static final MultiPlatformSafeSettings INSTANCE = new MultiPlatformSafeSettings();

    @Group
    public static final C1989007jx LIZ = new C1989007jx(false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(52));

    public final boolean enableMultiPlatform() {
        return ((C1989007jx) LIZIZ.getValue()).LIZ();
    }
}

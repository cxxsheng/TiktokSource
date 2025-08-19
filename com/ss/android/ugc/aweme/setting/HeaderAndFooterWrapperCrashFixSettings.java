package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("header_and_footer_wrapper_crash_fix")
/* loaded from: classes17.dex */
public final class HeaderAndFooterWrapperCrashFixSettings {

    @Group(isDefault = true, value = "开启")
    public static final int OPEN = 1;
    public static final HeaderAndFooterWrapperCrashFixSettings INSTANCE = new HeaderAndFooterWrapperCrashFixSettings();
    public static final Lazy isOpen$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(834));

    public final boolean isOpen() {
        return ((Boolean) isOpen$delegate.getValue()).booleanValue();
    }
}

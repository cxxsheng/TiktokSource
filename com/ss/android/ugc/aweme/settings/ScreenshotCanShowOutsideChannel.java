package com.ss.android.ugc.aweme.settings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("screenshot_can_show_outside_channel")
/* loaded from: classes17.dex */
public final class ScreenshotCanShowOutsideChannel {
    public static final ScreenshotCanShowOutsideChannel LIZ = new ScreenshotCanShowOutsideChannel();

    @Group(isDefault = true)
    public static final boolean LIZIZ = true;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(840));

    public static final boolean getCanShow() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}

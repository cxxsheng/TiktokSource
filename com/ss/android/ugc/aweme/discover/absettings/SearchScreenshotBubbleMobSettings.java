package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_screenshot_bubble_switch")
/* loaded from: classes20.dex */
public final class SearchScreenshotBubbleMobSettings {
    public static final SearchScreenshotBubbleMobSettings INSTANCE = new SearchScreenshotBubbleMobSettings();

    @Group(isDefault = true, value = "默认打开")
    public static final int LIZ = 1;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(119));

    public final boolean getEnable() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}

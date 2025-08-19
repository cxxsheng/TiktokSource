package com.ss.android.ugc.aweme.im.zoom;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_large_font_view_zoom_opt_switcher")
/* loaded from: classes29.dex */
public final class IMLargeFontModeOptSwitcher {

    @Group
    public static final LargeFontBlockList LIZ = new LargeFontBlockList();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(738));

    public static LargeFontBlockList LIZ() {
        return (LargeFontBlockList) LIZIZ.getValue();
    }
}

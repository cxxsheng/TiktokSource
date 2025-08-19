package com.ss.android.ugc.aweme.im.zoom;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("im_large_font_view_zoom_opt_local_class_fix")
/* loaded from: classes38.dex */
public final class IMLargeFontModelLocalClassFix {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(CameraPositionSearchWaitTime.DEFAULT));

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}

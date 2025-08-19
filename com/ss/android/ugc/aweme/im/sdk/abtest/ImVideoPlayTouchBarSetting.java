package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1740710vI2;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_video_play_seek_bar_touch_height")
/* loaded from: classes17.dex */
public final class ImVideoPlayTouchBarSetting {
    public static final Lazy LIZ;
    public static final float LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(698));
        LIZ = lazy;
        LIZIZ = UIUtils.dip2Px(C1740710vI2.LIZJ(), ((Number) lazy.getValue()).floatValue());
    }
}

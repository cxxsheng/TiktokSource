package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_upload_gif_max_size")
/* loaded from: classes29.dex */
public final class EmojiSizeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(150));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}

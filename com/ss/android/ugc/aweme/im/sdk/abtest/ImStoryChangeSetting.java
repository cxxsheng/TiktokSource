package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_pic4pic_msg_detect_count")
/* loaded from: classes29.dex */
public final class ImStoryChangeSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(587));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}

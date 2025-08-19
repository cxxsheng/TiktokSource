package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("comment_multi_images_count_setting")
/* loaded from: classes18.dex */
public final class CommentMultiImageCountSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(330));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}

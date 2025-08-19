package com.ss.android.ugc.aweme.emoji.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@SettingsKey("im_emoji_flashing_black_settings")
/* loaded from: classes19.dex */
public final class AbEmojiFlashingBlackListSettings {

    @Group(isDefault = true)
    public static final int[] LIZ = new int[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(230));

    public static boolean LIZ(int i) {
        return !ArraysKt___ArraysKt.contains((int[]) LIZIZ.getValue(), i);
    }
}

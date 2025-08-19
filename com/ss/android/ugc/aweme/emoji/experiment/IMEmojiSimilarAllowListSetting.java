package com.ss.android.ugc.aweme.emoji.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("emoji_similar_type_allow_list")
/* loaded from: classes29.dex */
public final class IMEmojiSimilarAllowListSetting {

    @Group(isDefault = true, value = "默认配置")
    public static final int[] LIZ = {2, 13, 14, 18, 19, 21};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS332S0000000_34.get$arr$(41));
}

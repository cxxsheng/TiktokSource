package com.ss.android.ugc.aweme.emoji.experiment;

import X.C1747310vSg;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_audio_emoji_setting")
/* loaded from: classes29.dex */
public final class IMAudioEmojiSetting {

    @Group(isDefault = true, value = "默认打开")
    public static final C1747310vSg LIZ = new C1747310vSg();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS332S0000000_34.get$arr$(36));

    public static boolean LIZ() {
        if (((C1747310vSg) LIZIZ.getValue()).LIZ() == 1) {
            return true;
        }
        return false;
    }
}

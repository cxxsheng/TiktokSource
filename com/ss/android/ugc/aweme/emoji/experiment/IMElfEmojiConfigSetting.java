package com.ss.android.ugc.aweme.emoji.experiment;

import X.C0UUV;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_elfemoji_entrance_setting")
/* loaded from: classes13.dex */
public final class IMElfEmojiConfigSetting {

    @Group(isDefault = true, value = "默认打开")
    public static final C0UUV LIZ = new C0UUV(true, Boolean.TRUE);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(467));

    public static boolean LIZ() {
        C0UUV c0uuv = (C0UUV) LIZIZ.getValue();
        if (c0uuv != null && c0uuv.LIZIZ()) {
            return true;
        }
        return false;
    }
}

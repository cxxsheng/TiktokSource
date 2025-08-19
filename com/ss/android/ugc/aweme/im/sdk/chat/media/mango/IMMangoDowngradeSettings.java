package com.ss.android.ugc.aweme.im.sdk.chat.media.mango;

import X.C2256461DDl;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("im_mango_play_sticker_downgrade_settings")
/* loaded from: classes44.dex */
public final class IMMangoDowngradeSettings {

    @Group(isDefault = true, value = "不降级")
    public static final C2256461DDl LIZ = new C2256461DDl(false, true, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(268));

    public static C2256461DDl LIZ() {
        return (C2256461DDl) LIZIZ.getValue();
    }
}

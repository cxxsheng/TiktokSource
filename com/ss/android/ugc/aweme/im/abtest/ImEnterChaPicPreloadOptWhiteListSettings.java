package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_enter_chat_preload_opt_white_list_setting")
/* loaded from: classes29.dex */
public final class ImEnterChaPicPreloadOptWhiteListSettings {

    @Group(isDefault = true, value = "默认白名单")
    public static final int[] LIZ;
    public static final Lazy LIZIZ;

    static {
        new ImEnterChaPicPreloadOptWhiteListSettings();
        LIZ = new int[]{7, 1001};
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(229));
    }
}

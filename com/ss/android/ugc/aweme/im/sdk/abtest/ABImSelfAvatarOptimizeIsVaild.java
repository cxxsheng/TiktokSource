package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_skylight_self_hidden_biz_str")
/* loaded from: classes31.dex */
public final class ABImSelfAvatarOptimizeIsVaild {
    public static final ABImSelfAvatarOptimizeIsVaild LIZ = new ABImSelfAvatarOptimizeIsVaild();
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(426));
        LIZIZ = lazy;
        LIZJ = Intrinsics.areEqual(lazy.getValue(), ProfileManager.VERSION);
    }
}

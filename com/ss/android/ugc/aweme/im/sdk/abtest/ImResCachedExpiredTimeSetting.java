package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C959010axE;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_pic_cached_expired_setting")
/* loaded from: classes17.dex */
public final class ImResCachedExpiredTimeSetting {

    @Group(isDefault = true, value = "默认关闭缓存有效期,时长为7天")
    public static final C959010axE LIZ = new C959010axE(0, 604800);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(691));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(692));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(693));
}

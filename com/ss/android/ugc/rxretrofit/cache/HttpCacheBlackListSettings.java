package com.ss.android.ugc.rxretrofit.cache;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_http_cache_black_list")
/* loaded from: classes17.dex */
public final class HttpCacheBlackListSettings {
    public static final HttpCacheBlackListSettings LIZ = new HttpCacheBlackListSettings();

    @Group(isDefault = true, value = "default")
    public static final String[] LIZIZ = {"im/user/friend/recommend/"};
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(873));
}

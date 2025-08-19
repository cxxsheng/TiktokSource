package com.ss.android.ugc.aweme.commercialize.feed.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("ad_screen_brightness_opt")
/* loaded from: classes17.dex */
public final class AdScreenBrightnessOpt {

    @Group(isDefault = true, value = "亮度配置")
    public static final SearchAdBrightnessConfig LIZ = new SearchAdBrightnessConfig(-1, 1.0f, 1.0f, CollectionsKt__CollectionsKt.emptyList(), -1, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(415));

    public static final SearchAdBrightnessConfig LIZ() {
        return (SearchAdBrightnessConfig) LIZIZ.getValue();
    }
}

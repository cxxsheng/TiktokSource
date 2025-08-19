package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C19908112o8;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("im_push_guide_banner_default_config")
/* loaded from: classes36.dex */
public final class ImPushGuideBannerSettings {
    public static final Map<String, Integer> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(153));

    @Group(isDefault = true, value = "默认banner不走psort, 点击设置为仅打开朋友通知")
    public static final C19908112o8 LIZJ = new C19908112o8(0, null, 3, null);
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(571));
}

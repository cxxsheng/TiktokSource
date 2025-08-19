package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C14S9;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_push_guide_banner_frequency")
/* loaded from: classes37.dex */
public final class TabPushGuideSettings {

    @Group(isDefault = true, value = "常驻浮条频控设置")
    public static final C14S9 LIZ = new C14S9(1.0d, 1000, 20, 7.0d);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(390));

    public static C14S9 LIZ() {
        return (C14S9) LIZIZ.getValue();
    }
}

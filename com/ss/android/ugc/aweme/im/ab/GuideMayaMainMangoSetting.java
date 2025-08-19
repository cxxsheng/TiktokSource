package com.ss.android.ugc.aweme.im.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;

@SettingsKey("guide_maya_main_mango_source")
/* loaded from: classes38.dex */
public final class GuideMayaMainMangoSetting {

    @Group(isDefault = true, value = "mango25主会场场景列表")
    public static final String[] LIZ = {"mango25_luckycards", "mango25_unionflavor", "mango25_luckytrain"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(BuildConfig.VERSION_CODE));
}

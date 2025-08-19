package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C20304214Qb;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("im_url_parse_to_video_setting")
/* loaded from: classes37.dex */
public final class ImUrlParseToVideoSetting {

    @Group(isDefault = true, value = "默认关闭")
    public static final C20304214Qb LIZ = new C20304214Qb(360, true, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS339S0000000_41.get$arr$(388));

    public static boolean LIZ() {
        return ((C20304214Qb) LIZIZ.getValue()).LIZLLL();
    }
}

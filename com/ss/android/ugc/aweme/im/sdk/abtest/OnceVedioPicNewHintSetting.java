package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

@SettingsKey("once_picture_and_vedio_new_hint")
/* loaded from: classes6.dex */
public final class OnceVedioPicNewHintSetting {
    public static final OnceVedioPicNewHintSetting LIZ = new OnceVedioPicNewHintSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(311));

    public static boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}

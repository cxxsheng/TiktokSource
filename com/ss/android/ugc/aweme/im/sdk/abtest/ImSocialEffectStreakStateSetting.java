package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C968840bD5;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_streak_state_reflections")
/* loaded from: classes17.dex */
public final class ImSocialEffectStreakStateSetting {

    @Group(isDefault = true)
    public static final C968840bD5 LIZ;
    public static final Lazy LIZIZ;

    static {
        C968840bD5 c968840bD5 = new C968840bD5();
        c968840bD5.LJFF(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, 3), TuplesKt.to(2, 2), TuplesKt.to(3, 1), TuplesKt.to(4, 0)));
        LIZ = c968840bD5;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(696));
    }
}

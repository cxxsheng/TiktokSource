package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C968840bD5;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_streak_reflections")
/* loaded from: classes17.dex */
public final class ImSocialEffectStreakRelationSetting {

    @Group(isDefault = true)
    public static final C968840bD5 LIZ;
    public static final Lazy LIZIZ;

    static {
        C968840bD5 c968840bD5 = new C968840bD5();
        c968840bD5.LJ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("couple", 1), TuplesKt.to("bosom", 2), TuplesKt.to("mate", 3), TuplesKt.to("family", 4), TuplesKt.to("soulmate", 5)));
        LIZ = c968840bD5;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(695));
    }
}

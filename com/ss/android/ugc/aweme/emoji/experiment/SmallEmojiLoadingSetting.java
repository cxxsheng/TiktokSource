package com.ss.android.ugc.aweme.emoji.experiment;

import X.C083C;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_system_emoji_mob_settings")
/* loaded from: classes45.dex */
public final class SmallEmojiLoadingSetting {

    @Group(isDefault = true, value = "")
    public static final C083C LIZ = new C083C(Boolean.TRUE, 24, 60L, Double.valueOf(0.001d));
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final Integer LIZLLL;
    public static final Long LJ;
    public static final Double LJFF;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(295));
        LIZIZ = lazy;
        LIZJ = Intrinsics.areEqual(((C083C) lazy.getValue()).LIZ(), Boolean.TRUE);
        LIZLLL = ((C083C) lazy.getValue()).LIZJ();
        LJ = ((C083C) lazy.getValue()).LIZIZ();
        LJFF = ((C083C) lazy.getValue()).LIZLLL();
    }
}

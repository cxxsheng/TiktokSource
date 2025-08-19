package com.ss.android.ugc.aweme.feed.fakeicon;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class FakeIconStatusSore {
    public static boolean LIZJ;
    public static Boolean LJ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(209));
    public static String LIZIZ = "";
    public static int LIZLLL = -1;
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(208));

    public static String LIZ() {
        return (String) LJFF.getValue();
    }

    public static Keva LIZLLL() {
        return (Keva) LIZ.getValue();
    }

    public static int LIZIZ() {
        if (LIZLLL == -1) {
            LIZLLL = LIZLLL().getInt("dialog_show_times", 0);
        }
        return LIZLLL;
    }

    public static String LIZJ() {
        if (Intrinsics.areEqual(LIZIZ, "")) {
            String string = LIZLLL().getString("launch_not_from_desk_date", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZIZ = string;
        }
        return LIZIZ;
    }

    public static boolean LJ() {
        if (LJ == null) {
            LJ = Boolean.valueOf(LIZLLL().getBoolean("icon_added", false));
        }
        Boolean bool = LJ;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }
}

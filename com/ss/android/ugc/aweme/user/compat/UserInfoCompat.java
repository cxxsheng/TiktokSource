package com.ss.android.ugc.aweme.user.compat;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UserInfoCompat {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(967));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("assist_register_");
        sb.append(uid);
        kevaLIZ.storeInt(StringBuilderCache.release(sb), 1);
    }

    public static String LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("safe_mobile_");
        sb.append(uid);
        String string = kevaLIZ.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static void LIZLLL(String str, String str2) {
        if ((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) {
            return;
        }
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("safe_login_number_");
        sb.append(str);
        kevaLIZ.storeString(StringBuilderCache.release(sb), str2);
    }

    public static void LJ(String uid, String safeMobileInfo) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(safeMobileInfo, "safeMobileInfo");
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("safe_mobile_");
        sb.append(uid);
        kevaLIZ.storeString(StringBuilderCache.release(sb), safeMobileInfo);
    }
}

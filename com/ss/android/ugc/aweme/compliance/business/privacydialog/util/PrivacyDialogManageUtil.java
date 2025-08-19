package com.ss.android.ugc.aweme.compliance.business.privacydialog.util;

import X.C840820Wrt;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PrivacyDialogManageUtil {
    public static final SharedPreferences LIZ;
    public static final Lazy LIZIZ;

    static {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), "MainTabPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        LIZ = sharedPreferences;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(206));
    }
}

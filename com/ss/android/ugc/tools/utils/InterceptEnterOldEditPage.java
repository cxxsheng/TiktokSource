package com.ss.android.ugc.tools.utils;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

@ABKey("studio_intercept_enter_old_edit_page")
/* loaded from: classes10.dex */
public final class InterceptEnterOldEditPage {

    @Group(isDefault = true, value = "默认")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(431));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(432));

    public static boolean LIZ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return !((Set) LIZJ.getValue()).contains(source);
    }
}

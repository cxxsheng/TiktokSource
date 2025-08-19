package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("app_compat_skip_inset_list")
/* loaded from: classes31.dex */
public final class AppCompatSkipInsetList {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(251));

    public static boolean LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String str = (String) LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(str, "<get-value>(...)");
        return StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) name, true);
    }
}

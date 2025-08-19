package com.ss.android.ugc.aweme.profile;

import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FunctoolsKt {
    public static final <T, R> Function1<T, R> LIZ(Function1<? super T, ? extends R> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return new ALambdaS897S0100000_13(f, (Function1<Object, ? extends Object>) 607);
    }

    public static final float LIZJ(float f) {
        return UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), f);
    }

    public static final String LIZIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String simpleName = obj.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}

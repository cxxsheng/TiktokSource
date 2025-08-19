package com.ss.android.ugc.aweme.im.extension;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FunctionExtensionKt {
    public static final String getTAG(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        String simpleName = obj.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }
}

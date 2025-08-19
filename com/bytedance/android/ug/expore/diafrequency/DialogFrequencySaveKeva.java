package com.bytedance.android.ug.expore.diafrequency;

import com.bytedance.keva.Keva;
import com.example.ug.explore.api.DialogKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class DialogFrequencySaveKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(11));

    public static String LIZ(DialogKey dialogKey) {
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String string = ((Keva) value).getString(dialogKey.getValue(), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}

package com.bytedance.android.ug.expore.widget.tool;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class CameraAppWidgetKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(62));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(63));

    @JvmStatic
    public static final int LIZ() {
        return LIZJ().getInt("camera_widget_show_count", 0);
    }

    public static Keva LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    @JvmStatic
    public static final String LIZIZ(int i) {
        Keva kevaLIZJ = LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("_show_from");
        String string = kevaLIZJ.getString(StringBuilderCache.release(sb), "default");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}

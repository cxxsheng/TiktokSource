package com.bytedance.ies.ugc.aweme.hunter.view.regionimg;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RegionBitmapManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(34));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(35));

    public static String LIZ(String url, Rect rect) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(rect, "rect");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pos: ");
        sb.append(rect.top / rect.height());
        sb.append("  ");
        sb.append(rect);
        sb.append('-');
        sb.append(url.hashCode());
        return StringBuilderCache.release(sb);
    }
}

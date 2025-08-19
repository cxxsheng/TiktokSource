package com.bytedance.ies.bullet.ug;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BulletOptimizeConfig {
    public final SDKInitializer LIZ;
    public List<String> LIZIZ;
    public List<String> LIZJ;

    public final String toString() {
        StringBuilder sb = new StringBuilder("preloadPages\n");
        for (String str : this.LIZIZ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("  ");
            sb2.append(str);
            sb.append(StringBuilderCache.release(sb2));
        }
        sb.append("prefetchPages\n");
        for (String str2 : this.LIZJ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("  ");
            sb3.append(str2);
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void setPrefetchPages(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZJ = list;
    }

    public final void setPreloadPages(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.LIZIZ = list;
    }

    public BulletOptimizeConfig(SDKInitializer initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        this.LIZ = initializer;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }
}

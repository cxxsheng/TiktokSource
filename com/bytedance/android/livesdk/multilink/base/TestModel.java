package com.bytedance.android.livesdk.multilink.base;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TestModel {
    public int LIZ = 100;
    public String LIZIZ = "test";

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("a = ");
        sb.append(this.LIZ);
        sb.append(", b = ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final void setA(int i) {
        this.LIZ = i;
    }

    public final void setB(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}

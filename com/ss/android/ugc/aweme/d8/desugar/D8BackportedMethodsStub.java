package com.ss.android.ugc.aweme.d8.desugar;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintStream;

/* loaded from: classes.dex */
public class D8BackportedMethodsStub {
    public int a;
    public double b;
    public boolean c;

    public void foo() {
        int i;
        long j = this.a;
        int i2 = (int) (j ^ (j >>> 32));
        long jDoubleToLongBits = Double.doubleToLongBits(this.b);
        int i3 = (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
        if (this.c) {
            i = 1231;
        } else {
            i = 1237;
        }
        PrintStream printStream = System.out;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("v1=");
        sb.append(i2);
        printStream.println(StringBuilderCache.release(sb));
        PrintStream printStream2 = System.out;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("v2=");
        sb2.append(i3);
        printStream2.println(StringBuilderCache.release(sb2));
        PrintStream printStream3 = System.out;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("v3=");
        sb3.append(i);
        printStream3.println(StringBuilderCache.release(sb3));
    }
}

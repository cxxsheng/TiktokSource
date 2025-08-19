package com.bytedance.frameworks.baselib.netx.cache.disk;

import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DiskCache {
    public final int LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final int LIZLLL;
    public final File LJ;
    public final long LJFF;

    public DiskCache(File cacheDir, long j) {
        Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
        this.LJ = cacheDir;
        this.LJFF = j;
        this.LIZ = 1;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 13));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(15));
        this.LIZLLL = 1;
    }
}

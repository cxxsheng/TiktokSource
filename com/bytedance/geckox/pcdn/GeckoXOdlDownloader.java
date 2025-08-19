package com.bytedance.geckox.pcdn;

import X.C1560850qbw;
import com.bytedance.android.live.pcdn.api.IPCDNDownloader;
import com.bytedance.geckox.buffer.stream.BufferOutputStream;
import com.bytedance.iesgurd.meta.PrepareMeta;
import java.io.File;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class GeckoXOdlDownloader {
    public static volatile IPCDNDownloader LJII;
    public static volatile File LJIIIIZZ;
    public final int LIZ = LJI.incrementAndGet();
    public final IPCDNDownloader LIZIZ = LJII;
    public final String LIZJ;
    public final String LIZLLL;
    public final PrepareMeta LJ;
    public final BufferOutputStream LJFF;
    public static final C1560850qbw LJIIJ = new Object() { // from class: X.0qbw
    };
    public static final AtomicInteger LJI = new AtomicInteger(0);
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(112));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0262 A[Catch: all -> 0x029d, TRY_ENTER, TryCatch #4 {all -> 0x029d, blocks: (B:54:0x0262, B:55:0x0263, B:56:0x0286, B:57:0x0287, B:58:0x029c), top: B:86:0x0130 }] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [T, java.io.File] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.geckox.pcdn.GeckoXOdlDownloader.LIZ():void");
    }

    public GeckoXOdlDownloader(String str, String str2, PrepareMeta prepareMeta, BufferOutputStream bufferOutputStream) {
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = prepareMeta;
        this.LJFF = bufferOutputStream;
    }
}

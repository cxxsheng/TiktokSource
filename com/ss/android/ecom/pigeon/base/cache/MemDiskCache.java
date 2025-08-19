package com.ss.android.ecom.pigeon.base.cache;

import X.C1099020eb3;
import X.InterfaceC1099000eb1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.jakewharton.disklrucache.DiskLruCache;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class MemDiskCache<V> {
    public final File LIZ;
    public final InterfaceC1099000eb1<V> LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final Lazy LJ;
    public DiskLruCache LJFF;

    public final ConcurrentHashMap<String, V> LIZIZ() {
        return (ConcurrentHashMap) this.LJ.getValue();
    }

    public final void invalidate() {
        synchronized (this) {
            LIZIZ().clear();
            DiskLruCache diskLruCache = this.LJFF;
            if (diskLruCache != null) {
                diskLruCache.delete();
            }
        }
    }

    public final void LIZLLL() {
        if (this.LJFF != null) {
            return;
        }
        synchronized (this) {
            if (this.LJFF == null) {
                if (!this.LIZ.mkdirs() && (!this.LIZ.exists() || !this.LIZ.isDirectory())) {
                } else {
                    this.LJFF = DiskLruCache.open(this.LIZ, this.LIZJ, 2, 10485760L);
                }
            }
        }
    }

    public final void LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZLLL();
        LIZIZ().remove(key);
        try {
            DiskLruCache diskLruCache = this.LJFF;
            if (diskLruCache != null) {
                diskLruCache.remove(key);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ba.ca.MemDiskCache", "rem", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final V LIZ(java.lang.String r15) throws java.lang.Throwable {
        /*
            r14 = this;
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/lang/Exception"
            java.lang.String r5 = "g"
            java.lang.String r4 = "c.s.a.eco.pig.ba.ca.MemDiskCache"
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
            r14.LIZLLL()
            java.util.concurrent.ConcurrentHashMap r0 = r14.LIZIZ()
            java.lang.Object r0 = r0.get(r15)
            if (r0 == 0) goto L1b
            return r0
        L1b:
            com.jakewharton.disklrucache.DiskLruCache r0 = r14.LJFF     // Catch: java.lang.Exception -> L26
            if (r0 == 0) goto L24
            com.jakewharton.disklrucache.DiskLruCache$Snapshot r3 = r0.get(r15)     // Catch: java.lang.Exception -> L26
            goto L2b
        L24:
            r3 = 0
            goto L2b
        L26:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            r3 = 0
        L2b:
            if (r3 == 0) goto L80
            r0 = 1
            java.lang.String r1 = r3.getString(r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L78
            java.lang.String r0 = "snapshot.getString(1)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L78
            java.lang.Long r0 = kotlin.text.StringsKt.toLongOrNull(r1)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L78
            r12 = 0
            if (r0 == 0) goto L48
            long r10 = r0.longValue()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L78
        L43:
            long r8 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L78
            goto L4b
        L48:
            r10 = 0
            goto L43
        L4b:
            long r1 = r14.LIZLLL     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            long r1 = r1 + r10
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 > 0) goto L67
            int r0 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r0 == 0) goto L67
            X.0eb1<V> r2 = r14.LIZIZ     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L71
            r0 = 0
            java.lang.String r1 = r3.getString(r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L78
            java.lang.String r0 = "snapshot.getString(0)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L78
            com.ss.android.ecom.pigeon.user.dto.ShopInfo r1 = r2.LIZ(r1)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L78
            goto L6b
        L67:
            r14.LIZJ(r15)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L78
            r1 = 0
        L6b:
            r3.close()
            goto L81
        L6f:
            r0 = move-exception
            goto L79
        L71:
            r0 = move-exception
            goto L74
        L73:
            r0 = move-exception
        L74:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L78
            goto L7d
        L78:
            r0 = move-exception
        L79:
            r3.close()
            throw r0
        L7d:
            r3.close()
        L80:
            r1 = 0
        L81:
            if (r1 == 0) goto L8a
            java.util.concurrent.ConcurrentHashMap r0 = r14.LIZIZ()
            r0.put(r15, r1)
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ecom.pigeon.base.cache.MemDiskCache.LIZ(java.lang.String):java.lang.Object");
    }

    public MemDiskCache(File cachePath, C1099020eb3 cacheItemSerializer, long j) {
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        Intrinsics.checkNotNullParameter(cacheItemSerializer, "cacheItemSerializer");
        this.LIZ = cachePath;
        this.LIZIZ = cacheItemSerializer;
        this.LIZJ = 1;
        this.LIZLLL = j;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(104));
    }
}

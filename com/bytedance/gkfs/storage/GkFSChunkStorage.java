package com.bytedance.gkfs.storage;

import X.AbstractC2221171Bpo;
import X.C1561060qcH;
import X.C2221131Bpk;
import X.C2221151Bpm;
import X.C2221211Bps;
import X.C2221271Bpy;
import com.bytedance.gkfs.UtilsKt$traceTime$1$1;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GkFSChunkStorage {
    public static GkFSCombinedChunkIndexing LIZIZ;
    public static final C1561060qcH LIZ = new C1561060qcH();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final ReentrantReadWriteLock LIZLLL = new ReentrantReadWriteLock();

    /* JADX WARN: Removed duplicated region for block: B:110:0x027a A[Catch: all -> 0x03a0, TRY_ENTER, TryCatch #0 {all -> 0x03a0, blocks: (B:5:0x001f, B:8:0x002a, B:9:0x002d, B:10:0x005a, B:12:0x0060, B:13:0x0083, B:15:0x0089, B:17:0x0099, B:19:0x00a2, B:20:0x00a4, B:22:0x00a8, B:23:0x00ab, B:25:0x00b5, B:26:0x00b8, B:28:0x00c5, B:29:0x00dc, B:30:0x00e2, B:32:0x00fa, B:34:0x0105, B:35:0x0108, B:37:0x010e, B:38:0x0113, B:40:0x011d, B:42:0x0128, B:107:0x0272, B:110:0x027a, B:111:0x02a4, B:113:0x02aa, B:115:0x02b3, B:117:0x02b9, B:118:0x02c0, B:119:0x02c8, B:121:0x02ce, B:123:0x02e6, B:124:0x02e9, B:125:0x02f3, B:126:0x031c, B:106:0x0266, B:128:0x0328, B:129:0x0332, B:131:0x0338, B:132:0x0345, B:133:0x036b, B:135:0x0371, B:137:0x0382, B:139:0x0389, B:140:0x038b), top: B:149:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02aa A[Catch: all -> 0x03a0, TryCatch #0 {all -> 0x03a0, blocks: (B:5:0x001f, B:8:0x002a, B:9:0x002d, B:10:0x005a, B:12:0x0060, B:13:0x0083, B:15:0x0089, B:17:0x0099, B:19:0x00a2, B:20:0x00a4, B:22:0x00a8, B:23:0x00ab, B:25:0x00b5, B:26:0x00b8, B:28:0x00c5, B:29:0x00dc, B:30:0x00e2, B:32:0x00fa, B:34:0x0105, B:35:0x0108, B:37:0x010e, B:38:0x0113, B:40:0x011d, B:42:0x0128, B:107:0x0272, B:110:0x027a, B:111:0x02a4, B:113:0x02aa, B:115:0x02b3, B:117:0x02b9, B:118:0x02c0, B:119:0x02c8, B:121:0x02ce, B:123:0x02e6, B:124:0x02e9, B:125:0x02f3, B:126:0x031c, B:106:0x0266, B:128:0x0328, B:129:0x0332, B:131:0x0338, B:132:0x0345, B:133:0x036b, B:135:0x0371, B:137:0x0382, B:139:0x0389, B:140:0x038b), top: B:149:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2221251Bpw LIZJ() {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gkfs.storage.GkFSChunkStorage.LIZJ():X.1Bpw");
    }

    public static GkFSChunkStorageInfo LIZIZ(C2221271Bpy c2221271Bpy) {
        UtilsKt$traceTime$1$1 utilsKt$traceTime$1$1 = new UtilsKt$traceTime$1$1(System.currentTimeMillis());
        if (!LIZJ.get()) {
            ReentrantReadWriteLock.ReadLock lock = LIZLLL.readLock();
            lock.lock();
            try {
                long jLongValue = ((Number) utilsKt$traceTime$1$1.invoke()).longValue();
                GkFSCombinedChunkIndexing gkFSCombinedChunkIndexing = LIZIZ;
                if (gkFSCombinedChunkIndexing == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("indexing");
                }
                ChunkIndexingInfo chunkIndexingInfoLIZJ = gkFSCombinedChunkIndexing.LIZJ(c2221271Bpy);
                if (chunkIndexingInfoLIZJ != null) {
                    C2221211Bps c2221211Bps = chunkIndexingInfoLIZJ.LJ;
                    C2221151Bpm c2221151Bpm = AbstractC2221171Bpo.f4613m;
                    C2221131Bpk c2221131Bpk = chunkIndexingInfoLIZJ.LIZJ;
                    c2221151Bpm.getClass();
                    AbstractC2221171Bpo abstractC2221171BpoLIZIZ = C2221151Bpm.LIZIZ(c2221131Bpk);
                    if (abstractC2221171BpoLIZIZ != null) {
                        return new GkFSChunkStorageInfo(c2221271Bpy, abstractC2221171BpoLIZIZ.f, new ALambdaS572S0200000_47(c2221211Bps, abstractC2221171BpoLIZIZ, 19), chunkIndexingInfoLIZJ, jLongValue, 0L, ((Number) utilsKt$traceTime$1$1.invoke()).longValue(), chunkIndexingInfoLIZJ.LJ.LIZIZ);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Not exist block file for id ");
                    sb.append(chunkIndexingInfoLIZJ.LIZJ);
                    throw new IOException(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("can not find located block for chunk ");
                sb2.append(c2221271Bpy.LIZ);
                throw new IOException(StringBuilderCache.release(sb2));
            } finally {
                lock.unlock();
            }
        }
        throw new IOException("can not read GkFS file in tidyUp");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:213:0x059d A[LOOP:10: B:212:0x059b->B:213:0x059d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(final java.io.File r45, final java.util.List r46) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gkfs.storage.GkFSChunkStorage.LIZ(java.io.File, java.util.List):java.util.Map");
    }
}

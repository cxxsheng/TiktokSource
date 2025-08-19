package com.bytedance.gkfs.io;

import X.C1559850qaK;
import X.C1561060qcH;
import X.C2221391BqA;
import X.C2221461BqH;
import X.C2221491BqK;
import X.C2221501BqL;
import X.C2221511BqM;
import X.C2221521BqN;
import X.C637300OsP;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gkfs.GkFSExecutor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GkFSFileInputStream extends FileInputStream {
    public GkFSChunkReader chunkReader;
    public final AtomicBoolean isClosed;
    public final AtomicBoolean isFinished;
    public final String logTag;
    public final C1561060qcH logger;
    public final Lazy meta$delegate;
    public final File source;
    public C2221391BqA statistics;
    public volatile Long tailReadCost;
    public final Lazy totalDiskSize$delegate;
    public volatile Long totalReadCost;
    public long totalReadCount;

    private final int getTotalDiskSize() {
        return ((Number) this.totalDiskSize$delegate.getValue()).intValue();
    }

    public final C2221461BqH getMeta$geckox_noasanRelease() {
        return (C2221461BqH) this.meta$delegate.getValue();
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int available() {
        if (getMeta$geckox_noasanRelease() == null) {
            return super.available();
        }
        return (int) (getTotalDiskSize() - this.totalReadCount);
    }

    @Override // java.io.FileInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.isClosed.compareAndSet(false, true)) {
            super.close();
            GkFSExecutor.LIZ(new Runnable() { // from class: X.1BqU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.report();
                }
            });
        }
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read() {
        byte[] bArr = new byte[1];
        Integer numValueOf = Integer.valueOf(read(bArr, 0, 1));
        if (numValueOf.intValue() == -1) {
            return -1;
        }
        numValueOf.intValue();
        return bArr[0] & 255;
    }

    private final void checkFinishIllegal() throws IOException {
        int iAvailable = available();
        if (iAvailable == 0) {
            int iAvailable2 = super.available();
            if (iAvailable2 == 0) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Read finished but major file available is ");
            sb.append(iAvailable2);
            throw new IOException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Read finished but available is ");
        sb2.append(iAvailable);
        throw new IOException(StringBuilderCache.release(sb2));
    }

    public final void report() throws JSONException {
        C2221391BqA c2221391BqA;
        long j;
        long j2;
        long jLongValue;
        long length;
        long jLongValue2;
        C2221501BqL c2221501BqL;
        List<C2221511BqM> listEmptyList;
        Object obj;
        C2221501BqL c2221501BqL2;
        List<C2221511BqM> list;
        C2221491BqK c2221491BqK;
        String path = this.source.getPath();
        Intrinsics.checkExpressionValueIsNotNull(path, "file.path");
        if (!StringsKt__StringsJVMKt.endsWith$default(path, ".gkfsf", false, 2, null)) {
            return;
        }
        C2221391BqA c2221391BqA2 = this.statistics;
        if ((c2221391BqA2 == null || (c2221491BqK = c2221391BqA2.LIZJ) == null || !c2221491BqK.LIZ || this.isFinished.get()) && (c2221391BqA = this.statistics) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C2221461BqH meta$geckox_noasanRelease = getMeta$geckox_noasanRelease();
            if (meta$geckox_noasanRelease != null && (list = meta$geckox_noasanRelease.LIZJ) != null) {
                for (C2221511BqM c2221511BqM : list) {
                    linkedHashMap.put(c2221511BqM.LIZ, c2221511BqM.LIZJ);
                }
            }
            C2221491BqK c2221491BqK2 = c2221391BqA.LIZJ;
            long j3 = c2221391BqA.LIZLLL;
            C2221461BqH meta$geckox_noasanRelease2 = getMeta$geckox_noasanRelease();
            if (meta$geckox_noasanRelease2 != null && (c2221501BqL2 = meta$geckox_noasanRelease2.LIZIZ) != null) {
                j = c2221501BqL2.LIZJ;
            } else {
                j = 0;
            }
            C637300OsP c637300OsP = new C637300OsP(MapsKt__MapsKt.emptyMap(), linkedHashMap);
            GkFSChunkReader gkFSChunkReader = this.chunkReader;
            if (gkFSChunkReader != null) {
                j2 = gkFSChunkReader.LJ.LJ;
            } else {
                j2 = 0;
            }
            Long l = this.tailReadCost;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            C2221461BqH meta$geckox_noasanRelease3 = getMeta$geckox_noasanRelease();
            if (meta$geckox_noasanRelease3 != null) {
                length = meta$geckox_noasanRelease3.LIZ.length() - meta$geckox_noasanRelease3.LIZIZ.LIZJ;
            } else {
                length = 0;
            }
            Long l2 = this.totalReadCost;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = 0;
            }
            this.statistics = new C2221391BqA(c2221491BqK2, j3, j, c637300OsP, j2, jLongValue, length, jLongValue2);
            File file = this.source;
            File file2 = this.source;
            C2221461BqH meta$geckox_noasanRelease4 = getMeta$geckox_noasanRelease();
            if (meta$geckox_noasanRelease4 == null || (c2221501BqL = meta$geckox_noasanRelease4.LIZIZ) == null) {
                c2221501BqL = C2221501BqL.LIZLLL;
            }
            C2221461BqH meta$geckox_noasanRelease5 = getMeta$geckox_noasanRelease();
            if (meta$geckox_noasanRelease5 == null || (listEmptyList = meta$geckox_noasanRelease5.LIZJ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C2221461BqH c2221461BqH = new C2221461BqH(file2, c2221501BqL, listEmptyList);
            C2221391BqA c2221391BqA3 = this.statistics;
            if (c2221391BqA3 == null) {
                Intrinsics.throwNpe();
            }
            C2221521BqN c2221521BqN = new C2221521BqN(file, c2221461BqH, c2221391BqA3);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("source_file", file.getAbsolutePath());
                jSONObject.put("file_gkfs_version", c2221501BqL.LIZ);
                jSONObject.put("sdk_gkfs_version", 1);
                jSONObject.put("stats", c2221391BqA3.LIZJ.LIZJ.getCode());
                Throwable th = c2221391BqA3.LIZJ.LIZIZ;
                if (th != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(th.getMessage());
                    sb.append(", cause:");
                    sb.append(th.getCause());
                    jSONObject.put("error_msg", StringBuilderCache.release(sb));
                } else {
                    jSONObject.put("header_time_cost", c2221391BqA3.LIZLLL);
                    jSONObject.put("chunk_time_cost", c2221391BqA3.LJI);
                    jSONObject.put("tail_time_cost", c2221391BqA3.LJII);
                    jSONObject.put("total_time_cost", c2221391BqA3.LJIIIZ);
                    long j4 = c2221391BqA3.LJ;
                    jSONObject.put("header_size", j4);
                    Iterator<T> it = listEmptyList.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        i += ((C2221511BqM) it.next()).LIZJ.LJIIIIZZ;
                    }
                    jSONObject.put("chunk_size", i);
                    jSONObject.put("tail_size", c2221521BqN.LIZJ.LJIIIIZZ);
                    jSONObject.put("total_size", (c2221521BqN.LIZ.length() + i) - j4);
                }
                Result.m1866constructorimpl(jSONObject);
                obj = jSONObject;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.gkfs.GkFSReporter", "reportFileReadStats$geckox_noasanRelease", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            if (Result.m1873isSuccessimpl(obj)) {
                C1559850qaK.LIZJ("geckosdk_gkfs_read_stats", (JSONObject) obj);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
            if (thM1869exceptionOrNullimpl != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            }
            Result.m1872isFailureimpl(obj);
        }
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public long skip(long j) {
        throw new UnsupportedOperationException();
    }

    public GkFSFileInputStream(File file) {
        super(file);
        this.source = file;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GkFSFileInputStream@");
        sb.append(hashCode());
        this.logTag = StringBuilderCache.release(sb);
        this.logger = new C1561060qcH();
        this.meta$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 99));
        this.isClosed = new AtomicBoolean(false);
        this.isFinished = new AtomicBoolean(false);
        this.totalDiskSize$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 100));
    }

    @Override // java.io.FileInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        Object objCreateFailure;
        Object objCreateFailure2;
        Long lValueOf;
        if (getMeta$geckox_noasanRelease() == null) {
            return super.read(bArr, i, i2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.totalReadCost == null) {
            this.totalReadCost = 0L;
            C1561060qcH c1561060qcH = this.logger;
            String str = this.logTag;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start to read content from ");
            sb.append(this.source);
            C1561060qcH.LIZ(c1561060qcH, str, StringBuilderCache.release(sb), 0, true, 4);
        }
        if (!this.isClosed.get()) {
            if (this.isFinished.get()) {
                return -1;
            }
            if (bArr != null) {
                if (i >= 0 && i2 >= 0 && i2 <= bArr.length - i) {
                    if (i2 == 0) {
                        return 0;
                    }
                    int iMin = Math.min(bArr.length - i, i2);
                    if (iMin == 0) {
                        C1561060qcH c1561060qcH2 = this.logger;
                        String str2 = this.logTag;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("No need to read, arraySize:");
                        sb2.append(bArr.length);
                        sb2.append(", off:");
                        sb2.append(i);
                        sb2.append(", len:");
                        sb2.append(i2);
                        C1561060qcH.LIZ(c1561060qcH2, str2, StringBuilderCache.release(sb2), 0, false, 12);
                        return 0;
                    }
                    try {
                        GkFSChunkReader gkFSChunkReader = this.chunkReader;
                        if (gkFSChunkReader == null) {
                            Intrinsics.throwNpe();
                        }
                        objCreateFailure = Integer.valueOf(gkFSChunkReader.LIZIZ(bArr, i, i2));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.gkfs.io.GkFSFileInputStream", "rea", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("error occur when read chunk, cause:");
                        sb3.append(thM1869exceptionOrNullimpl.getMessage());
                        String strRelease = StringBuilderCache.release(sb3);
                        C1561060qcH.LIZIZ(this.logger, this.logTag, strRelease, thM1869exceptionOrNullimpl, true, 4);
                        this.statistics = new C2221391BqA(new C2221491BqK(false, new IOException(strRelease), GkFSError.CHUNK_CONTENT_READ_ERROR), 0L, 0L, (C637300OsP) null, 0L, 0L, 0L, 254);
                    }
                    ResultKt.throwOnFailure(objCreateFailure);
                    int iIntValue = ((Number) objCreateFailure).intValue();
                    if (iIntValue > 0) {
                        this.totalReadCount += iIntValue;
                        if (iIntValue == iMin) {
                            Long l = this.totalReadCost;
                            if (l == null) {
                                Intrinsics.throwNpe();
                            }
                            this.totalReadCost = Long.valueOf(l.longValue() + (System.currentTimeMillis() - jCurrentTimeMillis));
                            return iIntValue;
                        }
                    } else {
                        iIntValue = 0;
                    }
                    if (this.tailReadCost == null) {
                        C1561060qcH.LIZ(this.logger, this.logTag, "chunk read finished, totalReadCount=" + this.totalReadCount + ", start to read tail", 0, false, 12);
                        this.tailReadCost = 0L;
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    try {
                        objCreateFailure2 = Integer.valueOf(super.read(bArr, i + iIntValue, i2 - iIntValue));
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.gkfs.io.GkFSFileInputStream", "rea", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                    if (thM1869exceptionOrNullimpl2 != null) {
                        String str3 = "error occur when read tail from " + this.source + ", cause:" + thM1869exceptionOrNullimpl2.getMessage();
                        C1561060qcH.LIZIZ(this.logger, this.logTag, str3, thM1869exceptionOrNullimpl2, true, 4);
                        this.statistics = new C2221391BqA(new C2221491BqK(false, new IOException(str3), GkFSError.TAIL_READ_ERROR), 0L, 0L, (C637300OsP) null, 0L, 0L, 0L, 254);
                    }
                    ResultKt.throwOnFailure(objCreateFailure2);
                    int iIntValue2 = ((Number) objCreateFailure2).intValue();
                    Long l2 = this.tailReadCost;
                    if (l2 == null) {
                        Intrinsics.throwNpe();
                    }
                    this.tailReadCost = Long.valueOf(l2.longValue() + (System.currentTimeMillis() - jCurrentTimeMillis2));
                    if (iIntValue2 > 0) {
                        int i3 = iIntValue + iIntValue2;
                        this.totalReadCount += iIntValue2;
                        return i3;
                    }
                    if (iIntValue2 == -1) {
                        this.isFinished.set(true);
                        Long l3 = this.totalReadCost;
                        if (l3 == null) {
                            Intrinsics.throwNpe();
                        }
                        this.totalReadCost = Long.valueOf(l3.longValue() + (System.currentTimeMillis() - jCurrentTimeMillis));
                        C1561060qcH c1561060qcH3 = this.logger;
                        String str4 = this.logTag;
                        StringBuilder sb4 = new StringBuilder("All finish, time cost:{total:");
                        sb4.append(this.totalReadCost);
                        sb4.append(", header:");
                        C2221391BqA c2221391BqA = this.statistics;
                        if (c2221391BqA != null) {
                            lValueOf = Long.valueOf(c2221391BqA.LIZLLL);
                        } else {
                            lValueOf = null;
                        }
                        sb4.append(lValueOf);
                        sb4.append(", tail:");
                        sb4.append(this.tailReadCost);
                        sb4.append("}, totalReadCount=");
                        sb4.append(this.totalReadCount);
                        C1561060qcH.LIZ(c1561060qcH3, str4, sb4.toString(), 0, true, 4);
                        checkFinishIllegal();
                        return -1;
                    }
                    throw new IOException("Underlying input stream returned zero bytes when read tail");
                }
                throw new IndexOutOfBoundsException();
            }
            throw new NullPointerException("ByteArray is NULL!");
        }
        throw new IOException("Stream closed!");
    }
}

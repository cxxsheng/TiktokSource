package com.bytedance.gkfs.io;

import X.C1561060qcH;
import X.C2221271Bpy;
import X.C2221321Bq3;
import X.C2221341Bq5;
import X.C2221371Bq8;
import X.C2221441BqF;
import X.C2221491BqK;
import X.C2221531BqO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.gkfs.GkFSExecutor;
import com.bytedance.gkfs.UtilsKt;
import com.bytedance.gkfs.io.ChunkFrom;
import com.bytedance.gkfs.io.GkFSChunkReader;
import com.bytedance.gkfs.storage.ChunkIndexingInfo;
import com.bytedance.gkfs.storage.GkFSChunkStorage;
import com.bytedance.gkfs.storage.GkFSChunkStorageInfo;
import com.bytedance.gkfs.storage.GkFSChunkStorageKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class GkFSChunkReader {
    public final String LIZ;
    public C2221441BqF LIZIZ;
    public ChunkFrom LIZJ;
    public final ConcurrentHashMap<C2221271Bpy, Pair<GkFSChunkStorageInfo, C2221321Bq3>> LIZLLL;
    public final C2221341Bq5 LJ;
    public final AtomicBoolean LJFF;
    public volatile int LJI;
    public final File LJII;
    public final C2221371Bq8 LJIIIIZZ;
    public final C1561060qcH LJIIIZ;

    /* renamed from: com.bytedance.gkfs.io.GkFSChunkReader$1, reason: invalid class name */
    /* loaded from: classes37.dex */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReference implements Function1<Runnable, Unit> {
        public AnonymousClass1(GkFSExecutor gkFSExecutor) {
            super(1, gkFSExecutor);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "parallel";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(GkFSExecutor.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "parallel(Ljava/lang/Runnable;)V";
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Runnable runnable) {
            invoke2(runnable);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Runnable runnable) {
            this.receiver.getClass();
            GkFSExecutor.LIZ.execute(runnable);
        }
    }

    public final C2221441BqF LIZ(C2221531BqO c2221531BqO) {
        GkFSChunkStorageInfo gkFSChunkStorageInfoLIZIZ;
        this.LIZJ = ChunkFrom.Disk;
        Pair<GkFSChunkStorageInfo, C2221321Bq3> pair = this.LIZLLL.get(c2221531BqO.LIZ);
        if (pair != null) {
            this.LJ.LIZ++;
            this.LIZJ = ChunkFrom.Parallel;
            gkFSChunkStorageInfoLIZIZ = GkFSChunkStorageInfo.LIZ(pair.getFirst(), new ALambdaS878S0100000_47((Pair) pair, 98), 0L, 0L, 251);
        } else {
            gkFSChunkStorageInfoLIZIZ = GkFSChunkStorage.LIZIZ(c2221531BqO.LIZ);
        }
        return new C2221441BqF(c2221531BqO, gkFSChunkStorageInfoLIZIZ);
    }

    public GkFSChunkReader(File file, final C2221371Bq8 c2221371Bq8, C1561060qcH c1561060qcH) {
        this.LJII = file;
        this.LJIIIIZZ = c2221371Bq8;
        this.LJIIIZ = c1561060qcH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GkFSChunkReader@");
        sb.append(hashCode());
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZJ = ChunkFrom.Disk;
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new C2221341Bq5();
        this.LJFF = new AtomicBoolean(false);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(GkFSExecutor.LIZJ);
        final ALambdaS983S0100000_47 aLambdaS983S0100000_47 = new ALambdaS983S0100000_47(this, 4);
        if (!c2221371Bq8.b.get()) {
            anonymousClass1.invoke(new Runnable() { // from class: X.1Bq9
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    Object objCreateFailure;
                    C1561060qcH c1561060qcH2 = c2221371Bq8.h;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("start parallel decode, chunk count:");
                    sb2.append(c2221371Bq8.g);
                    sb2.append(", fetchIndex=");
                    sb2.append(c2221371Bq8.d);
                    C1561060qcH.LIZ(c1561060qcH2, "ChunkMetaDecoder", StringBuilderCache.release(sb2), 0, false, 12);
                    C2221371Bq8 c2221371Bq82 = c2221371Bq8;
                    int length = c2221371Bq82.f.length - 44;
                    int i = c2221371Bq82.g;
                    while (true) {
                        i--;
                        if (i < 0) {
                            break;
                        }
                        if (c2221371Bq8.b.get()) {
                            C1561060qcH c1561060qcH3 = c2221371Bq8.h;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("stop parallel decode cause closed, ");
                            sb3.append(c2221371Bq8.c.size());
                            sb3.append(" has been decoded.");
                            C1561060qcH.LIZLLL(c1561060qcH3, "ChunkMetaDecoder", StringBuilderCache.release(sb3), 0, false, 28);
                            break;
                        }
                        if (i <= c2221371Bq8.d) {
                            C1561060qcH c1561060qcH4 = c2221371Bq8.h;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("quit parallel decoding, paraIndex:");
                            sb4.append(i);
                            sb4.append(", fetchIndex=");
                            sb4.append(c2221371Bq8.d);
                            C1561060qcH.LIZ(c1561060qcH4, "ChunkMetaDecoder", StringBuilderCache.release(sb4), 0, false, 12);
                            break;
                        }
                        try {
                            byte[] bArr = c2221371Bq8.f;
                            StringBuilder sb5 = new StringBuilder(40);
                            int i2 = 0;
                            do {
                                sb5.append((char) (bArr[length + i2] & 255));
                                i2++;
                            } while (i2 < 40);
                            String string = sb5.toString();
                            Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
                            C2221271Bpy c2221271Bpy = new C2221271Bpy(string);
                            int iLIZ = C2221561BqR.LIZ(length + 40, c2221371Bq8.f);
                            length -= 44;
                            objCreateFailure = new C2221531BqO(c2221271Bpy, iLIZ & 4294967295L);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.gkfs.io.GkFSChunkMetaDecoder$startParallelDecode$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1873isSuccessimpl(objCreateFailure)) {
                            c2221371Bq8.c.put(Integer.valueOf(i), objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            C1561060qcH c1561060qcH5 = c2221371Bq8.h;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("parallel decode error, cause:");
                            sb6.append(thM1869exceptionOrNullimpl.getMessage());
                            C1561060qcH.LIZIZ(c1561060qcH5, "ChunkMetaDecoder", StringBuilderCache.release(sb6), thM1869exceptionOrNullimpl, false, 20);
                            c2221371Bq8.close();
                        }
                        ResultKt.throwOnFailure(objCreateFailure);
                        aLambdaS983S0100000_47.invoke(Integer.valueOf(i), objCreateFailure);
                    }
                    C1561060qcH.LIZ(c2221371Bq8.h, "ChunkMetaDecoder", "parallel decode&IO finished", 0, false, 12);
                }
            });
        }
    }

    public final void LIZJ(int i, String str, Throwable th) {
        final C2221531BqO c2221531BqO;
        final File file;
        C1561060qcH c1561060qcH = this.LJIIIZ;
        String str2 = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", cause by ");
        sb.append(th);
        GeckoLogger.LIZLLL("gkfs-debug-tag", c1561060qcH.LIZJ(i, str2, StringBuilderCache.release(sb)), th);
        UtilsKt.LIZ();
        boolean z = false;
        final C2221491BqK c2221491BqK = new C2221491BqK(false, th, GkFSError.CHUNK_CONTENT_READ_ERROR);
        C2221441BqF c2221441BqF = this.LIZIZ;
        if (c2221441BqF != null) {
            z = true;
        }
        if (z) {
            if (c2221441BqF == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentBuffer");
            }
            c2221531BqO = c2221441BqF.LIZJ;
            C2221441BqF c2221441BqF2 = this.LIZIZ;
            if (c2221441BqF2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("currentBuffer");
            }
            file = c2221441BqF2.LIZLLL.LIZJ;
        } else {
            c2221531BqO = new C2221531BqO(C2221271Bpy.LIZIZ, 0L);
            file = new File("");
        }
        GkFSExecutor.LIZ(new Runnable() { // from class: X.1BqE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C2221491BqK c2221491BqK2 = c2221491BqK;
                File file2 = this.a.LJII;
                ChunkFrom chunkFrom = ChunkFrom.Disk;
                C2221531BqO c2221531BqO2 = c2221531BqO;
                C2221271Bpy c2221271Bpy = c2221531BqO2.LIZ;
                C2221351Bq6.LIZ(c2221491BqK2, file2, chunkFrom, new C2221511BqM(c2221531BqO2, new GkFSChunkStorageInfo(c2221271Bpy, file, GkFSChunkStorageKt.LIZ, new ChunkIndexingInfo(c2221271Bpy, C2221131Bpk.LIZIZ, new String[0], 0L), 0L, 0L, 0L, (int) file.length())));
            }
        });
    }

    public final int LIZIZ(byte[] bArr, int i, int i2) {
        if (this.LJFF.get()) {
            return -1;
        }
        int iIncrementAndGet = this.LJIIIZ.LIZ.incrementAndGet();
        int iMin = Math.min(bArr.length - i, i2);
        if (iMin == 0) {
            C1561060qcH c1561060qcH = this.LJIIIZ;
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No need to read, arraySize:");
            sb.append(bArr.length);
            sb.append(", off:");
            sb.append(i);
            sb.append(", len:");
            sb.append(i2);
            C1561060qcH.LIZ(c1561060qcH, str, StringBuilderCache.release(sb), iIncrementAndGet, false, 8);
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i3 = 0;
        do {
            try {
                if (this.LIZIZ == null) {
                    C1561060qcH.LIZ(this.LJIIIZ, this.LIZ, "read chunk start", 0, false, 12);
                    this.LIZIZ = LIZ(this.LJIIIIZZ.LIZ());
                }
                C2221441BqF c2221441BqF = this.LIZIZ;
                if (c2221441BqF == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentBuffer");
                }
                final C2221271Bpy c2221271Bpy = c2221441BqF.LIZJ.LIZ;
                if (((LinkedHashMap) this.LJ.LIZLLL).get(c2221271Bpy) == null) {
                    this.LJ.LIZLLL.put(c2221271Bpy, TuplesKt.to(Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis)));
                }
                C2221441BqF c2221441BqF2 = this.LIZIZ;
                if (c2221441BqF2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("currentBuffer");
                }
                int i4 = ((InputStream) c2221441BqF2.LIZ.getValue()).read(bArr, i + i3, iMin - i3);
                if (i4 > 0) {
                    c2221441BqF2.LIZIZ += i4;
                    i3 += i4;
                } else {
                    final C2221441BqF c2221441BqF3 = this.LIZIZ;
                    if (c2221441BqF3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("currentBuffer");
                    }
                    GkFSExecutor.LIZ(new Runnable() { // from class: X.0H5y
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2221441BqF c2221441BqF4 = c2221441BqF3;
                            c2221441BqF4.getClass();
                            try {
                                ((InputStream) c2221441BqF4.LIZ.getValue()).close();
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.gkfs.io.ChunkBuffer", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    });
                    Map<C2221271Bpy, Pair<Long, Long>> map = this.LJ.LIZLLL;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Object obj = ((LinkedHashMap) this.LJ.LIZLLL).get(c2221271Bpy);
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    map.put(c2221271Bpy, TuplesKt.to(((Pair) obj).getFirst(), Long.valueOf(jCurrentTimeMillis2)));
                    GkFSExecutor.LIZ(new Runnable() { // from class: X.1BqC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            long jLongValue;
                            GkFSChunkReader gkFSChunkReader = this.a;
                            Pair pair = (Pair) ((LinkedHashMap) gkFSChunkReader.LJ.LIZLLL).get(c2221271Bpy);
                            if (pair != null) {
                                jLongValue = ((Number) pair.getSecond()).longValue() - ((Number) pair.getFirst()).longValue();
                            } else {
                                jLongValue = 0;
                            }
                            C2221491BqK c2221491BqK = C2221491BqK.LIZLLL;
                            GkFSChunkReader gkFSChunkReader2 = this.a;
                            File file = gkFSChunkReader2.LJII;
                            ChunkFrom chunkFrom = gkFSChunkReader2.LIZJ;
                            C2221441BqF c2221441BqF4 = c2221441BqF3;
                            C2221351Bq6.LIZ(c2221491BqK, file, chunkFrom, new C2221511BqM(c2221441BqF4.LIZJ, GkFSChunkStorageInfo.LIZ(c2221441BqF4.LIZLLL, null, jLongValue, jLongValue, 159)));
                        }
                    });
                    C2221371Bq8 c2221371Bq8 = this.LJIIIIZZ;
                    if (!c2221371Bq8.b.get() && c2221371Bq8.d < c2221371Bq8.g - 1) {
                        this.LIZIZ = LIZ(this.LJIIIIZZ.LIZ());
                    } else {
                        C1561060qcH c1561060qcH2 = c2221371Bq8.h;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fetch chunk info finished, seq decode cost:");
                        sb2.append(c2221371Bq8.e);
                        C1561060qcH.LIZ(c1561060qcH2, "ChunkMetaDecoder", StringBuilderCache.release(sb2), 0, false, 12);
                        C1561060qcH c1561060qcH3 = this.LJIIIZ;
                        String str2 = this.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("read chunks finished, totalReadCount:");
                        sb3.append(this.LJI);
                        sb3.append(", parallelIOCost=");
                        sb3.append(this.LJ.LIZIZ);
                        sb3.append(", parallelContentCost=");
                        sb3.append(this.LJ.LIZJ);
                        sb3.append(", ");
                        sb3.append("parallelCacheHitCount:");
                        sb3.append(this.LJ.LIZ);
                        C1561060qcH.LIZ(c1561060qcH3, str2, StringBuilderCache.release(sb3), iIncrementAndGet, false, 8);
                        this.LJFF.set(true);
                        break;
                    }
                }
            } finally {
            }
        } while (i3 < iMin);
        return i3;
    }
}

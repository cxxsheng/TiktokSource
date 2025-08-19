package com.bytedance.bdp.app.miniapp.pkg.base;

import X.C0IWZ;
import X.C472000IWd;
import X.C472010IWe;
import X.C472030IWg;
import X.C472050IWi;
import X.C472070IWk;
import X.InterfaceC471990IWc;
import X.InterfaceC472080IWl;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgSourceType;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgStreamFactory;
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgFile;
import com.bytedance.bdp.app.miniapp.pkg.base.TTAPkgInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.meta.impl.pkgloader.ttapkgdecoder.utils.DecryptUtil;
import com.bytedance.bdp.appbase.meta.impl.pkgloader.ttapkgdecoder.utils.PathUtils;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkMetric;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.ttpkg.Format;
import com.bytedance.unisus.ttpkg.Transformer;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS73S0100100_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes4.dex */
public abstract class PkgReader {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final C472050IWi LIZJ;
    public final C472050IWi LIZLLL;
    public boolean LJ;
    public Event LJFF;
    public Integer LJI;
    public TTAPkgInfo LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public BdpNetworkMetric LJIILJJIL;
    public long LJIILL;
    public final Lazy LJIILLIIL;
    public final HashMap<String, C472050IWi> LJIIZILJ;
    public C472070IWk LJIJ;
    public final AtomicInteger LJIJI;
    public final ConcurrentHashMap<String, byte[]> LJIJJ;
    public final ArrayList<PkgLoadProcessCallback> LJIJJLI;
    public final GroupConfig LJIL;
    public long LJJ;
    public boolean LJJI;
    public long LJJIFFI;
    public final Lazy LJJII;
    public final Lazy LJJIII;
    public final Lazy LJJIIJ;
    public final C0IWZ LJJIIJZLJL;

    public enum PkgReuseResult {
        REUSE_SUCCESS,
        REUSE_NOT_FOUND,
        REUSE_COPY_FAIL,
        NO_NEED
    }

    public abstract File LIZLLL();

    public abstract List<String> LJIIIIZZ();

    public abstract void LJIIIZ(Runnable runnable);

    public void LJIIJ(Exception exc) {
    }

    public void LJIIJJI() {
    }

    public void LJIIL(long j, boolean z) {
    }

    public String LJIILL(String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return fileName;
    }

    public abstract File getPkgFile();

    public abstract String pkgMd5();

    public abstract String pkgRoot();

    public RequestType LJII() {
        return RequestType.normal;
    }

    public PkgReuseResult LJIIZILJ() {
        return PkgReuseResult.NO_NEED;
    }

    public final long getEndCpuTime() {
        return this.LJIILIIL;
    }

    public final long getEndTimeStamp() {
        return this.LJIIL;
    }

    public final long getHeaderCpuTime() {
        return this.LJIIJJI;
    }

    public final long getHeaderTimeStamp() {
        return this.LJIIJ;
    }

    public final long getStartCpuTime() {
        return this.LJIIIZ;
    }

    public final long getStartTimeStamp() {
        return this.LJIIIIZZ;
    }

    public final void LIZ() throws Event {
        Event event = this.LJFF;
        if (event == null) {
        } else {
            throw event;
        }
    }

    public final Chain<Exception> waitDecoderFinish() {
        return LJ();
    }

    public final PkgSourceType getSourceType() {
        C472010IWe c472010IWe;
        PkgSourceType pkgSourceType;
        C472070IWk c472070IWk = this.LJIJ;
        if (c472070IWk == null || (c472010IWe = c472070IWk.LIZ) == null || (pkgSourceType = c472010IWe.LIZIZ) == null) {
            if (getPkgFile().exists()) {
                return PkgSourceType.Local.INSTANCE;
            }
            return PkgSourceType.Net.INSTANCE;
        }
        return pkgSourceType;
    }

    public final String getUrlIfNetSource() {
        C472010IWe c472010IWe;
        InterfaceC471990IWc interfaceC471990IWc;
        C472070IWk c472070IWk = this.LJIJ;
        if (c472070IWk != null) {
            c472010IWe = c472070IWk.LIZ;
        } else {
            c472010IWe = null;
        }
        if (!(c472010IWe instanceof C472000IWd) || c472010IWe == null || (interfaceC471990IWc = c472010IWe.LIZ) == null) {
            return null;
        }
        return interfaceC471990IWc.LIZJ();
    }

    public final void LJIILIIL() {
        Chain<N> map = LJ().map(new ALambdaS948S0100000_11(this, 117));
        final PkgReader$preloadDecoder$2 pkgReader$preloadDecoder$2 = (PkgReader$preloadDecoder$2) new Function2<Flow, Throwable, Unit>() { // from class: com.bytedance.bdp.app.miniapp.pkg.base.PkgReader$preloadDecoder$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Throwable th) {
                Throwable it = th;
                Intrinsics.checkNotNullParameter(flow, "$this$catch");
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadDecoder error:");
                sb.append(Log.getStackTraceString(it));
                BdpLogger.i("PkgReader", StringBuilderCache.release(sb));
                return Unit.INSTANCE;
            }
        };
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HoG
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = pkgReader$preloadDecoder$2;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    public final TTAPkgInfo getPkgInfo() {
        LIZ();
        TTAPkgInfo tTAPkgInfo = this.LJII;
        if (tTAPkgInfo != null) {
            return tTAPkgInfo;
        }
        synchronized (this.LIZLLL) {
            TTAPkgInfo tTAPkgInfo2 = this.LJII;
            if (tTAPkgInfo2 != null) {
                return tTAPkgInfo2;
            }
            LIZ();
            LJ().start();
            this.LIZLLL.wait();
            TTAPkgInfo tTAPkgInfo3 = this.LJII;
            if (tTAPkgInfo3 != null) {
                return tTAPkgInfo3;
            }
            LIZ();
            TTAPkgInfo tTAPkgInfo4 = this.LJII;
            Intrinsics.checkNotNull(tTAPkgInfo4);
            return tTAPkgInfo4;
        }
    }

    public final Chain<Exception> LJ() {
        Event event = this.LJFF;
        if (event != null) {
            return Chain.Companion.simple(event);
        }
        C472070IWk c472070IWk = this.LJIJ;
        if (c472070IWk != null && Intrinsics.areEqual(c472070IWk.LIZJ, Boolean.FALSE)) {
            return Chain.Companion.simple(null);
        }
        String lock = getPkgFile().getAbsolutePath();
        Chain<N> map = Chain.Companion.create().map(new ALambdaS948S0100000_11(this, 115));
        Intrinsics.checkNotNullExpressionValue(lock, "lock");
        map.lock(lock);
        if (Intrinsics.areEqual(getSourceType(), PkgSourceType.Local.INSTANCE)) {
            map.postOnCPU();
        } else {
            map.postOnIO();
        }
        Chain<Exception> map2 = map.map(new ALambdaS948S0100000_11(this, 116));
        map2.unlock(lock);
        return map2;
    }

    public final Chain<Unit> LJIJ() {
        if (!this.LIZIZ) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        File pkgFile = getPkgFile();
        if (pkgFile.exists()) {
            return Chain.Companion.simple(Unit.INSTANCE);
        }
        Object lock = getPkgFile().getAbsolutePath();
        Chain<Object> chainCreate = Chain.Companion.create();
        Intrinsics.checkNotNullExpressionValue(lock, "lock");
        chainCreate.lock(lock);
        Chain map = chainCreate.map(new ALambdaS587S0200000_11(pkgFile, this, 50));
        map.unlock(lock);
        return map;
    }

    public final int getVersion() throws Event {
        LIZ();
        Integer num = this.LJI;
        if (num != null) {
            return num.intValue();
        }
        synchronized (this.LIZJ) {
            Integer num2 = this.LJI;
            if (num2 != null) {
                return num2.intValue();
            }
            LIZ();
            LJ().start();
            this.LIZJ.wait();
            Integer num3 = this.LJI;
            if (num3 != null) {
                return num3.intValue();
            }
            LIZ();
            Integer num4 = this.LJI;
            Intrinsics.checkNotNull(num4);
            return num4.intValue();
        }
    }

    public final void LIZIZ() {
        boolean zAreEqual;
        Object[] objArr = new Object[6];
        objArr[0] = "clearUnimportantCache:";
        objArr[1] = getPkgFile().getAbsoluteFile();
        objArr[2] = " isDecoderFinish:";
        C472070IWk c472070IWk = this.LJIJ;
        if (c472070IWk != null) {
            zAreEqual = Intrinsics.areEqual(c472070IWk.LIZJ, Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        objArr[3] = Boolean.valueOf(zAreEqual);
        objArr[4] = " mFileAccessCounter:";
        objArr[5] = Integer.valueOf(this.LJIJI.get());
        BdpLogger.i("PkgReader", objArr);
        C472070IWk c472070IWk2 = this.LJIJ;
        if (c472070IWk2 != null && Intrinsics.areEqual(c472070IWk2.LIZJ, Boolean.FALSE) && this.LJIJI.get() == 0) {
            ArrayList arrayList = new ArrayList();
            this.LJJII.getValue();
            this.LJJIII.getValue();
            this.LJJIIJ.getValue();
            HashSet hashSet = new HashSet(arrayList);
            Iterator<Map.Entry<String, byte[]>> it = this.LJIJJ.entrySet().iterator();
            while (it.hasNext()) {
                if (!hashSet.contains(it.next().getKey())) {
                    it.remove();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0IWn] */
    public final C472010IWe LIZJ() {
        File parentFile;
        if (getPkgFile().exists()) {
            final File pkgFile = getPkgFile();
            InterfaceC471990IWc interfaceC471990IWc = new InterfaceC471990IWc() { // from class: X.0IWq
                @Override // X.InterfaceC471990IWc
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.InterfaceC471990IWc
                public final Format LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC471990IWc
                public final String LIZJ() {
                    return null;
                }

                @Override // X.InterfaceC471990IWc
                public final long getLength() {
                    return pkgFile.length();
                }

                @Override // X.InterfaceC471990IWc
                public final InputStream LIZLLL() {
                    return new BufferedInputStream(new FileInputStream(pkgFile));
                }
            };
            StringBuilder sb = StringBuilderCache.get();
            sb.append(pkgRoot());
            sb.append("-file");
            return new C472010IWe(interfaceC471990IWc, StringBuilderCache.release(sb)) { // from class: X.0IWg
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(interfaceC471990IWc, PkgSourceType.Local.INSTANCE, sourceName);
                    Intrinsics.checkNotNullParameter(interfaceC471990IWc, "pkgSource");
                    Intrinsics.checkNotNullParameter(sourceName, "sourceName");
                }
            };
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        PkgReuseResult pkgReuseResultLJIIZILJ = LJIIZILJ();
        this.LJIILL = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reuse pkg:");
        sb2.append(pkgMd5());
        sb2.append(" result=");
        sb2.append(pkgReuseResultLJIIZILJ);
        BdpLogger.i("PkgReader", StringBuilderCache.release(sb2));
        if (pkgReuseResultLJIIZILJ == PkgReuseResult.REUSE_SUCCESS) {
            final File pkgFile2 = getPkgFile();
            InterfaceC471990IWc interfaceC471990IWc2 = new InterfaceC471990IWc() { // from class: X.0IWr
                @Override // X.InterfaceC471990IWc
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC471990IWc
                public final Format LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC471990IWc
                public final String LIZJ() {
                    return null;
                }

                @Override // X.InterfaceC471990IWc
                public final long getLength() {
                    return pkgFile2.length();
                }

                @Override // X.InterfaceC471990IWc
                public final InputStream LIZLLL() {
                    return new BufferedInputStream(new FileInputStream(pkgFile2));
                }
            };
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(pkgRoot());
            sb3.append("-reuse");
            return new C472010IWe(interfaceC471990IWc2, StringBuilderCache.release(sb3)) { // from class: X.0IWg
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(interfaceC471990IWc2, PkgSourceType.Local.INSTANCE, sourceName);
                    Intrinsics.checkNotNullParameter(interfaceC471990IWc2, "pkgSource");
                    Intrinsics.checkNotNullParameter(sourceName, "sourceName");
                }
            };
        }
        final File fileLIZLLL = LIZLLL();
        File parentFile2 = fileLIZLLL.getParentFile();
        if ((parentFile2 == null || !parentFile2.mkdirs()) && ((parentFile = fileLIZLLL.getParentFile()) == null || !parentFile.exists())) {
            BdpLogger.i("PkgReader", "tmpFile dir not exist:", fileLIZLLL.getAbsoluteFile());
        }
        ?? r3 = new InterfaceC471990IWc() { // from class: X.0IWn
            public String LIZ;
            public long LIZIZ;
            public boolean LIZJ;
            public Format LIZLLL;

            @Override // X.InterfaceC471990IWc
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC471990IWc
            public final Format LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC471990IWc
            public final String LIZJ() {
                return this.LIZ;
            }

            @Override // X.InterfaceC471990IWc
            public final long getLength() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC471990IWc
            public final InputStream LIZLLL() throws Exception {
                if (!((List) this.LJIILLIIL.getValue()).isEmpty()) {
                    C472110IWo c472110IWoLIZ = null;
                    Throwable th = null;
                    for (String str : (List) this.LJIILLIIL.getValue()) {
                        try {
                            PkgReader pkgReader = this;
                            c472110IWoLIZ = PkgStreamFactory.LIZ(pkgReader.LIZ, str, pkgReader.LJII());
                            this.LIZ = str;
                            break;
                        } catch (Throwable th2) {
                            th = th2;
                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ba.PkgReader$createSourceInfo$source$3", "createInputStream", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                    if (c472110IWoLIZ == null) {
                        if (th == null) {
                            throw new Exception("can not create pkg net stream!");
                        }
                        throw th;
                    }
                    this.LIZIZ = c472110IWoLIZ.LIZIZ;
                    this.LJIILJJIL = c472110IWoLIZ.LIZJ;
                    this.LIZJ = c472110IWoLIZ.LIZLLL;
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileLIZLLL));
                    Runnable runnable = c472110IWoLIZ.LJ;
                    if (this.LIZJ) {
                        PkgReader pkgReader2 = this;
                        String str2 = this.LIZ;
                        Intrinsics.checkNotNull(str2);
                        Transformer transformer = new Transformer(pkgReader2.LJFF(str2), c472110IWoLIZ.LIZ);
                        this.LIZLLL = transformer.getFormat();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("sttpkg url, wrap to unisus stream, url=");
                        sb4.append(this.LIZ);
                        sb4.append(", format=");
                        sb4.append(this.LIZLLL);
                        BdpLogger.i("PkgReader", StringBuilderCache.release(sb4));
                        return new InputStream(transformer, bufferedOutputStream, runnable) { // from class: X.0HlU
                            public final InputStream a;
                            public final OutputStream b;
                            public final Runnable c;

                            @Override // java.io.InputStream
                            public final int available() {
                                return this.a.available();
                            }

                            @Override // java.io.InputStream
                            public final boolean markSupported() {
                                return this.a.markSupported();
                            }

                            @Override // java.io.InputStream
                            public final int read() {
                                return this.a.read();
                            }

                            @Override // java.io.InputStream
                            public final void reset() throws IOException {
                                this.a.reset();
                            }

                            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                            public final void close() throws IOException {
                                Runnable runnable2 = this.c;
                                if (runnable2 != null) {
                                    runnable2.run();
                                }
                                IOUtils.close(this.a);
                                this.b.flush();
                                IOUtils.close(this.b);
                            }

                            @Override // java.io.InputStream
                            public final void mark(int i) {
                                this.a.mark(i);
                            }

                            @Override // java.io.InputStream
                            public final long skip(long j) {
                                return this.a.skip(j);
                            }

                            @Override // java.io.InputStream
                            public final int read(byte[] bArr, int i, int i2) throws IOException {
                                int i3 = this.a.read(bArr, i, i2);
                                if (i3 > 0) {
                                    this.b.write(bArr, i, i3);
                                }
                                return i3;
                            }

                            {
                                Intrinsics.checkNotNullParameter(transformer, "originIS");
                                Intrinsics.checkNotNullParameter(bufferedOutputStream, "saveFile");
                                this.a = transformer;
                                this.b = bufferedOutputStream;
                                this.c = runnable;
                            }
                        };
                    }
                    return new InputStream(c472110IWoLIZ.LIZ, bufferedOutputStream, runnable) { // from class: X.0HlU
                        public final InputStream a;
                        public final OutputStream b;
                        public final Runnable c;

                        @Override // java.io.InputStream
                        public final int available() {
                            return this.a.available();
                        }

                        @Override // java.io.InputStream
                        public final boolean markSupported() {
                            return this.a.markSupported();
                        }

                        @Override // java.io.InputStream
                        public final int read() {
                            return this.a.read();
                        }

                        @Override // java.io.InputStream
                        public final void reset() throws IOException {
                            this.a.reset();
                        }

                        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                        public final void close() throws IOException {
                            Runnable runnable2 = this.c;
                            if (runnable2 != null) {
                                runnable2.run();
                            }
                            IOUtils.close(this.a);
                            this.b.flush();
                            IOUtils.close(this.b);
                        }

                        @Override // java.io.InputStream
                        public final void mark(int i) {
                            this.a.mark(i);
                        }

                        @Override // java.io.InputStream
                        public final long skip(long j) {
                            return this.a.skip(j);
                        }

                        @Override // java.io.InputStream
                        public final int read(byte[] bArr, int i, int i2) throws IOException {
                            int i3 = this.a.read(bArr, i, i2);
                            if (i3 > 0) {
                                this.b.write(bArr, i, i3);
                            }
                            return i3;
                        }

                        {
                            Intrinsics.checkNotNullParameter(transformer, "originIS");
                            Intrinsics.checkNotNullParameter(bufferedOutputStream, "saveFile");
                            this.a = transformer;
                            this.b = bufferedOutputStream;
                            this.c = runnable;
                        }
                    };
                }
                throw new IllegalStateException("pkg url list is empty!");
            }
        };
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(pkgRoot());
        sb4.append("-net");
        return new C472000IWd(r3, StringBuilderCache.release(sb4), pkgMd5(), fileLIZLLL, getPkgFile());
    }

    public final TTAPkgFile findFileSync(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            return getPkgInfo().LIZ(path);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ba.pkg2", "finfisy", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public byte[] getFileData(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJIJI.incrementAndGet();
        try {
            return LJI(name);
        } finally {
            this.LJIJI.decrementAndGet();
        }
    }

    public String LJFF(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strSubstringBefore$default = StringsKt__StringsKt.substringBefore$default(StringsKt__StringsKt.substringAfter$default(url, "/app/", (String) null, 2, (Object) null), '/', (String) null, 2, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAppIdFromUrl, url=");
        sb.append(url);
        sb.append(", appId=");
        sb.append(strSubstringBefore$default);
        BdpLogger.i("PkgReader", StringBuilderCache.release(sb));
        return strSubstringBefore$default;
    }

    public Chain<byte[]> loadFileData(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        byte[] bArr = this.LJIJJ.get(LJIILL(name));
        if (bArr != null) {
            return Chain.Companion.simple(bArr);
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        if (Intrinsics.areEqual(getSourceType(), PkgSourceType.Local.INSTANCE)) {
            chainCreate.postOnCPU();
        } else {
            chainCreate.postOnIO();
        }
        return chainCreate.map(new ALambdaS230S1100000_11(this, name, 36));
    }

    public final byte[] LJIILLIIL(String str) {
        synchronized (this) {
            BdpLogger.i("PkgReader", "tryGetFromNet");
            byte[] bArr = this.LJIJJ.get(str);
            if (bArr != null) {
                return bArr;
            }
            C472010IWe c472010IWeLIZJ = LIZJ();
            if ((c472010IWeLIZJ instanceof C472000IWd) || ((c472010IWeLIZJ instanceof C472030IWg) && c472010IWeLIZJ.LIZ.LIZ())) {
                new C472070IWk(c472010IWeLIZJ, new InterfaceC472080IWl() { // from class: X.0IWa
                    @Override // X.InterfaceC472080IWl
                    public final void LIZIZ(TTAPkgInfo pkgInfo) {
                        Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
                    }

                    @Override // X.InterfaceC472080IWl
                    public final void LIZJ(Exception exc) {
                    }

                    @Override // X.InterfaceC472080IWl
                    public final void LJ(long j, long j2) {
                    }

                    @Override // X.InterfaceC472080IWl
                    public final void setVersion(int i) {
                    }

                    @Override // X.InterfaceC472080IWl
                    public final void start() {
                    }

                    @Override // X.InterfaceC472080IWl
                    public final void LIZ(RunnableC472020IWf run) {
                        Intrinsics.checkNotNullParameter(run, "run");
                        this.LIZ.LJIIIZ(run);
                    }

                    @Override // X.InterfaceC472080IWl
                    public final void LIZLLL(TTAPkgFile ttFile, byte[] bytes) {
                        Intrinsics.checkNotNullParameter(ttFile, "ttFile");
                        Intrinsics.checkNotNullParameter(bytes, "bytes");
                        this.LIZ.LJIJJ.putIfAbsent(ttFile.fileName, bytes);
                    }
                }).LIZLLL();
                if (c472010IWeLIZJ instanceof C472000IWd) {
                    byte[] bArr2 = this.LJIJJ.get(str);
                    if (bArr2 != null) {
                        return bArr2;
                    }
                } else {
                    byte[] bArr3 = this.LJIJJ.get(str);
                    if (bArr3 != null) {
                        return bArr3;
                    }
                    TTAPkgInfo pkgInfo = getPkgInfo();
                    TTAPkgFile tTAPkgFileLIZ = pkgInfo.LIZ(str);
                    if (tTAPkgFileLIZ == null) {
                        return null;
                    }
                    byte[] bArrLJIILJJIL = LJIILJJIL(tTAPkgFileLIZ, pkgInfo.getKeySeed());
                    this.LJIJJ.put(str, bArrLJIILJJIL);
                    return bArrLJIILJJIL;
                }
            }
            return null;
        }
    }

    public final boolean checkDirectoryOfPkgSync(String pathUrl) {
        Intrinsics.checkNotNullParameter(pathUrl, "pathUrl");
        try {
            Collection<String> collectionLIZIZ = getPkgInfo().LIZIZ();
            if (!(collectionLIZIZ instanceof Collection) || !collectionLIZIZ.isEmpty()) {
                Iterator<T> it = collectionLIZIZ.iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.startsWith$default((String) it.next(), pathUrl, false, 2, null)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ba.pkg2", "chdir2ofpksy", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final Set<String> getPkgFileListSync(String pathUrl) {
        Intrinsics.checkNotNullParameter(pathUrl, "pathUrl");
        HashSet hashSet = new HashSet();
        try {
            for (String str : getPkgInfo().LIZIZ()) {
                if (StringsKt__StringsJVMKt.startsWith$default(str, pathUrl, false, 2, null)) {
                    String relatePath = PathUtils.relativize(str, pathUrl);
                    Intrinsics.checkNotNullExpressionValue(relatePath, "relatePath");
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) relatePath, new String[]{"/"}, false, 0, 6, (Object) null);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listSplit$default) {
                        if (!StringsKt__StringsKt.isBlank((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        hashSet.add(arrayList.get(0));
                    }
                }
            }
            return hashSet;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.pk.ba.pkg2", "gpkfilisy", "java/lang/Throwable", ProfileManager.VERSION);
            return hashSet;
        }
    }

    public final byte[] LJI(String str) throws Event {
        byte[] bArr;
        LIZ();
        String strLJIILL = LJIILL(str);
        byte[] bArr2 = this.LJIJJ.get(strLJIILL);
        if (bArr2 != null) {
            return bArr2;
        }
        TTAPkgInfo pkgInfo = getPkgInfo();
        TTAPkgFile tTAPkgFileLIZ = pkgInfo.LIZ(strLJIILL);
        if (tTAPkgFileLIZ == null) {
            return null;
        }
        C472050IWi c472050IWi = tTAPkgFileLIZ.LIZIZ;
        if (getPkgFile().exists()) {
            synchronized (c472050IWi) {
                byte[] bArr3 = this.LJIJJ.get(strLJIILL);
                if (bArr3 != null) {
                    return bArr3;
                }
                byte[] bArrLJIILJJIL = LJIILJJIL(tTAPkgFileLIZ, pkgInfo.getKeySeed());
                this.LJIJJ.put(strLJIILL, bArrLJIILJJIL);
                return bArrLJIILJJIL;
            }
        }
        synchronized (c472050IWi) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            synchronized (this.LJIIZILJ) {
                boolean z = this.LJ;
                booleanRef.element = z;
                if (!z) {
                    this.LJIIZILJ.put(c472050IWi.LIZ, c472050IWi);
                }
            }
            if (booleanRef.element) {
                byte[] bArr4 = this.LJIJJ.get(strLJIILL);
                if (bArr4 != null) {
                    return bArr4;
                }
                byte[] bArrLJIILLIIL = LJIILLIIL(strLJIILL);
                if (bArrLJIILLIIL != null) {
                    return bArrLJIILLIIL;
                }
            } else {
                synchronized (c472050IWi) {
                    c472050IWi.wait();
                    bArr = this.LJIJJ.get(strLJIILL);
                    if (bArr != null) {
                    }
                }
                return bArr;
            }
            LIZ();
            throw new ErrorCodeEvent(ErrorCode.MAIN.CAN_NOT_FOUND_PKG_FILE, "file:".concat(strLJIILL), null, null);
        }
    }

    public final byte[] LJIILJJIL(TTAPkgFile tTAPkgFile, byte[] bArr) throws Throwable {
        RandomAccessFile randomAccessFile;
        byte[] bArr2 = new byte[tTAPkgFile.size];
        try {
            randomAccessFile = new RandomAccessFile(getPkgFile(), "r");
            try {
                randomAccessFile.seek(tTAPkgFile.LIZ);
                randomAccessFile.read(bArr2, 0, tTAPkgFile.size);
                if (bArr != null) {
                    Boolean boolIsIntrealEncFile = DecryptUtil.isIntrealEncFile(tTAPkgFile.fileName);
                    Intrinsics.checkNotNullExpressionValue(boolIsIntrealEncFile, "isIntrealEncFile(ttaPkgFile.fileName)");
                    if (boolIsIntrealEncFile.booleanValue()) {
                        DecryptUtil.intervalDecrypt(bArr2, bArr);
                    } else {
                        DecryptUtil.headEncDecrypt(bArr2, bArr);
                    }
                }
                IOUtils.close(randomAccessFile);
                return bArr2;
            } catch (Throwable th) {
                th = th;
                IOUtils.close(randomAccessFile);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0IWZ] */
    public PkgReader(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = new C472050IWi("-*#version");
        this.LIZLLL = new C472050IWi("-*#pkg_info");
        this.LJIILL = -1L;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 115));
        this.LJIIZILJ = new HashMap<>();
        this.LJIJI = new AtomicInteger(0);
        this.LJIJJ = new ConcurrentHashMap<>();
        this.LJIJJLI = new ArrayList<>();
        this.LJIL = BdpTask.Companion.produceGroup(1);
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 113));
        this.LJJIII = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 112));
        this.LJJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 114));
        this.LJJIIJZLJL = new InterfaceC472080IWl() { // from class: X.0IWZ
            @Override // X.InterfaceC472080IWl
            public final void start() {
                PkgSourceType pkgSourceType;
                C472010IWe c472010IWe;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decoderCallback type:");
                sb.append(this.LIZ.getSourceType());
                sb.append(" start:");
                BdpLogger.i("PkgReader", StringBuilderCache.release(sb), this.LIZ.getPkgFile().getAbsolutePath());
                this.LIZ.LJIIIIZZ = System.currentTimeMillis();
                this.LIZ.LJIIIZ = SystemClock.elapsedRealtime();
                C472070IWk c472070IWk = this.LIZ.LJIJ;
                if (c472070IWk != null && (c472010IWe = c472070IWk.LIZ) != null) {
                    pkgSourceType = c472010IWe.LIZIZ;
                } else {
                    pkgSourceType = null;
                }
                if (Intrinsics.areEqual(pkgSourceType, PkgSourceType.Net.INSTANCE)) {
                    this.LIZ.LJIIJJI();
                }
            }

            @Override // X.InterfaceC472080IWl
            public final void LIZ(RunnableC472020IWf run) {
                Intrinsics.checkNotNullParameter(run, "run");
                this.LIZ.LJIIIZ(run);
            }

            @Override // X.InterfaceC472080IWl
            public final void setVersion(int i) {
                if (this.LIZ.LJI != null) {
                    return;
                }
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("PkgReader", "decoderCallback setVersion");
                }
                this.LIZ.LJI = Integer.valueOf(i);
                PkgReader pkgReader = this.LIZ;
                synchronized (pkgReader.LIZJ) {
                    pkgReader.LIZJ.notifyAll();
                }
            }

            @Override // X.InterfaceC472080IWl
            public final void LIZIZ(TTAPkgInfo pkgInfo) {
                Intrinsics.checkNotNullParameter(pkgInfo, "pkgInfo");
                if (this.LIZ.LJII != null) {
                    return;
                }
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("decoderCallback setPkgInfo:");
                    sb.append(pkgInfo);
                    BdpLogger.d("PkgReader", StringBuilderCache.release(sb));
                }
                PkgReader pkgReader = this.LIZ;
                pkgReader.LJII = pkgInfo;
                synchronized (pkgReader.LIZLLL) {
                    pkgReader.LIZLLL.notifyAll();
                }
                this.LIZ.LJIIJ = System.currentTimeMillis();
                this.LIZ.LJIIJJI = SystemClock.elapsedRealtime();
            }

            @Override // X.InterfaceC472080IWl
            public final void LIZJ(Exception exc) {
                Event errorCodeEvent;
                C472010IWe c472010IWe;
                InterfaceC471990IWc interfaceC471990IWc;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decoderCallback type:");
                sb.append(this.LIZ.getSourceType());
                sb.append(" decoderFinish ");
                sb.append(this.LIZ.getPkgFile().getAbsolutePath());
                sb.append(" :");
                boolean z2 = false;
                BdpLogger.i("PkgReader", StringBuilderCache.release(sb), exc);
                PkgReader pkgReader = this.LIZ;
                PkgSourceType pkgSourceType = null;
                if (exc instanceof Event) {
                    errorCodeEvent = (Event) exc;
                } else if (exc != null) {
                    errorCodeEvent = new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "pkg load failed.", exc, null);
                } else {
                    errorCodeEvent = null;
                }
                pkgReader.LJFF = errorCodeEvent;
                PkgReader pkgReader2 = this.LIZ;
                synchronized (pkgReader2.LIZJ) {
                    pkgReader2.LIZJ.notifyAll();
                }
                PkgReader pkgReader3 = this.LIZ;
                synchronized (pkgReader3.LIZLLL) {
                    pkgReader3.LIZLLL.notifyAll();
                }
                HashMap map = new HashMap();
                PkgReader pkgReader4 = this.LIZ;
                synchronized (pkgReader4.LJIIZILJ) {
                    map.putAll(pkgReader4.LJIIZILJ);
                    pkgReader4.LJIIZILJ.clear();
                    pkgReader4.LJ = true;
                }
                for (Map.Entry entry : map.entrySet()) {
                    synchronized (entry.getValue()) {
                        ((C472050IWi) entry.getValue()).notifyAll();
                    }
                }
                this.LIZ.LJIIL = System.currentTimeMillis();
                this.LIZ.LJIILIIL = SystemClock.elapsedRealtime();
                C472070IWk c472070IWk = this.LIZ.LJIJ;
                if (c472070IWk != null) {
                    c472010IWe = c472070IWk.LIZ;
                    if (c472010IWe != null) {
                        pkgSourceType = c472010IWe.LIZIZ;
                    }
                } else {
                    c472010IWe = null;
                }
                if (Intrinsics.areEqual(pkgSourceType, PkgSourceType.Net.INSTANCE)) {
                    this.LIZ.LJIIJ(exc);
                } else if (c472010IWe != null && (interfaceC471990IWc = c472010IWe.LIZ) != null && interfaceC471990IWc.LIZ()) {
                    PkgReader pkgReader5 = this.LIZ;
                    if (exc == null) {
                        z2 = true;
                    }
                    pkgReader5.LJIIL(pkgReader5.LJIILL, z2);
                }
                PkgReader pkgReader6 = this.LIZ;
                if (!pkgReader6.LJJI) {
                    pkgReader6.LJJI = true;
                    synchronized (pkgReader6.LJIJJLI) {
                        pkgReader6.LJIJJLI.clear();
                    }
                }
            }

            @Override // X.InterfaceC472080IWl
            public final void LIZLLL(TTAPkgFile ttFile, byte[] bytes) {
                Intrinsics.checkNotNullParameter(ttFile, "ttFile");
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                if (this.LIZ.LJIJJ.putIfAbsent(ttFile.fileName, bytes) != null) {
                    return;
                }
                synchronized (ttFile.LIZIZ) {
                    ttFile.LIZIZ.notifyAll();
                }
            }

            @Override // X.InterfaceC472080IWl
            public final void LJ(long j, long j2) {
                PkgReader pkgReader = this.LIZ;
                if (!pkgReader.LJJI) {
                    pkgReader.LJJ = j2;
                    if (j2 != 0 && j2 < j) {
                        if (SystemClock.elapsedRealtime() > pkgReader.LJJIFFI + 100) {
                            pkgReader.LJJIFFI = SystemClock.elapsedRealtime();
                            BdpTask.Builder builder = new BdpTask.Builder();
                            builder.group(pkgReader.LJIL);
                            builder.onCPU();
                            builder.runnable(new ALambdaS73S0100100_11(pkgReader, j, 1));
                            builder.start();
                            return;
                        }
                        return;
                    }
                    if (j2 >= j) {
                        pkgReader.LJJI = true;
                    }
                    BdpPool.cancelGroup(pkgReader.LJIL);
                    pkgReader.LJJIFFI = SystemClock.elapsedRealtime();
                    BdpTask.Builder builder2 = new BdpTask.Builder();
                    builder2.group(pkgReader.LJIL);
                    builder2.onIO();
                    builder2.runnable(new ALambdaS73S0100100_11(pkgReader, j, 0));
                    builder2.start();
                }
            }
        };
    }
}

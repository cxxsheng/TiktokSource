package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile;

import X.C0MGV;
import X.C1744930vOq;
import X.C21446718pi;
import X.C21446918pk;
import X.C21447018pl;
import X.C21447318po;
import X.C21447418pp;
import X.C525130Kbs;
import X.C558610Lom;
import X.C558620Lon;
import X.C559630LqQ;
import X.CallableC525120Kbr;
import X.InterfaceC1774430wAQ;
import X.InterfaceC21444218pJ;
import X.InterfaceC21446318pe;
import X.InterfaceC579730Mhk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.VideoMsgSender;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.CommandExecutor;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.CompileUploadManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$UploadStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.bduploader.BDVideoUploader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class CompileUploadManager {
    public static final Lazy<CompileUploadManager> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(669));
    public final ConcurrentHashMap<Long, C21446918pk> LIZ = new ConcurrentHashMap<>();

    public final void LIZJ(long j, String str, C558620Lon c558620Lon) {
        C21447418pp c21447418pp;
        InterfaceC21446318pe interfaceC21446318pe;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskId = ");
        sb.append(j);
        sb.append(" from = ");
        sb.append(str);
        sb.append(" info = ");
        sb.append(c558620Lon);
        IMLog.e("CompileUploadManager-im-media", StringBuilderCache.release(sb));
        C21446918pk c21446918pk = this.LIZ.get(Long.valueOf(j));
        if (c21446918pk != null && (interfaceC21446318pe = c21446918pk.LIZLLL) != null) {
            interfaceC21446318pe.LIZJ(c558620Lon);
        }
        C21446918pk c21446918pk2 = this.LIZ.get(Long.valueOf(j));
        if (c21446918pk2 != null && (c21447418pp = c21446918pk2.LIZJ) != null) {
            c21447418pp.LJ();
        }
        this.LIZ.remove(Long.valueOf(j));
    }

    public final void LIZIZ(long j, String str, double d) {
        C21446918pk c21446918pk;
        C21447018pl c21447018pl;
        double d2;
        InterfaceC21446318pe interfaceC21446318pe;
        C21447018pl c21447018pl2;
        C21446918pk c21446918pk2;
        C21447018pl c21447018pl3;
        int iHashCode = str.hashCode();
        if (iHashCode != -1342947139) {
            if (iHashCode != 48635759) {
                if (iHashCode == 494632486 && str.equals("upload_check_image") && (c21446918pk2 = this.LIZ.get(Long.valueOf(j))) != null && (c21447018pl3 = c21446918pk2.LJ) != null) {
                    c21447018pl3.LIZJ = d;
                }
            } else if (str.equals("compile_video")) {
                this.LIZ.get(Long.valueOf(j));
            }
        } else if (str.equals("upload_video") && (c21446918pk = this.LIZ.get(Long.valueOf(j))) != null && (c21447018pl = c21446918pk.LJ) != null) {
            c21447018pl.LIZIZ = d;
        }
        C21446918pk c21446918pk3 = this.LIZ.get(Long.valueOf(j));
        if (c21446918pk3 != null && (c21447018pl2 = c21446918pk3.LJ) != null) {
            d2 = (c21447018pl2.LIZIZ * 0.95d) + (c21447018pl2.LIZJ * 0.05d);
            c21447018pl2.LIZ = d2;
        } else {
            d2 = 0.0d;
        }
        C21446918pk c21446918pk4 = this.LIZ.get(Long.valueOf(j));
        if (c21446918pk4 != null && (interfaceC21446318pe = c21446918pk4.LIZLLL) != null) {
            interfaceC21446318pe.LIZIZ(d2);
        }
    }

    public final void LIZ(long j, String str, boolean z) {
        C21446718pi c21446718pi;
        Boolean bool;
        Boolean bool2;
        C1744930vOq c1744930vOq;
        boolean z2;
        C21447418pp c21447418pp;
        InterfaceC21446318pe interfaceC21446318pe;
        EncryptUrlModel encryptUrlModel;
        InterfaceC21446318pe interfaceC21446318pe2;
        InterfaceC21446318pe interfaceC21446318pe3;
        C21446918pk c21446918pk = this.LIZ.get(Long.valueOf(j));
        if (c21446918pk != null) {
            c21446718pi = c21446918pk.LIZIZ;
        } else {
            c21446718pi = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("taskId = ");
        sb.append(j);
        sb.append(" from = ");
        sb.append(str);
        sb.append(" videoSuccess = ");
        if (c21446718pi != null) {
            bool = c21446718pi.LIZLLL;
        } else {
            bool = null;
        }
        sb.append(bool);
        sb.append(" checkSuccess = ");
        if (c21446718pi != null) {
            bool2 = c21446718pi.LJIIIIZZ;
        } else {
            bool2 = null;
        }
        sb.append(bool2);
        sb.append(" compileResult = ");
        if (c21446718pi != null) {
            c1744930vOq = c21446718pi.LIZJ;
        } else {
            c1744930vOq = null;
        }
        if (c1744930vOq != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        IMLog.i("CompileUploadManager-im-media", StringBuilderCache.release(sb));
        if (c21446718pi != null && Intrinsics.areEqual(c21446718pi.LIZLLL, Boolean.TRUE) && Intrinsics.areEqual(c21446718pi.LJIIIIZZ, Boolean.TRUE) && c21446718pi.LIZJ != null) {
            UrlModel urlModel = c21446718pi.LJIIJ;
            if (urlModel != null) {
                C21446918pk c21446918pk2 = this.LIZ.get(Long.valueOf(j));
                if (c21446918pk2 != null && (interfaceC21446318pe3 = c21446918pk2.LIZLLL) != null) {
                    interfaceC21446318pe3.LJIIL(urlModel, c21446718pi.LJIIIZ);
                }
                ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
                C525130Kbs.LJ(1, urlModel, null, c21446718pi.LIZ);
            }
            C21446918pk c21446918pk3 = this.LIZ.get(Long.valueOf(j));
            if (c21446918pk3 != null && (interfaceC21446318pe2 = c21446918pk3.LIZLLL) != null) {
                interfaceC21446318pe2.LJI(c21446718pi.LIZJ);
            }
            EncryptedVideoContent encryptedVideoContent = c21446718pi.LJFF;
            if (encryptedVideoContent != null && (encryptUrlModel = c21446718pi.LJI) != null) {
                ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap2 = C525130Kbs.LIZ;
                String str2 = c21446718pi.LIZ;
                if (str2 != null) {
                    ImTask.callInBackground("ImResCacheManager_saveToDB", new CallableC525120Kbr(encryptUrlModel, encryptedVideoContent, str2, z));
                }
            }
            C21446918pk c21446918pk4 = this.LIZ.get(Long.valueOf(j));
            if (c21446918pk4 != null && (interfaceC21446318pe = c21446918pk4.LIZLLL) != null) {
                interfaceC21446318pe.LJIIJ(c21446718pi.LJI, c21446718pi.LJFF, c21446718pi.LJ, c21446718pi.LJII);
            }
            C21446918pk c21446918pk5 = this.LIZ.get(Long.valueOf(j));
            if (c21446918pk5 != null && (c21447418pp = c21446918pk5.LIZJ) != null) {
                c21447418pp.LJ();
            }
            this.LIZ.remove(Long.valueOf(j));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.18ph] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.18pg] */
    public final void LIZLLL(final C21447318po params, final boolean z, final InterfaceC21446318pe callback) throws IOException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        VideoMsgSender.LJFF.getClass();
        File file = new File((String) VideoMsgSender.LJIIJ.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(jCurrentTimeMillis);
        sb.append(".v");
        final String absolutePath = new File(file, StringBuilderCache.release(sb)).getAbsolutePath();
        String str = params.LIZ;
        Intrinsics.checkNotNull(absolutePath);
        C21446718pi c21446718pi = new C21446718pi(str, absolutePath);
        final C21447418pp c21447418pp = new C21447418pp(absolutePath);
        if (!c21447418pp.LJIIL) {
            try {
                if (!c21447418pp.LJIIIZ.exists()) {
                    if (!c21447418pp.LJIIIZ.getParentFile().exists()) {
                        c21447418pp.LJIIIZ.getParentFile().mkdirs();
                    }
                    c21447418pp.LJIIIZ.createNewFile();
                }
                c21447418pp.LJIIIIZZ = new RandomAccessFile(c21447418pp.LJIIIZ, "rw");
                c21447418pp.LJIIL = true;
            } catch (FileNotFoundException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con11", "tryInitOutputFile", "java/io/FileNotFoundException", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                C558610Lom c558610Lom = new C558610Lom(2);
                c558610Lom.LIZ(-21L);
                c558610Lom.LIZIZ(e);
                C558620Lon c558620Lon = c558610Lom.LIZ;
                c558620Lon.LIZLLL = "compileVideoFile";
                callback.LIZJ(c558620Lon);
                return;
            } catch (IOException e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con11", "tryInitOutputFile", "java/io/IOException", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 12);
                C558610Lom c558610Lom2 = new C558610Lom(2);
                c558610Lom2.LIZ(-21L);
                c558610Lom2.LIZIZ(e);
                C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                c558620Lon2.LIZLLL = "compileVideoFile";
                callback.LIZJ(c558620Lon2);
                return;
            }
        }
        this.LIZ.put(Long.valueOf(jCurrentTimeMillis), new C21446918pk(jCurrentTimeMillis, c21446718pi, c21447418pp, callback, new C21447018pl(0.0d)));
        C21446918pk c21446918pk = this.LIZ.get(Long.valueOf(jCurrentTimeMillis));
        if (c21446918pk != null && c21446918pk.LIZIZ != null) {
            System.currentTimeMillis();
        }
        UploadManager uploadManagerLIZJ = UploadManager.LIZJ();
        final ?? r2 = new InterfaceC579730Mhk() { // from class: X.18ph
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
                this.a.LIZIZ(jCurrentTimeMillis, "upload_video", d);
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon3) throws IOException {
                String string;
                C21446718pi c21446718pi2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UploadManager onError params.needSoftEncode=");
                sb2.append(params.LJII);
                sb2.append(" info=");
                if (c558620Lon3 != null) {
                    string = c558620Lon3.toString();
                } else {
                    string = null;
                }
                sb2.append(string);
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                C21447318po c21447318po = params;
                if (!c21447318po.LJII) {
                    c21447318po.LJII = true;
                    if (this.a.LIZ.remove(Long.valueOf(jCurrentTimeMillis)) != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("UploadManager onError params.needSoftEncode=");
                        sb3.append(params.LJII);
                        sb3.append(" retry");
                        IMLog.i(StringBuilderCache.release(sb3));
                        this.a.LIZLLL(params, z, callback);
                        return;
                    }
                    return;
                }
                C21446918pk c21446918pk2 = this.a.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk2 != null && (c21446718pi2 = c21446918pk2.LIZIZ) != null) {
                    c21446718pi2.LIZLLL = Boolean.FALSE;
                }
                this.a.LIZJ(jCurrentTimeMillis, "upload_video", c558620Lon3);
            }

            @Override // X.InterfaceC579730Mhk
            public final void LJIIJ(EncryptUrlModel encryptUrlModel, EncryptedVideoContent encryptedVideoContent, String str2, boolean z2) {
                C21446718pi c21446718pi2;
                C21446718pi c21446718pi3;
                C21446718pi c21446718pi4;
                C21446718pi c21446718pi5;
                C21446718pi c21446718pi6;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UploadManager onComplete uploadVideoPath = ");
                sb2.append(str2);
                sb2.append(" encryptedVideoContent = ");
                sb2.append(encryptedVideoContent);
                sb2.append(" encryptedPosterContent = ");
                sb2.append(encryptUrlModel);
                sb2.append(" realUpload = ");
                sb2.append(z2);
                IMLog.LIZIZ("CompileUploadManager-im-media", StringBuilderCache.release(sb2));
                C21446918pk c21446918pk2 = this.a.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk2 != null && (c21446718pi6 = c21446918pk2.LIZIZ) != null) {
                    c21446718pi6.LIZLLL = Boolean.TRUE;
                }
                C21446918pk c21446918pk3 = this.a.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk3 != null && (c21446718pi5 = c21446918pk3.LIZIZ) != null) {
                    c21446718pi5.LJ = str2;
                }
                C21446918pk c21446918pk4 = this.a.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk4 != null && (c21446718pi4 = c21446918pk4.LIZIZ) != null) {
                    c21446718pi4.LJFF = encryptedVideoContent;
                }
                C21446918pk c21446918pk5 = this.a.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk5 != null && (c21446718pi3 = c21446918pk5.LIZIZ) != null) {
                    c21446718pi3.LJI = encryptUrlModel;
                }
                C21446918pk c21446918pk6 = this.a.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk6 != null && (c21446718pi2 = c21446918pk6.LIZIZ) != null) {
                    c21446718pi2.LJII = z2;
                }
                C21446918pk c21446918pk7 = this.a.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk7 != null && c21446918pk7.LIZIZ != null) {
                    System.currentTimeMillis();
                    this.a.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                }
                this.a.LIZIZ(jCurrentTimeMillis, "upload_video", 1.0d);
                this.a.LIZ(jCurrentTimeMillis, UGCMonitor.TYPE_VIDEO, params.LJFF);
            }
        };
        InterfaceC21444218pJ interfaceC21444218pJ = new InterfaceC21444218pJ() { // from class: X.18pn
            @Override // X.InterfaceC21444218pJ
            public final void cancel() {
                IMLog.i("UploaderReadCallback cancel");
            }

            @Override // X.InterfaceC21444218pJ
            public final String getPath() {
                IMLog.i("UploaderReadCallback getPath");
                String str2 = absolutePath;
                Intrinsics.checkNotNull(str2);
                return str2;
            }

            @Override // X.InterfaceC21444218pJ
            public final long getValue(int i) {
                Number numberValueOf;
                if (i == 0 && c21447418pp.LJIIJJI) {
                    numberValueOf = Long.valueOf(new File(absolutePath).length());
                } else if (i == 2) {
                    try {
                        numberValueOf = Long.valueOf(c21447418pp.LIZJ());
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.CompileUploadManager$compileVideoFile$2", "gva", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("UploaderReadCallback getValue Exception = ");
                        sb2.append(e3.getMessage());
                        IMLog.e("CompileUploadManager-im-media", StringBuilderCache.release(sb2));
                        numberValueOf = -1;
                    }
                } else if (i == 4) {
                    try {
                        numberValueOf = Long.valueOf(c21447418pp.LJIIIZ.length());
                    } catch (Exception e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.CompileUploadManager$compileVideoFile$2", "gva", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e4, false, false, 14);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("UploaderReadCallback getAvailableFileSizeValue Exception = ");
                        sb3.append(e4.getMessage());
                        IMLog.e("CompileUploadManager-im-media", StringBuilderCache.release(sb3));
                        numberValueOf = -1;
                    }
                } else {
                    numberValueOf = -1;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("UploaderReadCallback getValue key = ");
                sb4.append(i);
                sb4.append(" result = ");
                sb4.append(numberValueOf);
                IMLog.LIZ(StringBuilderCache.release(sb4));
                return numberValueOf.longValue();
            }

            @Override // X.InterfaceC21444218pJ
            public final int readSlice(int i, byte[] bArr, int i2) {
                IMLog.i("UploaderReadCallback readSlice sliceID = " + i + " data = " + bArr + " size = " + i2);
                try {
                    return c21447418pp.LIZIZ(i, i2, bArr);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.CompileUploadManager$compileVideoFile$2", "readSlice", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.e("CompileUploadManager-im-media", "UploaderReadCallback readSlice Exception = " + e3.getMessage());
                    return -1;
                }
            }

            @Override // X.InterfaceC21444218pJ
            public final int readSliceByOffset(long j, byte[] bArr, int i, int i2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UploaderReadCallback readSliceByOffset offset = ");
                sb2.append(j);
                sb2.append(" data = ");
                sb2.append(bArr);
                sb2.append(" maxSize = ");
                sb2.append(i);
                sb2.append(" minSize = ");
                sb2.append(i2);
                IMLog.i(StringBuilderCache.release(sb2));
                try {
                    return c21447418pp.LJFF(i, j, bArr, i2);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.CompileUploadManager$compileVideoFile$2", "readSliceByOffset", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("UploaderReadCallback readSliceByOffset Exception = ");
                    sb3.append(e3.getMessage());
                    IMLog.e("CompileUploadManager-im-media", StringBuilderCache.release(sb3));
                    return -1;
                }
            }
        };
        BDUploadController bDUploadController = uploadManagerLIZJ.LIZ;
        C0MGV c0mgv = new C0MGV() { // from class: X.18pS
            @Override // X.C0MGV
            public final /* synthetic */ void LIZ() {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
                r2.LIZIZ(d);
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon3) {
                r2.LIZJ(c558620Lon3);
            }

            @Override // X.C0MGV
            public final void LJIIZILJ(String str2, EncryptedVideoContent encryptedVideoContent, EncryptUrlModel encryptUrlModel) {
                r2.LJIIJ(encryptUrlModel, encryptedVideoContent, str2, true);
            }
        };
        bDUploadController.getClass();
        bDUploadController.LIZ(jCurrentTimeMillis, false, z, interfaceC21444218pJ, c0mgv, 0);
        ?? r5 = new InterfaceC1774430wAQ() { // from class: X.18pg
            @Override // X.InterfaceC1774430wAQ
            public final void onCompiledProgress(float f) {
                this.LIZ.LIZIZ(jCurrentTimeMillis, "compile_video", f);
            }

            @Override // X.InterfaceC1774430wAQ
            public final void onCompiledVideoSuccess(String str2) {
                this.LIZ.LIZIZ(jCurrentTimeMillis, "compile_video", 1.0d);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CompiledCallBack onCompiledSuccess outputPath = ");
                sb2.append(str2);
                IMLog.i(StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC1774430wAQ
            public final void onCompiledError(Throwable throwable) {
                long j;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                String message = throwable.getMessage();
                if (message != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "compile_retry", false, 2, (Object) null)) {
                    j = -30;
                } else {
                    j = -1;
                }
                CompileUploadManager compileUploadManager = this.LIZ;
                long j2 = jCurrentTimeMillis;
                C558610Lom c558610Lom3 = new C558610Lom(2);
                c558610Lom3.LIZ(j);
                c558610Lom3.LIZIZ(throwable);
                compileUploadManager.LIZJ(j2, "compile_video", c558610Lom3.LIZ);
            }

            @Override // X.InterfaceC1774430wAQ
            public final void LIZ(C1744930vOq result) {
                InterfaceC21446318pe interfaceC21446318pe;
                C21446718pi c21446718pi2;
                Intrinsics.checkNotNullParameter(result, "result");
                IMLog.i("CompiledCallBack onCompiledResult");
                this.LIZ.LIZIZ(jCurrentTimeMillis, "compile_video", 1.0d);
                C21446918pk c21446918pk2 = this.LIZ.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk2 != null && (c21446718pi2 = c21446918pk2.LIZIZ) != null) {
                    c21446718pi2.LIZJ = result;
                }
                C21446918pk c21446918pk3 = this.LIZ.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk3 != null && (interfaceC21446318pe = c21446918pk3.LIZLLL) != null) {
                    interfaceC21446318pe.LJIJ();
                }
                this.LIZ.LIZ(jCurrentTimeMillis, "compiledResult", params.LJFF);
            }

            @Override // X.InterfaceC1774430wAQ
            public final void onCompiledVideoCover(String checkPath) {
                C21446718pi c21446718pi2;
                Intrinsics.checkNotNullParameter(checkPath, "checkPath");
                IMLog.i("CompiledCallBack onCompiledVideoCover ");
                C21446918pk c21446918pk2 = this.LIZ.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk2 != null && c21446918pk2.LIZIZ != null) {
                    System.currentTimeMillis();
                    this.LIZ.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                }
                if (C1900090zR6.LIZ(checkPath)) {
                    final CompileUploadManager compileUploadManager = this.LIZ;
                    final long j = jCurrentTimeMillis;
                    final boolean z2 = params.LJFF;
                    compileUploadManager.getClass();
                    UploadManager.LIZJ().LJI(checkPath, 0, 1, new InterfaceC558330LoK() { // from class: X.18pj
                        @Override // X.InterfaceC558370LoO
                        public final void LIZIZ(double d) {
                            compileUploadManager.LIZIZ(j, "upload_check_image", d);
                        }

                        @Override // X.InterfaceC558370LoO
                        public final void LIZJ(C558620Lon c558620Lon3) {
                            C21446718pi c21446718pi3;
                            C21446918pk c21446918pk3 = compileUploadManager.LIZ.get(Long.valueOf(j));
                            if (c21446918pk3 != null && (c21446718pi3 = c21446918pk3.LIZIZ) != null) {
                                c21446718pi3.LJIIIIZZ = Boolean.FALSE;
                            }
                            compileUploadManager.LIZJ(j, "upload_check_image", c558620Lon3);
                        }

                        @Override // X.InterfaceC558330LoK
                        public final void LJIILL(UrlModel urlModel, String str2, boolean z3) {
                            C21446718pi c21446718pi3;
                            C21446718pi c21446718pi4;
                            C21446718pi c21446718pi5;
                            C21446918pk c21446918pk3 = compileUploadManager.LIZ.get(Long.valueOf(j));
                            if (c21446918pk3 != null && (c21446718pi5 = c21446918pk3.LIZIZ) != null) {
                                c21446718pi5.LJIIIIZZ = Boolean.TRUE;
                            }
                            C21446918pk c21446918pk4 = compileUploadManager.LIZ.get(Long.valueOf(j));
                            if (c21446918pk4 != null && (c21446718pi4 = c21446918pk4.LIZIZ) != null) {
                                c21446718pi4.LJIIIZ = str2;
                            }
                            C21446918pk c21446918pk5 = compileUploadManager.LIZ.get(Long.valueOf(j));
                            if (c21446918pk5 != null && (c21446718pi3 = c21446918pk5.LIZIZ) != null) {
                                c21446718pi3.LJIIJ = urlModel;
                            }
                            compileUploadManager.LIZ.get(Long.valueOf(j));
                            compileUploadManager.LIZIZ(j, "upload_check_image", 1.0d);
                            compileUploadManager.LIZ(j, "upload_check_image", z2);
                        }
                    }, "", false, true);
                    return;
                }
                C21446918pk c21446918pk3 = this.LIZ.LIZ.get(Long.valueOf(jCurrentTimeMillis));
                if (c21446918pk3 != null && (c21446718pi2 = c21446918pk3.LIZIZ) != null) {
                    c21446718pi2.LJIIIIZZ = Boolean.FALSE;
                }
                CompileUploadManager compileUploadManager2 = this.LIZ;
                long j2 = jCurrentTimeMillis;
                C558610Lom c558610Lom3 = new C558610Lom(2);
                c558610Lom3.LIZ(-22L);
                C558620Lon c558620Lon3 = c558610Lom3.LIZ;
                c558620Lon3.LIZLLL = "onCompiledVideoCover";
                compileUploadManager2.LIZJ(j2, "compile_video", c558620Lon3);
            }

            @Override // X.InterfaceC1774430wAQ
            public final void onCompiledVideoFailed(int i, int i2, float f, String str2) throws IOException {
                boolean z2;
                BDVideoUploader bDVideoUploader;
                this.LIZ.getClass();
                if (i2 != -214 && i2 != -211) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CompiledCallBack onCompiledFail fix errorCode = ");
                    sb2.append(i);
                    sb2.append(" ext = ");
                    sb2.append(i2);
                    sb2.append(" f = ");
                    sb2.append(f);
                    sb2.append(" msg = ");
                    sb2.append(str2);
                    IMLog.i(StringBuilderCache.release(sb2));
                    C21447418pp c21447418pp2 = c21447418pp;
                    if (c21447418pp2.LJIILIIL == ConcurrentUploadConstants$UploadStatus.UPLOADING) {
                        c21447418pp2.LJIILIIL = ConcurrentUploadConstants$UploadStatus.UPLOAD_CANCEL;
                        try {
                            CommandExecutor commandExecutor = c21447418pp2.LJII;
                            if (commandExecutor != null) {
                                commandExecutor.LIZ(new C21447718ps(c21447418pp2));
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con11", "can1up", "java/lang/Exception", ProfileManager.VERSION);
                            C559630LqQ.LJI(e3, false, false, 14);
                        }
                    }
                    UploadManager uploadManagerLIZJ2 = UploadManager.LIZJ();
                    long j = jCurrentTimeMillis;
                    BDUploadController bDUploadController2 = uploadManagerLIZJ2.LIZ;
                    if (bDUploadController2.LIZLLL.containsKey(Long.valueOf(j)) && (bDVideoUploader = bDUploadController2.LIZLLL.get(Long.valueOf(j))) != null) {
                        bDVideoUploader.close();
                    }
                    params.LJII = true;
                    if (this.LIZ.LIZ.remove(Long.valueOf(jCurrentTimeMillis)) != null) {
                        this.LIZ.LIZLLL(params, z, callback);
                        return;
                    }
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("CompiledCallBack onCompiledFail errorCode = ");
                sb3.append(i);
                sb3.append(" ext = ");
                sb3.append(i2);
                sb3.append(" f = ");
                sb3.append(f);
                sb3.append(" msg = ");
                sb3.append(str2);
                IMLog.i(StringBuilderCache.release(sb3));
            }
        };
        Function4<byte[], Long, Integer, Boolean, Unit> function4 = new Function4<byte[], Long, Integer, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.CompileUploadManager$compileVideoFile$4
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(byte[] bArr, Long l, Integer num, Boolean bool) {
                byte[] bytes = bArr;
                long jLongValue = l.longValue();
                int iIntValue = num.intValue();
                boolean zBooleanValue = bool.booleanValue();
                Intrinsics.checkNotNullParameter(bytes, "bytes");
                try {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("concurrentUploadByFile produce bytes offset=");
                    sb2.append(jLongValue);
                    sb2.append(" len=");
                    sb2.append(bytes.length);
                    sb2.append(" size=");
                    sb2.append(iIntValue);
                    sb2.append(" isFinish=");
                    sb2.append(zBooleanValue);
                    IMLog.i(StringBuilderCache.release(sb2));
                    c21447418pp.LIZLLL(bytes, jLongValue, iIntValue, zBooleanValue);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.CompileUploadManager$compileVideoFile$4", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("compileVideo produce = ");
                    sb3.append(e3.getMessage());
                    IMLog.e("CompileUploadManager-im-media", StringBuilderCache.release(sb3));
                }
                return Unit.INSTANCE;
            }
        };
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAvTools().LJIIIIZZ() == null) {
            CrashlyticsWrapper.log("VideoCompileHelper compileVideoInternal service null");
        } else {
            platformAbility.getAvTools().LJIILL(params, r5, function4);
        }
    }
}

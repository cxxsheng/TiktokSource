package com.bytedance.lynx.webview.preparation;

import O.O;
import X.C21699319pM;
import X.C21701419ph;
import X.C21702119po;
import X.C21702719pu;
import X.C21704019q7;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.glue.Brotli;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;

/* loaded from: classes41.dex */
public final class DecompressManager {
    public static volatile boolean LJII;
    public final C21701419ph LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public enum DecompressError {
        CHECK_ERROR("RSA/MD5 check failed."),
        EXTRACT_UTIL_FAILED("extract libwebview_util.so failed."),
        LOAD_UTIL_SO_FAILED("load libwebview_util.so failed."),
        EXTRACT_COMPONENTS_FAILED("extract components failed."),
        BROTLI_DECODE_FAILED("brotli decode failed."),
        FINISH_DECOMPRESS_FAILED("finish decompress failed.");

        public final String description;

        @Override // java.lang.Enum
        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Decompress: ");
            sb.append(this.description);
            return StringBuilderCache.release(sb);
        }

        DecompressError(String str) {
            this.description = str;
        }
    }

    public final void LIZ() {
        File file = new File(this.LJ);
        if (file.exists()) {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                C21704019q7.LIZLLL("[Decompress] Zip file deleted successfully.");
            } else {
                C21704019q7.LIZIZ("[Decompress] Failed to delete zip file.");
            }
        }
    }

    public final boolean LIZIZ() {
        String str;
        C21702119po.LJ(this.LIZ.LIZIZ, EventType.PREPARE_DECOMPRESS_RUNNING);
        if (TTWebContext.LJII().equals("64")) {
            str = "lib/arm64-v8a/";
        } else {
            str = "lib/armeabi-v7a/";
        }
        if (!C21699319pM.LJIIIIZZ(C21702719pu.LJIIL(this.LIZIZ), this.LIZJ, str, "libwebview_util.so", "libttutil.so")) {
            C21704019q7.LIZIZ("[Decompress] Failed to extract WebView utility library.");
            LIZJ(DecompressError.EXTRACT_UTIL_FAILED.toString());
        } else {
            try {
                if (!LJII) {
                    new StringBuilder();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(O.C(this.LIZJ, "libttutil.so"));
                    LJII = true;
                    C21704019q7.LIZLLL("[Decompress] WebView utility library loaded successfully.");
                }
                if (!C21699319pM.LJIIIIZZ(this.LJ, this.LIZJ, str, "libwebview.so", null)) {
                    C21704019q7.LIZIZ("[Decompress] Failed to extract WebView core library.");
                } else if (!C21699319pM.LJIIIIZZ(this.LJ, this.LIZJ, str, "libwebview_res.so", "ttwebview_res.apk")) {
                    C21704019q7.LIZIZ("[Decompress] Failed to extract WebView resources.");
                } else {
                    if (!Brotli.decompress(new File(this.LIZLLL).getAbsolutePath(), this.LIZJ)) {
                        C21704019q7.LIZIZ("[Decompress] Brotli decompression failed.");
                        LIZJ(DecompressError.BROTLI_DECODE_FAILED.toString());
                        return false;
                    }
                    File file = new File(this.LIZLLL);
                    if (file.exists()) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                            C21704019q7.LIZLLL("[Decompress] Deleted libwebview.so file.");
                        } else {
                            C21704019q7.LIZIZ("[Decompress] Failed to delete libwebview.so file.");
                        }
                    }
                    long jLJ = C21699319pM.LJ();
                    File file2 = new File(this.LJFF);
                    File file3 = new File(this.LJI);
                    if (file2.exists() && file3.exists()) {
                        C21704019q7.LIZLLL("[Decompress] Change the last_modified of so and dex.");
                        file2.setLastModified(jLJ);
                        file3.setLastModified(jLJ);
                        TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.edit().putBoolean("has_changed_last_modified", true).apply();
                        this.LIZ.LIZ.LJIIJ = true;
                    }
                    new StringBuilder();
                    File file4 = new File(O.C(this.LIZJ, "libttutil.so"));
                    if (file4.exists()) {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4)) {
                            C21704019q7.LIZLLL("[Decompress] Deleted webview_util.so file.");
                        } else {
                            C21704019q7.LIZIZ("[Decompress] Failed to delete webview_util.so file.");
                        }
                    }
                    try {
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ly.we.preparation.DecompressManager", "finishDecompress", "java/io/IOException", ProfileManager.VERSION);
                        C21704019q7.LIZJ("[Decompress] Failed to create finish file. Error: ", e);
                    }
                    if (new File(C21702719pu.LJI(this.LIZIZ)).createNewFile()) {
                        LIZ();
                        return true;
                    }
                    C21704019q7.LIZIZ("[Decompress] Failed to create finish file.");
                    C21704019q7.LIZIZ("[Decompress] Failed to finish decompression.");
                    LIZJ(DecompressError.FINISH_DECOMPRESS_FAILED.toString());
                    return false;
                }
                C21704019q7.LIZIZ("[Decompress] Failed to extract WebView components.");
                LIZJ(DecompressError.EXTRACT_COMPONENTS_FAILED.toString());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ly.we.preparation.DecompressManager", "prepareAssetsApks", "java/lang/Throwable", ProfileManager.VERSION);
                C21704019q7.LIZJ("[Decompress] prepareAssetsApks::System.load. Error: ", th);
                LIZJ(DecompressError.LOAD_UTIL_SO_FAILED.toString());
            }
        }
        C21702119po.LJ(this.LIZ.LIZIZ, EventType.PREPARE_DECOMPRESS_METHOD_NOT_FOUND);
        return false;
    }

    public final void LIZJ(String str) {
        this.LIZ.LIZIZ.k = str;
    }

    public DecompressManager(C21701419ph c21701419ph) {
        this.LIZ = c21701419ph;
        String str = c21701419ph.LIZIZ.b;
        this.LIZIZ = str;
        this.LIZLLL = C21702719pu.LJIIJ(str);
        this.LIZJ = C21702719pu.LIZIZ(str);
        this.LJ = C21702719pu.LJIIL(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C21702719pu.LIZIZ(str));
        sb.append("libwebviewbytedance.so");
        this.LJFF = StringBuilderCache.release(sb);
        this.LJI = C21702719pu.LIZLLL(str);
    }
}

package com.weibo.ssosdk;

import X.C2221721Bqh;
import X.C2221761Bql;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.weibo.ssosdk.WeiboSsoSdk;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes43.dex */
public class WeiboSsoSdk {
    public static WeiboSsoSdk LJ;
    public static C2221721Bqh LJFF;
    public volatile ReentrantLock LIZ = new ReentrantLock(true);
    public boolean LIZIZ = true;
    public C2221761Bql LIZJ;
    public int LIZLLL;

    private native String riseWind(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i, int i2);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("wind");
    }

    public static File LIZ() {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(LJFF.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("weibo_sso_sdk_aid");
        sb.append(1);
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
    }

    public WeiboSsoSdk() throws Exception {
        C2221721Bqh c2221721Bqh = LJFF;
        if (c2221721Bqh != null && c2221721Bqh.LIZIZ()) {
            this.LIZLLL = 0;
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.1Bqi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    String strLIZIZ;
                    WeiboSsoSdk weiboSsoSdk;
                    while (true) {
                        try {
                            Thread.sleep(86400000L);
                            C2221761Bql c2221761Bql = this.a.LIZJ;
                            if (c2221761Bql != null && !TextUtils.isEmpty(c2221761Bql.LIZ)) {
                                strLIZIZ = this.a.LIZJ.LIZ;
                            } else {
                                this.a.getClass();
                                strLIZIZ = WeiboSsoSdk.LIZIZ();
                            }
                            WeiboSsoSdk weiboSsoSdk2 = WeiboSsoSdk.LJ;
                            synchronized (WeiboSsoSdk.class) {
                                if (WeiboSsoSdk.LJ == null) {
                                    WeiboSsoSdk.LJ = new WeiboSsoSdk();
                                }
                                weiboSsoSdk = WeiboSsoSdk.LJ;
                            }
                            weiboSsoSdk.LIZJ(2, strLIZIZ);
                        } catch (Exception unused) {
                        }
                    }
                }
            }));
            ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.1Bqj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    String strLIZIZ;
                    try {
                        Thread.sleep(60000L);
                        WeiboSsoSdk weiboSsoSdk = this.a;
                        if (!weiboSsoSdk.LIZIZ) {
                            return;
                        }
                        C2221761Bql c2221761Bql = weiboSsoSdk.LIZJ;
                        if (c2221761Bql != null && !TextUtils.isEmpty(c2221761Bql.LIZ)) {
                            strLIZIZ = this.a.LIZJ.LIZ;
                        } else {
                            this.a.getClass();
                            strLIZIZ = WeiboSsoSdk.LIZIZ();
                        }
                        this.a.LIZJ(2, strLIZIZ);
                    } catch (Exception unused) {
                    }
                }
            }));
            return;
        }
        throw new Exception("config error");
    }

    public static String LIZIZ() throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(LIZ());
        } catch (Exception unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[fileInputStream.available()];
            fileInputStream.read(bArr);
            String str = new String(bArr);
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            return str;
        } catch (Exception unused3) {
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                    return "";
                } catch (IOException unused4) {
                    return "";
                }
            }
            return "";
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0159, code lost:
    
        if (0 != 0) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r23, java.lang.String r24) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.weibo.ssosdk.WeiboSsoSdk.LIZJ(int, java.lang.String):void");
    }
}

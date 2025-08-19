package com.bytedance.bdp.app.miniapp.krypton;

import android.graphics.Bitmap;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.krypton.KryptonLoaderServiceImpl;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonLoaderService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.jsbridge.JsLoaderBase;
import com.tt.miniapp.jsbridge.JscLoader;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.ALambdaS243S1100000_51;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class KryptonLoaderServiceImpl extends KryptonLoaderService {
    public final BdpAppContext LIZ;
    public final Lazy LIZIZ;
    public final ExecutorService LIZJ;

    public KryptonLoaderServiceImpl(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 89));
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(5);
    }

    public final String truncatePath(String str) {
        if (str != null && str.length() > 200) {
            String strSubstring = str.substring(0, CameraPositionSearchWaitTime.DEFAULT);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }

    public final byte[] decodeDataUrl(String str) {
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "base64,", 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            BdpLogger.w("KryptonLoaderServiceImpl", "data url decode not base64");
            return null;
        }
        try {
            String strSubstring = str.substring(iIndexOf$default + 7);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return Base64.decode(strSubstring, 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.kr.kry2", "decdur", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data url decode throw exception ");
            sb.append(e);
            BdpLogger.w("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            return null;
        }
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final String redirectUrl(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_redirectUrl, null or empty url");
            return "";
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "data:", false, 2, null)) {
            BdpLogger.i("KryptonLoaderServiceImpl", "loader_redirectUrl, data url");
            return str;
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
            String strValueOf = String.valueOf(((JsLoaderBase) this.LIZIZ.getValue()).redirectUrl(str));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loader_redirectUrl, from ");
            sb.append(str);
            sb.append(", to ");
            sb.append(strValueOf);
            BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            return strValueOf;
        }
        BdpLogger.i("KryptonLoaderServiceImpl", "loader_redirectUrl, http or https url");
        return str;
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final byte[] loadUrlSync(String str) {
        boolean z;
        boolean z2;
        JsLoaderBase.AsyncLoadData orThrow;
        byte[] bArr;
        String string;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "data:", false, 2, null)) {
            byte[] bArrDecodeDataUrl = decodeDataUrl(str);
            if (bArrDecodeDataUrl == null) {
                BdpLogger.e("KryptonLoaderServiceImpl", "loader_loadUrlSync data url decode null");
            }
            return bArrDecodeDataUrl;
        }
        if (Regex.find$default(new Regex("^[a-zA-Z]+://"), str, 0, 2, null) != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            try {
                orThrow = ((JscLoader) this.LIZIZ.getValue()).asyncLoadPkgFile(str).getOrThrow();
                bArr = orThrow.data;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.kr.kry2", "loursy", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loader_loadUrlSync asyncLoadPkgFile, exception: ");
                sb.append(e);
                BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
            }
            if (bArr != null) {
                return bArr;
            }
            if (orThrow.file != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loader_loadUrlSync asyncLoadPkgFile return file path: ");
                File file = orThrow.file;
                Intrinsics.checkNotNull(file);
                sb2.append(file.getPath());
                BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2));
                File file2 = orThrow.file;
                Intrinsics.checkNotNull(file2);
                return FilesKt__FileReadWriteKt.readBytes(file2);
            }
            IOException iOException = orThrow.err;
            if (iOException != null) {
                string = iOException.toString();
            } else {
                string = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("loader_loadUrlSync asyncLoadPkgFile, path:");
            sb3.append(str);
            sb3.append(", error:");
            sb3.append(string);
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("loader_loadUrlSync asyncLoadPkgFile url:");
            sb4.append(str);
            sb4.append(" fail");
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb4));
            return null;
        }
        try {
            byte[] bArr2 = ((JscLoader) this.LIZIZ.getValue()).loadPkgFileData(str, true, false).getOrThrow().data;
            if (bArr2 != null) {
                return bArr2;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.kr.kry2", "loursy", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("loader_loadUrlSync loadPkgFileData exception: ");
            sb5.append(e2);
            BdpLogger.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb5));
        }
        BdpLogger.e("KryptonLoaderServiceImpl", "loader_loadUrlSync loadPkgFileData url:" + str + " fail");
        return null;
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final void loadUrlWithDataResolver(final String str, final KryptonLoaderService.DataResolver dataResolver) {
        this.LIZJ.execute(new Runnable() { // from class: X.1Gqq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                KryptonLoaderServiceImpl kryptonLoaderServiceImpl = this.a;
                String str2 = str;
                KryptonLoaderService.DataResolver dataResolver2 = dataResolver;
                kryptonLoaderServiceImpl.getClass();
                if (dataResolver2 == null) {
                    BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithDataResolver resolver null");
                    return;
                }
                if (str2 == null) {
                    BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithDataResolver url empty");
                    dataResolver2.reject("url empty");
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loader_loadUrlWithDataResolver url：");
                sb.append(kryptonLoaderServiceImpl.truncatePath(str2));
                BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
                if (StringsKt__StringsJVMKt.startsWith$default(str2, "data:", false, 2, null)) {
                    byte[] bArrDecodeDataUrl = kryptonLoaderServiceImpl.decodeDataUrl(str2);
                    if (bArrDecodeDataUrl != null) {
                        dataResolver2.resolve(bArrDecodeDataUrl, 0, bArrDecodeDataUrl.length);
                        return;
                    } else {
                        dataResolver2.reject("data url decode null");
                        return;
                    }
                }
                if (!StringsKt__StringsJVMKt.startsWith$default(str2, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str2, "https://", false, 2, null)) {
                    ((JsLoaderBase) kryptonLoaderServiceImpl.LIZIZ.getValue()).asyncLoadPkgFile(str2).map(new ALambdaS243S1100000_51(dataResolver2, str2, 3)).start();
                } else {
                    ((JsLoaderBase) kryptonLoaderServiceImpl.LIZIZ.getValue()).asyncLoadUrl(str2).map(new ALambdaS243S1100000_51(dataResolver2, str2, 2)).start();
                }
            }
        });
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final void loadUrlWithImageResolver(final String str, final KryptonLoaderService.ImageResolver imageResolver) {
        if (imageResolver == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithImageResolver resolver null");
        } else if (str == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithImageResolver url empty");
            imageResolver.reject("url empty");
        } else {
            loadUrlWithDataResolver(str, new KryptonLoaderService.DataResolver() { // from class: X.1GqN
                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public final void reject(String str2) {
                    imageResolver.reject(str2);
                }

                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public final void resolve(byte[] bArr, int i, int i2) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
                    if (bArr != null) {
                        try {
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArr, 0, bArr.length);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.kr.KryptonLoaderServiceImpl$loadUrlWithImageResolver$1", "res5", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("decode data url failed, throw exception ");
                            sb.append(e);
                            KryptonLLog.e("KryptonLoaderServiceImpl", StringBuilderCache.release(sb));
                        }
                    } else {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
                    }
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loader_loadUrlWithImageResolver success, url：");
                        sb2.append(this.LIZ.truncatePath(str));
                        BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb2));
                        imageResolver.resolve(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("load image with empty bitmap, url: ");
                    sb3.append(this.LIZ.truncatePath(str));
                    BdpLogger.i("KryptonLoaderServiceImpl", StringBuilderCache.release(sb3));
                    imageResolver.reject("Empty bitmap !!!");
                }
            });
        }
    }

    @Override // com.lynx.canvas.KryptonLoaderService
    public final void loadUrlWithStreamDelegate(String str, final KryptonLoaderService.StreamDelegate streamDelegate) {
        if (streamDelegate == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithStreamDelegate delegate null");
        } else if (str == null) {
            BdpLogger.w("KryptonLoaderServiceImpl", "loader_loadUrlWithStreamDelegate url empty");
            streamDelegate.onError("url empty");
        } else {
            loadUrlWithDataResolver(str, new KryptonLoaderService.DataResolver() { // from class: X.1GqQ
                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public final void reject(String str2) {
                    streamDelegate.onError(str2);
                }

                @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                public final void resolve(byte[] bArr, int i, int i2) {
                    if (bArr != null) {
                        streamDelegate.onStart(bArr.length);
                        streamDelegate.onData(bArr, 0, bArr.length);
                        streamDelegate.onEnd();
                        return;
                    }
                    streamDelegate.onError("bytes empty");
                }
            });
        }
    }
}

package com.lynx.canvas.loader;

import android.graphics.Bitmap;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonLoaderService;
import com.lynx.canvas.loader.CanvasResourceLoader;
import com.lynx.canvas.loader.CanvasResourceResolver;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

/* loaded from: classes47.dex */
public class CanvasResourceLoader {
    public final WeakReference<KryptonApp> LIZ;

    public final KryptonLoaderService LIZ() {
        KryptonApp kryptonApp = this.LIZ.get();
        if (kryptonApp != null) {
            return (KryptonLoaderService) kryptonApp.LIZIZ(KryptonLoaderService.class);
        }
        return null;
    }

    public CanvasResourceLoader(KryptonApp kryptonApp) {
        this.LIZ = new WeakReference<>(kryptonApp);
    }

    public String redirectUrl(String str) {
        String strRedirectUrl;
        if (str == null) {
            return null;
        }
        KryptonLoaderService kryptonLoaderServiceLIZ = LIZ();
        if (kryptonLoaderServiceLIZ != null && (strRedirectUrl = kryptonLoaderServiceLIZ.redirectUrl(str)) != null) {
            return strRedirectUrl;
        }
        return str;
    }

    public Bitmap loadImageSync(String str) {
        if (str == null) {
            KryptonLLog.e("KryptonCanvasResourceLoader", "url empty");
            return null;
        }
        KryptonLoaderService kryptonLoaderServiceLIZ = LIZ();
        if (kryptonLoaderServiceLIZ == null) {
            KryptonLLog.e("KryptonCanvasResourceLoader", "loaderService not found");
            return null;
        }
        byte[] bArrLoadUrlSync = kryptonLoaderServiceLIZ.loadUrlSync(str);
        if (bArrLoadUrlSync == null) {
            KryptonLLog.e("KryptonCanvasResourceLoader", "loadUrlSync return null");
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrLoadUrlSync, 0, bArrLoadUrlSync.length);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray == null) {
            KryptonLLog.e("KryptonCanvasResourceLoader", "loadImageSync failed, bitmap = null ");
            return null;
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
    }

    public Bitmap decodeDataURLSync(String str) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        if (str.startsWith("data:") && str.indexOf("base64,") != -1) {
            try {
                byte[] bArrDecode = Base64.decode(str.substring(str.indexOf("base64,") + 7), 0);
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bArrDecode, 0, bArrDecode.length);
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("decode data url failed, throw exception ");
                sb.append(e);
                KryptonLLog.e("KryptonCanvasResourceLoader", StringBuilderCache.release(sb));
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = null;
            }
            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray == null) {
                KryptonLLog.e("KryptonCanvasResourceLoader", "decode data url failed, bitmap = null ");
                return null;
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray;
        }
        KryptonLLog.e("KryptonCanvasResourceLoader", "decode DataURL failed, not data url");
        return null;
    }

    public void loadImage(String str, long j) {
        final CanvasResourceResolver canvasResourceResolver = new CanvasResourceResolver(j);
        if (str == null) {
            LIZIZ("url empty", canvasResourceResolver, false);
            return;
        }
        KryptonLoaderService kryptonLoaderServiceLIZ = LIZ();
        if (kryptonLoaderServiceLIZ == null) {
            LIZIZ("loaderService not found", canvasResourceResolver, false);
        } else {
            kryptonLoaderServiceLIZ.loadUrlWithImageResolver(str, new KryptonLoaderService.ImageResolver() { // from class: X.1GHj
                @Override // com.lynx.canvas.KryptonLoaderService.ImageResolver
                public final void resolve(Bitmap bitmap) {
                    canvasResourceResolver.LIZIZ(bitmap);
                }

                @Override // com.lynx.canvas.KryptonLoaderService.ImageResolver
                public final void reject(String str2) {
                    CanvasResourceLoader canvasResourceLoader = this.LIZIZ;
                    CanvasResourceResolver canvasResourceResolver2 = canvasResourceResolver;
                    canvasResourceLoader.getClass();
                    CanvasResourceLoader.LIZIZ(str2, canvasResourceResolver2, false);
                }
            });
        }
    }

    public static void LIZIZ(String str, CanvasResourceResolver canvasResourceResolver, boolean z) {
        KryptonLLog.e("KryptonCanvasResourceLoader", str);
        if (z) {
            canvasResourceResolver.LJ(str, false);
        } else {
            canvasResourceResolver.LIZ(str);
        }
    }

    public void loadAssets(String str, long j, final boolean z) {
        final CanvasResourceResolver canvasResourceResolver = new CanvasResourceResolver(j);
        if (str == null) {
            KryptonLLog.e("KryptonCanvasResourceLoader", "Url is required!");
            LIZIZ("url empty", canvasResourceResolver, z);
            return;
        }
        KryptonLoaderService kryptonLoaderServiceLIZ = LIZ();
        if (kryptonLoaderServiceLIZ == null) {
            KryptonLLog.e("KryptonCanvasResourceLoader", "Loader service not founded!");
            LIZIZ("loaderService not found", canvasResourceResolver, z);
            return;
        }
        if (z) {
            try {
                KryptonLLog.i("KryptonCanvasResourceLoader", "Load stream assets.");
                kryptonLoaderServiceLIZ.loadUrlWithStreamDelegate(str, new KryptonLoaderService.StreamDelegate() { // from class: X.1GHk
                    @Override // com.lynx.canvas.KryptonLoaderService.StreamDelegate
                    public final void onEnd() {
                        canvasResourceResolver.LJ(null, true);
                    }

                    @Override // com.lynx.canvas.KryptonLoaderService.StreamDelegate
                    public final void onError(String str2) {
                        canvasResourceResolver.LJ(str2, false);
                    }

                    @Override // com.lynx.canvas.KryptonLoaderService.StreamDelegate
                    public final void onStart(int i) {
                        canvasResourceResolver.LJFF(i);
                    }

                    @Override // com.lynx.canvas.KryptonLoaderService.StreamDelegate
                    public final void onData(byte[] bArr, int i, int i2) {
                        canvasResourceResolver.LIZLLL(i, i2, bArr);
                    }
                });
                return;
            } catch (UnsupportedOperationException unused) {
                KryptonLLog.i("KryptonCanvasResourceLoader", "do not support stream load");
            }
        }
        kryptonLoaderServiceLIZ.loadUrlWithDataResolver(str, new KryptonLoaderService.DataResolver() { // from class: X.1GHi
            @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
            public final void reject(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Resolver reject with current status: ");
                sb.append(canvasResourceResolver.LIZ.toString());
                KryptonLLog.i("KryptonCanvasResourceLoader", StringBuilderCache.release(sb));
                CanvasResourceLoader canvasResourceLoader = this.LIZJ;
                CanvasResourceResolver canvasResourceResolver2 = canvasResourceResolver;
                boolean z2 = z;
                canvasResourceLoader.getClass();
                CanvasResourceLoader.LIZIZ(str2, canvasResourceResolver2, z2);
            }

            @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
            public final void resolve(byte[] bArr, int i, int i2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Resolver resolve with current status: ");
                sb.append(canvasResourceResolver.LIZ.toString());
                KryptonLLog.i("KryptonCanvasResourceLoader", StringBuilderCache.release(sb));
                if (z) {
                    canvasResourceResolver.LJFF(i2);
                    canvasResourceResolver.LIZLLL(i, i2, bArr);
                    canvasResourceResolver.LJ(null, true);
                    return;
                }
                canvasResourceResolver.LIZJ(bArr, i, i2);
            }
        });
    }

    public byte[] encodeBitmap(ByteBuffer byteBuffer, int i, int i2, int i3, float f) {
        Bitmap.CompressFormat compressFormat;
        if (i == 0) {
            compressFormat = Bitmap.CompressFormat.PNG;
        } else {
            if (i == 1) {
                compressFormat = Bitmap.CompressFormat.JPEG;
            }
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(((i2 * i3) / 4) + 256);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(compressFormat, Math.round(f * 100.0f), byteArrayOutputStream)) {
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }
}

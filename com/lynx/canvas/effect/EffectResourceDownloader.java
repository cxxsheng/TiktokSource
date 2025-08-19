package com.lynx.canvas.effect;

import X.C2317391Fgc;
import X.C2317461Fgj;
import X.C2317481Fgl;
import X.C2317541Fgr;
import X.InterfaceC2317591Fgw;
import X.InterfaceC2317671Fh4;
import android.content.Context;
import android.content.res.AssetManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonEffectConfigService;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonLoaderService;
import com.lynx.canvas.effect.EffectResourceDownloader;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportResourceFinder;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.xiaomi.push.BuildConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes47.dex */
public class EffectResourceDownloader extends C2317391Fgc {
    public static volatile EffectResourceDownloader LJIIJJI;

    public static native void nativeBundleDownloadCallBackWithResult(long j, String str, String str2);

    public static native String nativeGetEffectSDKVersion();

    public static native void nativeModelDownloadCallBackWithResult(long j, boolean z, int i, String str);

    public static native void nativeStickerDownloadCallBack(long j, int i, int i2, String str);

    public static native void nativeStickerDownloadWithProgressCallBack(long j, long j2, boolean z, float f, int i, String str, String str2);

    public EffectResourceDownloader() {
        super(new InterfaceC2317591Fgw() { // from class: X.1Fgq
            @Override // X.InterfaceC2317591Fgw
            public final String getEffectSDKVersion() {
                return EffectResourceDownloader.nativeGetEffectSDKVersion();
            }

            @Override // X.InterfaceC2317591Fgw
            public final void LIZLLL(long j, String str, String str2) {
                EffectResourceDownloader.nativeBundleDownloadCallBackWithResult(j, str, str2);
            }

            @Override // X.InterfaceC2317591Fgw
            public final void LIZIZ(int i, long j, String str, boolean z) {
                EffectResourceDownloader.nativeModelDownloadCallBackWithResult(j, z, i, str);
            }

            @Override // X.InterfaceC2317591Fgw
            public final void LIZJ(int i, int i2, long j, String str) {
                EffectResourceDownloader.nativeStickerDownloadCallBack(j, i, i2, str);
            }

            @Override // X.InterfaceC2317591Fgw
            public final void LIZ(long j, long j2, boolean z, float f, int i, String str, String str2) {
                EffectResourceDownloader.nativeStickerDownloadWithProgressCallBack(j, j2, z, f, i, str, str2);
            }
        });
    }

    public static EffectResourceDownloader LJ() {
        if (LJIIJJI == null) {
            synchronized (EffectResourceDownloader.class) {
                if (LJIIJJI == null) {
                    LJIIJJI = new EffectResourceDownloader();
                }
            }
        }
        return LJIIJJI;
    }

    public static Object getAssetsManager() {
        Context contextLIZIZ = C2317391Fgc.LIZIZ();
        if (contextLIZIZ == null) {
            KryptonLLog.e("EffectDownloader", "Context must not be null");
            return null;
        }
        return contextLIZIZ.getAssets();
    }

    public static String getCacheDir() {
        Context contextLIZIZ = C2317391Fgc.LIZIZ();
        if (contextLIZIZ == null) {
            KryptonLLog.e("EffectDownloader", "Context must not be null");
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(contextLIZIZ).getAbsolutePath();
    }

    public static void setCanvasApp(KryptonApp kryptonApp) {
        LJ().LIZ(kryptonApp);
    }

    public static String[] listAsset(String str) {
        Context contextLIZIZ = C2317391Fgc.LIZIZ();
        if (contextLIZIZ == null) {
            KryptonLLog.e("EffectDownloader", "Context must not be null");
            return null;
        }
        try {
            return contextLIZIZ.getAssets().list(str);
        } catch (IOException unused) {
            return null;
        }
    }

    public static void downloadBundles(final long j) throws Throwable {
        final EffectResourceDownloader effectResourceDownloaderLJ = LJ();
        KryptonEffectConfigService kryptonEffectConfigService = effectResourceDownloaderLJ.LJ;
        if (kryptonEffectConfigService == null) {
            KryptonLLog.e("EffectDownloaderHelper", "mEffectConfigService must not be null");
            effectResourceDownloaderLJ.LIZ.LIZLLL(j, null, "mEffectConfigService must not be null");
            return;
        }
        final String strEffectResourcePath = kryptonEffectConfigService.effectResourcePath();
        try {
            Context contextLIZIZ = C2317391Fgc.LIZIZ();
            if (contextLIZIZ == null) {
                KryptonLLog.e("EffectDownloaderHelper", "context must not be null");
                effectResourceDownloaderLJ.LIZ.LIZLLL(j, null, "context must not be null");
                return;
            }
            final String string = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZIZ.getApplicationContext()), "effect").toString();
            final File file = new File(string, "EffectFaceResource.bundle");
            if (file.exists()) {
                KryptonLLog.i("EffectDownloaderHelper", "file exits, skip download & unzip");
                effectResourceDownloaderLJ.LIZ.LIZLLL(j, file.getPath(), null);
                return;
            }
            File file2 = new File(string, "EffectFaceResource.zip");
            if (file2.exists()) {
                KryptonLLog.i("EffectDownloaderHelper", "file exits, skip download");
                C2317391Fgc.LIZLLL(file2.getPath(), new InterfaceC2317671Fh4(effectResourceDownloaderLJ) { // from class: X.1Fgg
                    public final /* synthetic */ C2317391Fgc LIZJ;

                    @Override // X.InterfaceC2317671Fh4
                    public final void onFinish() {
                        KryptonLLog.i("EffectDownloaderHelper", "unzip file finished");
                        this.LIZJ.LIZ.LIZLLL(j, file.getPath(), null);
                    }

                    @Override // X.InterfaceC2317671Fh4
                    public final void onFailed(String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("unzip file failed ");
                        sb.append(str);
                        KryptonLLog.i("EffectDownloaderHelper", StringBuilderCache.release(sb));
                        this.LIZJ.LIZ.LIZLLL(j, null, str);
                    }

                    {
                        this.LIZJ = effectResourceDownloaderLJ;
                    }
                });
            } else {
                final C2317541Fgr c2317541Fgr = new C2317541Fgr(effectResourceDownloaderLJ, j, file2, file);
                final long jCurrentTimeMillis = System.currentTimeMillis();
                effectResourceDownloaderLJ.LJFF.loadUrlWithDataResolver(strEffectResourcePath, new KryptonLoaderService.DataResolver() { // from class: X.1Fge
                    @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                    public final void reject(String str) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestResource error ");
                        sb.append(str);
                        KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb));
                        InterfaceC2317671Fh4 interfaceC2317671Fh4 = c2317541Fgr;
                        if (interfaceC2317671Fh4 != null) {
                            interfaceC2317671Fh4.onFailed(str);
                        }
                    }

                    @Override // com.lynx.canvas.KryptonLoaderService.DataResolver
                    public final void resolve(byte[] bArr, int i, int i2) throws Throwable {
                        FileOutputStream fileOutputStream;
                        FileOutputStream fileOutputStream2 = null;
                        try {
                            try {
                                try {
                                    String str = string;
                                    String str2 = strEffectResourcePath;
                                    fileOutputStream = new FileOutputStream(new File(str, str2.substring(str2.lastIndexOf("/") + 1)));
                                } catch (Throwable th) {
                                    th = th;
                                    if (0 != 0) {
                                    }
                                    throw th;
                                }
                            } catch (FileNotFoundException e) {
                                e = e;
                            } catch (IOException e2) {
                                e = e2;
                            }
                            try {
                                fileOutputStream.write(bArr, i, i2);
                                fileOutputStream.flush();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("download success cost=");
                                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                KryptonLLog.i("EffectDownloaderHelper", StringBuilderCache.release(sb));
                                InterfaceC2317671Fh4 interfaceC2317671Fh4 = c2317541Fgr;
                                if (interfaceC2317671Fh4 != null) {
                                    interfaceC2317671Fh4.onFinish();
                                }
                                fileOutputStream.close();
                            } catch (FileNotFoundException e3) {
                                e = e3;
                                fileOutputStream2 = fileOutputStream;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("download failed");
                                sb2.append(e);
                                KryptonLLog.i("EffectDownloaderHelper", StringBuilderCache.release(sb2));
                                InterfaceC2317671Fh4 interfaceC2317671Fh42 = c2317541Fgr;
                                if (interfaceC2317671Fh42 != null) {
                                    interfaceC2317671Fh42.onFailed(e.toString());
                                }
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                            } catch (IOException e4) {
                                e = e4;
                                fileOutputStream2 = fileOutputStream;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("download failed");
                                sb3.append(e);
                                KryptonLLog.i("EffectDownloaderHelper", StringBuilderCache.release(sb3));
                                InterfaceC2317671Fh4 interfaceC2317671Fh43 = c2317541Fgr;
                                if (interfaceC2317671Fh43 != null) {
                                    interfaceC2317671Fh43.onFailed(e.toString());
                                }
                                if (fileOutputStream2 != null) {
                                    fileOutputStream2.close();
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileOutputStream2 = fileOutputStream;
                                try {
                                    fileOutputStream2.close();
                                    throw th;
                                } catch (IOException e5) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("io stream close throw exception ");
                                    sb4.append(e5.toString());
                                    KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb4));
                                    throw th;
                                }
                            }
                        } catch (IOException e6) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("io stream close throw exception ");
                            sb5.append(e6.toString());
                            KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb5));
                        }
                    }
                });
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download bundles failed ");
            sb.append(e);
            KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb));
            effectResourceDownloaderLJ.LIZ.LIZLLL(j, null, e.toString());
        }
    }

    public static void onEffectHandlerRelease(long j) {
        EffectResourceDownloader effectResourceDownloaderLJ = LJ();
        effectResourceDownloaderLJ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        Object obj = effectResourceDownloaderLJ.LJI.get(strRelease);
        if (obj != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.AssetResourceFinder").getDeclaredMethod(BuildConfig.BUILD_TYPE, new Class[0]), obj, new Object[]{Long.valueOf(j)});
            } catch (ClassNotFoundException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (IllegalAccessException e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (NoSuchMethodException e3) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            } catch (InvocationTargetException e4) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
            effectResourceDownloaderLJ.LJI.remove(strRelease);
        }
        if (effectResourceDownloaderLJ.LJII.get(strRelease).longValue() != 0) {
            DownloadableModelSupportResourceFinder resourceFinder = effectResourceDownloaderLJ.LIZJ.getResourceFinder();
            try {
                if (effectResourceDownloaderLJ.LJIIIZ == null) {
                    effectResourceDownloaderLJ.LJIIIZ = DownloadableModelSupportResourceFinder.class.getDeclaredMethod(BuildConfig.BUILD_TYPE, new Class[0]);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(effectResourceDownloaderLJ.LJIIIZ, resourceFinder, new Object[]{Long.valueOf(j)});
            } catch (IllegalAccessException e5) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("illegal access ");
                sb2.append(e5);
                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb2));
            } catch (NoSuchMethodException e6) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("method not found ");
                sb3.append(e6);
                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb3));
            } catch (InvocationTargetException e7) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("invocation failed ");
                sb4.append(e7);
                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb4));
            }
        }
    }

    public static long getResourceFinder(long j) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Method declaredMethod;
        Long lValueOf;
        EffectResourceDownloader effectResourceDownloaderLJ = LJ();
        DownloadableModelSupportResourceFinder resourceFinder = effectResourceDownloaderLJ.LIZJ.getResourceFinder();
        long jLongValue = 0;
        if (resourceFinder == null) {
            return 0L;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        Long l = effectResourceDownloaderLJ.LJII.get(strRelease);
        if (l != null) {
            return l.longValue();
        }
        try {
            declaredMethod = DownloadableModelSupportResourceFinder.class.getDeclaredMethod("getNativeResourceFinder", new Class[0]);
        } catch (NoSuchMethodException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("method not found ");
            sb2.append(e);
            KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb2));
            declaredMethod = null;
        }
        if (declaredMethod != null) {
            Context contextLIZIZ = C2317391Fgc.LIZIZ();
            if (contextLIZIZ == null) {
                KryptonLLog.e("EffectDownloaderHelper", "Context must not be null");
            } else {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bef.effectsdk.AssetResourceFinder");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("createNativeResourceFinder", Long.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(AssetManager.class, String.class).newInstance(contextLIZIZ.getAssets(), ""), new Object[]{Long.valueOf(j)});
                } catch (ClassNotFoundException e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                } catch (IllegalAccessException e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                } catch (InstantiationException e4) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                } catch (NoSuchMethodException e5) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                } catch (InvocationTargetException e6) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                }
                try {
                    jLongValue = ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, resourceFinder, new Object[0])).longValue();
                } catch (IllegalAccessException e7) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                } catch (IllegalArgumentException e8) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e8);
                } catch (InvocationTargetException e9) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
                }
            }
            lValueOf = Long.valueOf(jLongValue);
        } else {
            try {
                if (effectResourceDownloaderLJ.LJIIIIZZ == null) {
                    effectResourceDownloaderLJ.LJIIIIZZ = DownloadableModelSupportResourceFinder.class.getDeclaredMethod("createNativeResourceFinder", Long.TYPE);
                }
                jLongValue = ((Long) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(effectResourceDownloaderLJ.LJIIIIZZ, resourceFinder, new Object[]{Long.valueOf(j)})).longValue();
            } catch (IllegalAccessException e10) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("illegal access ");
                sb3.append(e10);
                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb3));
            } catch (NoSuchMethodException e11) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("method not found ");
                sb4.append(e11);
                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb4));
            } catch (InvocationTargetException e12) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("invocation failed ");
                sb5.append(e12);
                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb5));
            }
            lValueOf = Long.valueOf(jLongValue);
        }
        if (lValueOf != null) {
            effectResourceDownloaderLJ.LJII.put(strRelease, lValueOf);
        }
        return lValueOf.longValue();
    }

    public static void downloadModels(String[] strArr, long j) {
        LJ().LIZJ(j, "", strArr);
    }

    public static void downloadSticker(String str, long j) {
        EffectResourceDownloader effectResourceDownloaderLJ = LJ();
        effectResourceDownloaderLJ.LIZIZ.fetchEffect(str, new C2317461Fgj(effectResourceDownloaderLJ, j, str));
    }

    public static void downloadModelsWithName(String[] strArr, String str, long j) {
        LJ().LIZJ(j, str, strArr);
    }

    public static void downloadStickerWithProgress(String str, long j, long j2) {
        EffectResourceDownloader effectResourceDownloaderLJ = LJ();
        effectResourceDownloaderLJ.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        effectResourceDownloaderLJ.LIZIZ.fetchEffectList((List<String>) arrayList, false, (IFetchEffectListListener) new C2317481Fgl(effectResourceDownloaderLJ, str, j, j2));
    }
}

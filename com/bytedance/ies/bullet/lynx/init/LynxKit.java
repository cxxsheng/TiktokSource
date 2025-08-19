package com.bytedance.ies.bullet.lynx.init;

import X.C1532710psY;
import X.C1561160qcR;
import android.app.Application;
import android.graphics.Typeface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.bullet.lynx.init.LynxKit;
import com.bytedance.ies.bullet.lynx.init.LynxKitBase;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.lynx.tasm.loader.LynxFontFaceLoader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LynxKit {
    public static boolean LIZIZ;
    public static IServiceToken LIZLLL;
    public static final LynxKit INSTANCE = new LynxKit();
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final Typeface LIZJ = Typeface.DEFAULT;

    public static void LIZ() {
        final boolean enableLynxFontCache;
        BulletSettings bulletSettingsProvideBulletSettings;
        IServiceToken iServiceToken = LIZLLL;
        if (iServiceToken == null) {
            Intrinsics.throwUninitializedPropertyAccessException("token");
            iServiceToken = null;
        }
        ISettingService iSettingService = (ISettingService) iServiceToken.getService(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
            enableLynxFontCache = bulletSettingsProvideBulletSettings.getEnableLynxFontCache();
        } else {
            enableLynxFontCache = true;
        }
        LynxFontFaceLoader.setLoader(new LynxKit$setFontLoader$1(enableLynxFontCache));
        TypefaceCache.addLazyProvider(new TypefaceCache.LazyProvider() { // from class: X.0pmE
            @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
            public final Typeface getTypeface(String str, int i) {
                boolean z;
                Typeface typefaceFromAssets;
                boolean z2 = true;
                if (enableLynxFontCache) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append('_');
                    sb.append(i);
                    String strRelease = StringBuilderCache.release(sb);
                    if (!C1528780pmD.LIZ(strRelease)) {
                        LynxKitBase lynxKitBase = LynxKitBase.INSTANCE;
                        lynxKitBase.getClass();
                        if (LynxKitBase.LIZ != null) {
                            typefaceFromAssets = TypefaceCache.getTypefaceFromAssets(lynxKitBase.getContext().getAssets(), str, i, "font/");
                        } else {
                            typefaceFromAssets = null;
                        }
                        BulletLogger bulletLogger = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("get typeface from assets, key=");
                        sb2.append(strRelease);
                        sb2.append(", typeface is null = ");
                        if (typefaceFromAssets != null) {
                            z2 = false;
                        }
                        sb2.append(z2);
                        bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XLynxKit");
                        if (typefaceFromAssets == null) {
                            typefaceFromAssets = LynxKit.LIZJ;
                        }
                        Intrinsics.checkNotNullExpressionValue(typefaceFromAssets, "typeface ?: emptyTypeface");
                        C1528780pmD.LIZJ(typefaceFromAssets, strRelease);
                    }
                    BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("return typeface with cache, key=");
                    sb3.append(strRelease);
                    sb3.append(", typeface is null = ");
                    Typeface typefaceLIZIZ = C1528780pmD.LIZIZ(strRelease);
                    Typeface typeface = LynxKit.LIZJ;
                    sb3.append(Intrinsics.areEqual(typefaceLIZIZ, typeface));
                    bulletLogger2.printLog(StringBuilderCache.release(sb3), LogLevel.I, "XLynxKit");
                    if (Intrinsics.areEqual(C1528780pmD.LIZIZ(strRelease), typeface)) {
                        return null;
                    }
                    return C1528780pmD.LIZIZ(strRelease);
                }
                LynxKitBase lynxKitBase2 = LynxKitBase.INSTANCE;
                lynxKitBase2.getClass();
                if (LynxKitBase.LIZ != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Typeface typefaceFromAssets2 = TypefaceCache.getTypefaceFromAssets(lynxKitBase2.getContext().getAssets(), str, i, "font/");
                    BulletLogger bulletLogger3 = BulletLogger.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("return typeface without cache,  fontFamilyName=");
                    sb4.append(str);
                    sb4.append(", typeface is null = ");
                    if (typefaceFromAssets2 != null) {
                        z2 = false;
                    }
                    sb4.append(z2);
                    bulletLogger3.printLog(StringBuilderCache.release(sb4), LogLevel.I, "XLynxKit");
                    return typefaceFromAssets2;
                }
                BulletLogger bulletLogger4 = BulletLogger.INSTANCE;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("return typeface without cache,  fontFamilyName=");
                sb5.append(str);
                sb5.append(", LynxKitBase.isContextInitialized() = false");
                bulletLogger4.printLog(StringBuilderCache.release(sb5), LogLevel.I, "XLynxKit");
                return null;
            }
        });
    }

    public final void init(LynxConfig lynxConfig, IServiceToken token, boolean z) {
        Intrinsics.checkNotNullParameter(lynxConfig, "lynxConfig");
        Intrinsics.checkNotNullParameter(token, "token");
        if (!z && LIZIZ && !LIZ.compareAndSet(false, true)) {
            BulletLogger.INSTANCE.printLog("LynxKit has init", LogLevel.I, "XLynxKit");
            return;
        }
        LIZLLL = token;
        try {
            LIZ();
            C1532710psY.LIZ.getClass();
            C1532710psY.LIZ(lynxConfig, token);
            if (LynxEnv.inst().isNativeLibraryLoaded()) {
                LIZIZ = true;
                Application context = LynxKitBase.INSTANCE.getContext();
                boolean zIsDebug = token.getServiceContext().isDebug();
                lynxConfig.LIZ.getClass();
                C1561160qcR.LIZ(context, zIsDebug);
                Npth.addAttachUserData(new AttachUserData() { // from class: X.0ofm
                    @Override // com.bytedance.crash.AttachUserData
                    public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                        HashMap map = new HashMap();
                        String lastUrl = LynxEnv.inst().getLastUrl();
                        if (lastUrl == null) {
                            lastUrl = "no lynx url";
                        }
                        map.put("last_lynx_url", lastUrl);
                        String lynxVersion = LynxEnv.inst().getLynxVersion();
                        Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
                        map.put("lynx_sdk_version", lynxVersion);
                        return map;
                    }
                }, CrashType.ALL);
                return;
            }
            LIZ.set(false);
            throw new RuntimeException("Lynx so Init Failed");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.ini.lyn129", "in", "java/lang/Throwable", ProfileManager.VERSION);
            LIZ.set(false);
            BulletLogger.INSTANCE.printReject(th, "LynxKit Init Failed", "XLynxKit");
        }
    }
}

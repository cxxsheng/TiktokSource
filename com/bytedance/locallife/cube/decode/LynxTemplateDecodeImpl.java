package com.bytedance.locallife.cube.decode;

import X.C1504030p8I;
import X.C1533790puI;
import X.C1533820puL;
import X.C1533910puU;
import X.C1533980pub;
import X.C1GFA;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.locallife.cube.api.model.DecodeInfo;
import com.bytedance.locallife.cube.api.model.DecodeRecord;
import com.bytedance.locallife.cube.api.model.GeckoInfo;
import com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateBundleOption;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class LynxTemplateDecodeImpl {
    public static final LynxTemplateDecodeImpl INSTANCE = new LynxTemplateDecodeImpl();

    public final void clearAllTemplateBundles() {
        LruCache<GeckoInfo, DecodeInfo> lruCache = C1533790puI.LIZ;
        C1533790puI.LIZ.evictAll();
        C1533790puI.LIZIZ.evictAll();
    }

    private final TemplateBundleOption transOptions(TemplateBundleBuildOptions templateBundleBuildOptions) {
        TemplateBundleOption.Builder builder = new TemplateBundleOption.Builder();
        builder.setContextPoolSize(templateBundleBuildOptions.getLepusNGVMPoolSize());
        builder.setEnableContextAutoRefill(templateBundleBuildOptions.getEnableAutoFill());
        return builder.build();
    }

    private final boolean enableOnlyDoCodeCache(String str) {
        boolean zBooleanValue = false;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        try {
            Boolean boolLIZJ = C1504030p8I.LIZJ(Uri.parse(str).getQueryParameter("only_do_code_cache"));
            if (boolLIZJ != null) {
                zBooleanValue = boolLIZJ.booleanValue();
                return zBooleanValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.dec4.lyn21", "enaonldocodca", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zBooleanValue;
    }

    private final String parsePrefix(String str) {
        String strValueOf = null;
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("prefix");
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(queryParameter)) {
                strValueOf = String.valueOf(queryParameter);
                return strValueOf;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.dec4.lyn21", "papre12", "java/lang/Exception", ProfileManager.VERSION);
        }
        return strValueOf;
    }

    public final DecodeInfo getTemplateBundleByUrl(String str, String str2) {
        return C1533790puI.LIZ(str, str2);
    }

    private final TemplateBundle generateTemplateBundle(TemplateBundleBuildOptions templateBundleBuildOptions, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (templateBundleBuildOptions == null) {
            return TemplateBundle.fromTemplate(bArr);
        }
        return TemplateBundle.fromTemplate(bArr, transOptions(templateBundleBuildOptions));
    }

    private final void doCodeCacheAction(TemplateBundle templateBundle, String str, boolean z) {
        if (!z) {
            C1GFA.LIZ.getClass();
            str = C1GFA.LIZJ(str);
        }
        templateBundle.postJsCacheGenerationTask(str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.lynx.tasm.TemplateBundle readOrCreateTemplateBundle(com.bytedance.forest.model.Response r3, com.bytedance.locallife.cube.api.model.GeckoInfo r4, X.C1533820puL r5, com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions r6) {
        /*
            r2 = this;
            r0 = 0
            if (r5 == 0) goto L25
            android.util.LruCache<com.bytedance.locallife.cube.api.model.GeckoInfo, com.bytedance.locallife.cube.api.model.DecodeInfo> r0 = X.C1533790puI.LIZ
            java.lang.String r1 = r5.LIZIZ
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            android.util.LruCache<java.lang.String, com.bytedance.locallife.cube.api.model.DecodeInfo> r0 = X.C1533790puI.LIZIZ
            java.lang.Object r0 = r0.get(r1)
            com.bytedance.locallife.cube.api.model.DecodeInfo r0 = (com.bytedance.locallife.cube.api.model.DecodeInfo) r0
            if (r0 == 0) goto L1c
            com.lynx.tasm.TemplateBundle r0 = r0.getBundle()
        L1a:
            if (r0 != 0) goto L24
        L1c:
            byte[] r0 = r3.provideBytes()
            com.lynx.tasm.TemplateBundle r0 = r2.generateTemplateBundle(r6, r0)
        L24:
            return r0
        L25:
            if (r4 != 0) goto L28
            return r0
        L28:
            android.util.LruCache<com.bytedance.locallife.cube.api.model.GeckoInfo, com.bytedance.locallife.cube.api.model.DecodeInfo> r0 = X.C1533790puI.LIZ
            android.util.LruCache<com.bytedance.locallife.cube.api.model.GeckoInfo, com.bytedance.locallife.cube.api.model.DecodeInfo> r0 = X.C1533790puI.LIZ
            java.lang.Object r0 = r0.get(r4)
            com.bytedance.locallife.cube.api.model.DecodeInfo r0 = (com.bytedance.locallife.cube.api.model.DecodeInfo) r0
            if (r0 == 0) goto L1c
            com.lynx.tasm.TemplateBundle r0 = r0.getBundle()
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl.readOrCreateTemplateBundle(com.bytedance.forest.model.Response, com.bytedance.locallife.cube.api.model.GeckoInfo, X.0puL, com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions):com.lynx.tasm.TemplateBundle");
    }

    private final boolean isLatestVersionInCache(C1533820puL c1533820puL, String str, String str2, long j) {
        DecodeInfo decodeInfo;
        if (c1533820puL != null) {
            LruCache<GeckoInfo, DecodeInfo> lruCache = C1533790puI.LIZ;
            String url = c1533820puL.LIZIZ;
            Intrinsics.checkNotNullParameter(url, "url");
            DecodeInfo decodeInfo2 = C1533790puI.LIZIZ.get(url);
            if (decodeInfo2 == null || decodeInfo2.getVersion() != j) {
                return false;
            }
        } else {
            LruCache<GeckoInfo, DecodeInfo> lruCache2 = C1533790puI.LIZ;
            if (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || (decodeInfo = C1533790puI.LIZ.get(new GeckoInfo(str, str2))) == null || decodeInfo.getVersion() != j) {
                return false;
            }
        }
        return true;
    }

    private final void reportDecodeFail(C1533820puL c1533820puL, GeckoInfo geckoInfo, long j, String str) {
        String str2;
        C1533980pub.LIZLLL().LIZLLL();
        C1533910puU c1533910puU = C1533910puU.LIZ;
        if (c1533820puL != null) {
            str2 = "life_lynx_dc_predecode_fail";
        } else {
            str2 = "life_lynx_predecode_fail";
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("channel", geckoInfo.getChannel()), TuplesKt.to("bundle", geckoInfo.getBundle()), TuplesKt.to("version", String.valueOf(j)), TuplesKt.to("errorMsg", str));
        if (c1533820puL != null) {
            mapMutableMapOf.put("dynamicComponentUrl", c1533820puL.LIZIZ);
            mapMutableMapOf.put(Scene.SCENE_SERVICE, c1533820puL.LIZ);
        }
        c1533910puU.LIZ(str2, mapMutableMapOf);
    }

    private final void doCodeCache(String str, String str2, boolean z, String str3, C1533820puL c1533820puL) {
        DecodeInfo decodeInfo;
        Object objCreateFailure;
        boolean z2;
        String str4 = str3;
        if (!z) {
            return;
        }
        GeckoInfo geckoInfo = new GeckoInfo(str, str2);
        if (c1533820puL != null) {
            LruCache<GeckoInfo, DecodeInfo> lruCache = C1533790puI.LIZ;
            String url = c1533820puL.LIZIZ;
            Intrinsics.checkNotNullParameter(url, "url");
            decodeInfo = C1533790puI.LIZIZ.get(url);
        } else {
            LruCache<GeckoInfo, DecodeInfo> lruCache2 = C1533790puI.LIZ;
            decodeInfo = C1533790puI.LIZ.get(geckoInfo);
        }
        if (decodeInfo == null || decodeInfo.getCodeCached()) {
            return;
        }
        try {
            LynxTemplateDecodeImpl lynxTemplateDecodeImpl = INSTANCE;
            lynxTemplateDecodeImpl.updateDecodeInfo(geckoInfo, decodeInfo.getVersion(), decodeInfo.getBundle(), true, c1533820puL);
            TemplateBundle bundle = decodeInfo.getBundle();
            if (c1533820puL != null) {
                String str5 = c1533820puL.LIZIZ;
                if (str5 != null) {
                    str4 = str5;
                }
                z2 = true;
            } else {
                z2 = false;
            }
            lynxTemplateDecodeImpl.doCodeCacheAction(bundle, str4, z2);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.dec4.lyn21", "doCodeCache", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LynxTemplateDecodeImpl lynxTemplateDecodeImpl2 = INSTANCE;
            long version = decodeInfo.getVersion();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            lynxTemplateDecodeImpl2.reportDecodeFail(c1533820puL, geckoInfo, version, StringBuilderCache.release(sb));
        }
    }

    private final void updateDecodeInfo(GeckoInfo geckoInfo, long j, TemplateBundle templateBundle, boolean z, C1533820puL c1533820puL) {
        DecodeInfo decodeInfo = new DecodeInfo(j, templateBundle, z);
        if (c1533820puL != null) {
            LruCache<GeckoInfo, DecodeInfo> lruCache = C1533790puI.LIZ;
            String url = c1533820puL.LIZIZ;
            Intrinsics.checkNotNullParameter(url, "url");
            if (decodeInfo.getBundle().isValid()) {
                C1533790puI.LIZIZ.put(url, decodeInfo);
                ConcurrentHashMap<String, DecodeRecord> concurrentHashMap = C1533790puI.LIZLLL;
                DecodeRecord decodeRecord = concurrentHashMap.get(url);
                if (decodeRecord != null && decodeRecord.getVersion() == decodeInfo.getVersion()) {
                    if (!decodeRecord.getCodeCached() && decodeInfo.getCodeCached()) {
                        concurrentHashMap.put(url, new DecodeRecord(decodeInfo.getVersion(), true));
                        return;
                    }
                    return;
                }
                concurrentHashMap.put(url, new DecodeRecord(decodeInfo.getVersion(), decodeInfo.getCodeCached()));
                return;
            }
            return;
        }
        LruCache<GeckoInfo, DecodeInfo> lruCache2 = C1533790puI.LIZ;
        Intrinsics.checkNotNullParameter(geckoInfo, "geckoInfo");
        if (!decodeInfo.getBundle().isValid()) {
            return;
        }
        C1533790puI.LIZ.put(geckoInfo, decodeInfo);
        ConcurrentHashMap<GeckoInfo, DecodeRecord> concurrentHashMap2 = C1533790puI.LIZJ;
        DecodeRecord decodeRecord2 = concurrentHashMap2.get(geckoInfo);
        if (decodeRecord2 != null && decodeRecord2.getVersion() == decodeInfo.getVersion()) {
            if (decodeRecord2.getCodeCached() || !decodeInfo.getCodeCached()) {
                return;
            }
            concurrentHashMap2.put(geckoInfo, new DecodeRecord(decodeInfo.getVersion(), decodeInfo.getCodeCached()));
            return;
        }
        concurrentHashMap2.put(geckoInfo, new DecodeRecord(decodeInfo.getVersion(), decodeInfo.getCodeCached()));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cacheTemplateBundleByUrl(java.lang.String r17, boolean r18, com.bytedance.locallife.cube.api.model.FileLoadOptions r19, com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl.cacheTemplateBundleByUrl(java.lang.String, boolean, com.bytedance.locallife.cube.api.model.FileLoadOptions, com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doDecodeAndCodeCache(com.bytedance.forest.model.Response r23, boolean r24, java.lang.String r25, com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions r26, X.C1533820puL r27) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl.doDecodeAndCodeCache(com.bytedance.forest.model.Response, boolean, java.lang.String, com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions, X.0puL):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[PHI: r1
      0x0059: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v6 java.lang.String) binds: [B:21:0x0055, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void tryGenerateTemplateBundleAndDoCodeCache(java.lang.String r18, java.lang.String r19, long r20, byte[] r22, boolean r23, java.lang.String r24, com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions r25, X.C1533820puL r26) {
        /*
            r17 = this;
            com.bytedance.locallife.cube.api.model.GeckoInfo r5 = new com.bytedance.locallife.cube.api.model.GeckoInfo
            r13 = r19
            r12 = r18
            r5.<init>(r12, r13)
            r10 = r26
            if (r10 == 0) goto Lac
            android.util.LruCache<com.bytedance.locallife.cube.api.model.GeckoInfo, com.bytedance.locallife.cube.api.model.DecodeInfo> r0 = X.C1533790puI.LIZ
            java.lang.String r1 = r10.LIZIZ
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            android.util.LruCache<java.lang.String, com.bytedance.locallife.cube.api.model.DecodeInfo> r0 = X.C1533790puI.LIZIZ
            java.lang.Object r0 = r0.get(r1)
            com.bytedance.locallife.cube.api.model.DecodeRecord r0 = (com.bytedance.locallife.cube.api.model.DecodeRecord) r0
        L1e:
            r15 = r24
            r9 = r23
            r6 = r20
            if (r0 == 0) goto L37
            long r1 = r0.getVersion()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L37
            r11 = r17
            r14 = r9
            r16 = r10
            r11.doCodeCache(r12, r13, r14, r15, r16)
        L36:
            return
        L37:
            com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl r4 = com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl.INSTANCE     // Catch: java.lang.Throwable -> L76
            r0 = r25
            r1 = r22
            com.lynx.tasm.TemplateBundle r8 = r4.generateTemplateBundle(r0, r1)     // Catch: java.lang.Throwable -> L76
            if (r8 == 0) goto L6b
            boolean r0 = r8.isValid()     // Catch: java.lang.Throwable -> L76
            if (r0 == 0) goto L5b
            r4.updateDecodeInfo(r5, r6, r8, r9, r10)     // Catch: java.lang.Throwable -> L76
            if (r9 == 0) goto L70
            if (r10 == 0) goto L54
            java.lang.String r1 = r10.LIZIZ     // Catch: java.lang.Throwable -> L76
            if (r1 != 0) goto L59
        L54:
            r1 = r15
            if (r10 != 0) goto L59
            r0 = 0
            goto L6d
        L59:
            r0 = 1
            goto L6d
        L5b:
            java.lang.String r14 = r8.getErrorMessage()     // Catch: java.lang.Throwable -> L76
            if (r14 != 0) goto L63
            java.lang.String r14 = "invalid"
        L63:
            r9 = r4
            r10 = r10
            r11 = r5
            r12 = r6
            r9.reportDecodeFail(r10, r11, r12, r14)     // Catch: java.lang.Throwable -> L76
            goto L70
        L6b:
            r0 = 0
            goto L72
        L6d:
            r4.doCodeCacheAction(r8, r1, r0)     // Catch: java.lang.Throwable -> L76
        L70:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L76
        L72:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L76
            goto L89
        L76:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.cu.dec4.lyn21"
            java.lang.String r2 = "tryGenerateTemplateBundleAndDoCodeCache"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L89:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto L36
            com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl r8 = com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "exception:"
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r13 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r9 = r10
            r10 = r5
            r11 = r6
            r8.reportDecodeFail(r9, r10, r11, r13)
            return
        Lac:
            android.util.LruCache<com.bytedance.locallife.cube.api.model.GeckoInfo, com.bytedance.locallife.cube.api.model.DecodeInfo> r0 = X.C1533790puI.LIZ
            android.util.LruCache<com.bytedance.locallife.cube.api.model.GeckoInfo, com.bytedance.locallife.cube.api.model.DecodeInfo> r0 = X.C1533790puI.LIZ
            java.lang.Object r0 = r0.get(r5)
            com.bytedance.locallife.cube.api.model.DecodeRecord r0 = (com.bytedance.locallife.cube.api.model.DecodeRecord) r0
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.cube.decode.LynxTemplateDecodeImpl.tryGenerateTemplateBundleAndDoCodeCache(java.lang.String, java.lang.String, long, byte[], boolean, java.lang.String, com.bytedance.locallife.cube.api.model.TemplateBundleBuildOptions, X.0puL):void");
    }
}

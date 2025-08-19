package com.bytedance.ies.ugc.aweme.cube.decode;

import X.C1002310c54;
import X.C1533780puH;
import X.C1533810puK;
import X.C1GFB;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.cube.api.i.ILynxTemplateDecodeService;
import com.bytedance.ies.ugc.aweme.cube.api.i.TemplateBundleBuildOptions;
import com.bytedance.ies.ugc.aweme.cube.api.model.DecodeInfo;
import com.bytedance.ies.ugc.aweme.cube.api.model.DecodeRecord;
import com.bytedance.ies.ugc.aweme.cube.api.model.GeckoInfo;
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

/* loaded from: classes26.dex */
public final class LynxTemplateDecodeImpl implements ILynxTemplateDecodeService {
    public static volatile LynxTemplateDecodeImpl LIZ;

    public static LynxTemplateDecodeImpl LIZ() {
        if (LIZ == null) {
            synchronized (LynxTemplateDecodeImpl.class) {
                if (LIZ == null) {
                    LIZ = new LynxTemplateDecodeImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ILynxTemplateDecodeService
    public final void clearAllTemplateBundles() {
        LruCache<GeckoInfo, DecodeInfo> lruCache = C1533780puH.LIZ;
        C1533780puH.LIZ.evictAll();
        C1533780puH.LIZIZ.evictAll();
    }

    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ILynxTemplateDecodeService
    public final DecodeInfo getTemplateBundleByUrl(String str, String str2) {
        return C1533780puH.LIZ(str, str2);
    }

    public static TemplateBundle LIZJ(TemplateBundleBuildOptions templateBundleBuildOptions, byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (templateBundleBuildOptions == null) {
            return TemplateBundle.fromTemplate(bArr);
        }
        TemplateBundleOption.Builder builder = new TemplateBundleOption.Builder();
        builder.setContextPoolSize(templateBundleBuildOptions.getLepusNGVMPoolSize());
        builder.setEnableContextAutoRefill(templateBundleBuildOptions.getEnableAutoFill());
        return TemplateBundle.fromTemplate(bArr, builder.build());
    }

    public static void LIZLLL(C1533810puK c1533810puK, GeckoInfo geckoInfo, long j, String str) {
        String str2;
        if (c1533810puK != null) {
            str2 = "life_lynx_dc_predecode_fail";
        } else {
            str2 = "life_lynx_predecode_fail";
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("channel", geckoInfo.getChannel()), TuplesKt.to("bundle", geckoInfo.getBundle()), TuplesKt.to("version", String.valueOf(j)), TuplesKt.to("errorMsg", str));
        if (c1533810puK != null) {
            mapMutableMapOf.put("dynamicComponentUrl", c1533810puK.LIZIZ);
            mapMutableMapOf.put(Scene.SCENE_SERVICE, c1533810puK.LIZ);
        }
        C1002310c54.LIZJ(str2, mapMutableMapOf);
    }

    public static void LIZIZ(String str, String str2, boolean z, String str3, C1533810puK c1533810puK) {
        DecodeInfo decodeInfo;
        Object objCreateFailure;
        String str4;
        if (!z) {
            return;
        }
        GeckoInfo geckoInfo = new GeckoInfo(str, str2);
        if (c1533810puK != null) {
            LruCache<GeckoInfo, DecodeInfo> lruCache = C1533780puH.LIZ;
            String url = c1533810puK.LIZIZ;
            Intrinsics.checkNotNullParameter(url, "url");
            decodeInfo = C1533780puH.LIZIZ.get(url);
        } else {
            LruCache<GeckoInfo, DecodeInfo> lruCache2 = C1533780puH.LIZ;
            decodeInfo = C1533780puH.LIZ.get(geckoInfo);
        }
        if (decodeInfo == null || decodeInfo.getCodeCached()) {
            return;
        }
        try {
            LJ(geckoInfo, decodeInfo.getVersion(), decodeInfo.getBundle(), true, c1533810puK);
            TemplateBundle bundle = decodeInfo.getBundle();
            if (c1533810puK != null && (str4 = c1533810puK.LIZIZ) != null) {
                str3 = str4;
            }
            if (c1533810puK == null) {
                C1GFB.LIZ.getClass();
                str3 = C1GFB.LIZJ(str3);
            }
            bundle.postJsCacheGenerationTask(str3, false);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.dec4.lyn21", "doCodeCache", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            long version = decodeInfo.getVersion();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            LIZLLL(c1533810puK, geckoInfo, version, StringBuilderCache.release(sb));
        }
    }

    public static void LJ(GeckoInfo geckoInfo, long j, TemplateBundle templateBundle, boolean z, C1533810puK c1533810puK) {
        DecodeInfo decodeInfo = new DecodeInfo(j, templateBundle, z);
        if (c1533810puK != null) {
            LruCache<GeckoInfo, DecodeInfo> lruCache = C1533780puH.LIZ;
            String url = c1533810puK.LIZIZ;
            Intrinsics.checkNotNullParameter(url, "url");
            if (decodeInfo.getBundle().isValid()) {
                C1533780puH.LIZIZ.put(url, decodeInfo);
                ConcurrentHashMap<String, DecodeRecord> concurrentHashMap = C1533780puH.LIZLLL;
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
        LruCache<GeckoInfo, DecodeInfo> lruCache2 = C1533780puH.LIZ;
        Intrinsics.checkNotNullParameter(geckoInfo, "geckoInfo");
        if (!decodeInfo.getBundle().isValid()) {
            return;
        }
        C1533780puH.LIZ.put(geckoInfo, decodeInfo);
        ConcurrentHashMap<GeckoInfo, DecodeRecord> concurrentHashMap2 = C1533780puH.LIZJ;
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ILynxTemplateDecodeService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cacheTemplateBundleByUrl(java.lang.String r19, boolean r20, com.bytedance.forest.model.RequestParams r21, com.bytedance.ies.ugc.aweme.cube.api.model.FileLoadOptions r22, com.bytedance.ies.ugc.aweme.cube.api.i.TemplateBundleBuildOptions r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.cube.decode.LynxTemplateDecodeImpl.cacheTemplateBundleByUrl(java.lang.String, boolean, com.bytedance.forest.model.RequestParams, com.bytedance.ies.ugc.aweme.cube.api.model.FileLoadOptions, com.bytedance.ies.ugc.aweme.cube.api.i.TemplateBundleBuildOptions, boolean):void");
    }
}

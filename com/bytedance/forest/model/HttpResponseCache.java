package com.bytedance.forest.model;

import X.AbstractC1530860ppZ;
import X.C1530640ppD;
import X.C1530850ppY;
import X.C1531320pqJ;
import X.InterfaceC1531120ppz;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ForestBuffer;
import com.bytedance.forest.pollyfill.CDNFetchDepender;
import com.bytedance.forest.utils.LogUtils;
import com.bytedance.forest.utils.OfflineUtil;
import com.bytedance.forest.utils.ThreadUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class HttpResponseCache extends C1531320pqJ {
    public volatile boolean LIZIZ;
    public volatile File LIZJ;
    public String LIZLLL;
    public int LJ;
    public long LJFF;
    public WeakReference<AbstractC1530860ppZ> LJI;
    public WeakReference<Map<String, String>> LJII;
    public final String LJIIIIZZ;

    public final String LIZIZ() {
        String str = this.LIZLLL;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cacheKey");
        }
        return str;
    }

    public final HttpResponseCache LIZJ() {
        C1531320pqJ c1531320pqJ = this.LIZ.get();
        if (!(c1531320pqJ instanceof HttpResponseCache)) {
            c1531320pqJ = null;
        }
        return (HttpResponseCache) c1531320pqJ;
    }

    public final boolean LJ() {
        if (this.LIZIZ && System.currentTimeMillis() > this.LJFF) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        if (!this.LIZIZ) {
            LogUtils logUtils = LogUtils.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            String str = this.LIZLLL;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cacheKey");
            }
            sb.append(str);
            sb.append(" is not valid");
            logUtils.e("ResponseCache", StringBuilderCache.release(sb), null);
        }
        return this.LIZIZ;
    }

    public final Map<String, String> LJI() {
        String stringJustDisk;
        Map<String, String> map;
        Map<String, String> map2 = null;
        if (!LIZ()) {
            return null;
        }
        WeakReference<Map<String, String>> weakReference = this.LJII;
        if (weakReference != null && (map = weakReference.get()) != null) {
            map2 = map;
        } else {
            Keva keva = C1530640ppD.LIZ;
            String str = this.LIZLLL;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cacheKey");
            }
            Keva keva2 = C1530640ppD.LIZ;
            if (keva2 != null && (stringJustDisk = keva2.getStringJustDisk(str, null)) != null && (map2 = (Map) GsonProtectorUtils.fromJson(OfflineUtil.LIZIZ, stringJustDisk, (Class) new HashMap().getClass())) != null) {
            }
            return map2;
        }
        this.LJII = new WeakReference<>(map2);
        return map2;
    }

    public final void LJII() {
        Boolean boolValueOf;
        AbstractC1530860ppZ abstractC1530860ppZ;
        WeakReference<AbstractC1530860ppZ> weakReference = this.LJI;
        if (weakReference != null && (abstractC1530860ppZ = weakReference.get()) != null && !abstractC1530860ppZ.isCacheReady$forest_release()) {
            ((Handler) ThreadUtils.LIZIZ.getValue()).postDelayed(new Runnable() { // from class: X.0pqK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJII();
                }
            }, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
            return;
        }
        try {
            File file = this.LIZJ;
            if (file != null) {
                boolValueOf = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file));
            } else {
                boolValueOf = null;
            }
            Result.m1866constructorimpl(boolValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.for2.mo.HttpResponseCache", "tryDeleteFile", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.LIZJ = null;
    }

    public HttpResponseCache(String str) {
        this.LJIIIIZZ = str;
        this.LIZIZ = true;
    }

    public final void LIZLLL(boolean z) {
        Boolean boolValueOf;
        this.LIZIZ = false;
        Keva keva = C1530640ppD.LIZ;
        String str = this.LIZLLL;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cacheKey");
        }
        Keva keva2 = C1530640ppD.LIZ;
        if (keva2 != null) {
            keva2.erase(str);
        }
        if (z) {
            try {
                File file = this.LIZJ;
                if (file != null) {
                    boolValueOf = Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file));
                } else {
                    boolValueOf = null;
                }
                Result.m1866constructorimpl(boolValueOf);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.for2.mo.HttpResponseCache", "invalidate", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        LJII();
    }

    public final AbstractC1530860ppZ LJFF(Request request, C1530850ppY c1530850ppY) {
        AbstractC1530860ppZ abstractC1530860ppZ;
        AbstractC1530860ppZ abstractC1530860ppZLIZ = null;
        if (!LIZ()) {
            return null;
        }
        WeakReference<AbstractC1530860ppZ> weakReference = this.LJI;
        if (weakReference != null) {
            abstractC1530860ppZ = weakReference.get();
        } else {
            abstractC1530860ppZ = null;
        }
        if (abstractC1530860ppZ != null && abstractC1530860ppZ.isCacheProvided$forest_release()) {
            abstractC1530860ppZLIZ = abstractC1530860ppZ;
        } else {
            File file = this.LIZJ;
            if (file != null && file.isFile() && (abstractC1530860ppZLIZ = c1530850ppY.LIZ(new InterfaceC1531120ppz() { // from class: X.0pq7
                @Override // X.InterfaceC1531120ppz
                public final boolean LIZ() {
                    return true;
                }

                @Override // X.InterfaceC1531120ppz
                public final InputStream provideInputStream() {
                    String path;
                    try {
                        File file2 = this.LIZ.LIZJ;
                        if (file2 == null) {
                            Intrinsics.throwNpe();
                        }
                        return new FileInputStream(file2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.for2.mo.HttpResponseCache$provideForestBuffer$result$1", "provideInputStream", "java/lang/Exception", ProfileManager.VERSION);
                        LogUtils logUtils = LogUtils.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("error occurs when getting input stream from ResponseCache, file: ");
                        File file3 = this.LIZ.LIZJ;
                        if (file3 != null) {
                            path = file3.getPath();
                        } else {
                            path = null;
                        }
                        sb.append(path);
                        String strRelease = StringBuilderCache.release(sb);
                        logUtils.getClass();
                        LogUtils.LIZJ(ForestBuffer.TAG, strRelease, e, true, null, "", null);
                        return null;
                    }
                }
            }, request)) != null) {
            }
            return abstractC1530860ppZLIZ;
        }
        this.LJI = new WeakReference<>(abstractC1530860ppZLIZ);
        return abstractC1530860ppZLIZ;
    }

    public HttpResponseCache(String str, String str2) {
        this(str);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
        if (listSplit$default.size() == 3) {
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(1));
            if (intOrNull != null) {
                this.LJ = intOrNull.intValue();
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) listSplit$default.get(2));
                if (longOrNull != null) {
                    this.LJFF = longOrNull.longValue();
                    File file = new File(CDNFetchDepender.LIZJ(), str2);
                    if (file.exists() && file.isFile()) {
                        this.LIZLLL = str2;
                        this.LIZJ = file;
                        return;
                    }
                    throw new IllegalArgumentException("cache not exists or not a file");
                }
                throw new IllegalArgumentException("file name not valid");
            }
            throw new IllegalArgumentException("file name not valid");
        }
        throw new IllegalArgumentException("file name not valid");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00eb  */
    /* JADX WARN: Type inference failed for: r4v57, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v7, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.bytedance.forest.pollyfill.ForestNetAPI.HttpResponse r27, X.AbstractC1530860ppZ r28, com.bytedance.forest.model.Response r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.model.HttpResponseCache.LJIIIIZZ(com.bytedance.forest.pollyfill.ForestNetAPI$HttpResponse, X.0ppZ, com.bytedance.forest.model.Response):void");
    }
}

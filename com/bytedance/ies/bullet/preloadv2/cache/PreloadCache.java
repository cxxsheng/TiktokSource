package com.bytedance.ies.bullet.preloadv2.cache;

import X.C1530380pon;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.ResourceType;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class PreloadCache {
    public C1530380pon LIZ;
    public final String LIZIZ;
    public volatile boolean LIZJ;

    public C1530380pon LIZIZ(int i) {
        return new C1530380pon("Default", i);
    }

    public PreloadCache(int i) {
        C1530380pon c1530380ponLIZIZ = LIZIZ(i);
        this.LIZ = c1530380ponLIZIZ;
        this.LIZIZ = c1530380ponLIZIZ.LIZ;
        this.LIZJ = true;
    }

    public final boolean LIZ(long j) {
        if (this.LIZ.size() + j <= this.LIZ.maxSize()) {
            return true;
        }
        return false;
    }

    public final synchronized void LJFF(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.LIZJ) {
            return;
        }
        this.LIZ.remove(key);
    }

    public final synchronized void LJ(int i) {
        try {
            this.LIZ.evictAll();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.ca.PreloadCache", "reSize", "java/lang/Throwable", ProfileManager.VERSION);
            BulletLogger.INSTANCE.printReject(th, "PreloadCache reSize", "PreloadV2");
            IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
            if (iMonitorReportService != null) {
                ReportInfo reportInfo = new ReportInfo("bdx_preload_cache_fail", null, null, null, null, Boolean.FALSE, null, null);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cacheName", this.LIZ.LIZ);
                jSONObject.put("updateSize", i);
                jSONObject.put("lruCacheSize", this.LIZ.size());
                jSONObject.put("lruMapSize", this.LIZ.snapshot().size());
                reportInfo.setCategory(jSONObject);
                iMonitorReportService.report(reportInfo);
            }
        }
        if (i <= 0) {
            this.LIZJ = false;
        } else {
            this.LIZ = LIZIZ(i);
        }
    }

    public final synchronized PreloadItem getCache(String key) {
        ResourceInfo resourceInfo;
        Intrinsics.checkNotNullParameter(key, "key");
        PreloadItem preloadItem = null;
        if (!this.LIZJ) {
            return null;
        }
        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取缓存 ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(key);
        String strRelease = StringBuilderCache.release(sb);
        preloadLogger.getClass();
        PreloadLogger.LIZ(strRelease);
        PreloadItem preloadItem2 = this.LIZ.get(key);
        if (preloadItem2 != null) {
            if (preloadItem2.LIZ() && (resourceInfo = preloadItem2.LJIIJJI) != null && preloadItem2.LJIIL != null) {
                if (resourceInfo.getType() == ResourceType.DISK) {
                    try {
                        if (new File(preloadItem2.LJIIL).exists()) {
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.ca.pre133", "chfiexi2", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    LJFF(key);
                }
                PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("获取成功 ");
                sb2.append(this.LIZIZ);
                sb2.append(", ");
                sb2.append(key);
                preloadLogger2.i(StringBuilderCache.release(sb2));
                preloadItem = preloadItem2;
            } else {
                LJFF(key);
            }
        }
        return preloadItem;
    }

    public final synchronized boolean LIZJ(final PreloadItem cache, final boolean z) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(cache, "cache");
        if (!this.LIZJ) {
            cache.LIZIZ();
            return false;
        }
        if ((z && (strLIZLLL = cache.LJIILIIL) != null) || (strLIZLLL = cache.LIZLLL()) != null) {
            if (!LIZLLL(strLIZLLL, cache)) {
                cache.LIZIZ();
                return false;
            }
        }
        if (!cache.LJ || cache.LJFF != 600001) {
            ((Handler) PreloadCacheKt.LIZ.getValue()).postDelayed(new Runnable() { // from class: X.0pol
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZLLL2;
                    if ((z && (strLIZLLL2 = cache.LJIILIIL) != null) || (strLIZLLL2 = cache.LIZLLL()) != null) {
                        this.LJFF(strLIZLLL2);
                    }
                }
            }, cache.LJFF);
        }
        return true;
    }

    public final synchronized boolean LIZLLL(String key, PreloadItem cache) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(cache, "cache");
        if (!this.LIZJ) {
            return false;
        }
        PreloadItem preloadItem = this.LIZ.get(key);
        if (preloadItem != null && preloadItem.LIZ()) {
            PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已有缓存 ");
            sb.append(this.LIZIZ);
            sb.append(", size ");
            sb.append(this.LIZ.size());
            sb.append(", maxSize ");
            sb.append(this.LIZ.maxSize());
            sb.append(", ");
            sb.append(cache.LIZJ.getTag());
            sb.append(' ');
            sb.append(key);
            preloadLogger.i(StringBuilderCache.release(sb));
            return false;
        }
        PreloadLogger preloadLogger2 = PreloadLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("放入缓存 ");
        sb2.append(this.LIZIZ);
        sb2.append(", size ");
        sb2.append(this.LIZ.size());
        sb2.append(", maxSize ");
        sb2.append(this.LIZ.maxSize());
        sb2.append(", ");
        sb2.append(cache.LIZJ.getTag());
        sb2.append(' ');
        sb2.append(key);
        preloadLogger2.i(StringBuilderCache.release(sb2));
        this.LIZ.put(key, cache);
        return true;
    }
}

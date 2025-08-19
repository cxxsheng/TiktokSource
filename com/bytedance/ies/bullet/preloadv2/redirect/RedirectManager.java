package com.bytedance.ies.bullet.preloadv2.redirect;

import android.net.Uri;
import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.ies.bullet.preloadv2.utils.PreloadLogger;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.ResourceType;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class RedirectManager {
    public static volatile boolean LIZIZ;
    public static final RedirectManager INSTANCE = new RedirectManager();
    public static volatile boolean LIZ = true;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(156));

    public final boolean getDefaultCache() {
        return LIZIZ;
    }

    public static String LIZ(String str) {
        String string = new Uri.Builder().scheme("asset").authority("").path(str).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "Builder()\n            .s…      .build().toString()");
        return string;
    }

    public static String LIZIZ(String str) {
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null)) {
            String string = Uri.fromFile(new File(str)).toString();
            Intrinsics.checkNotNullExpressionValue(string, "fromFile(File(path)).toString()");
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file:///");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final String getRedirectPath(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!LIZ) {
            PreloadLogger.INSTANCE.i("RedirectManager disable");
            return null;
        }
        Lazy lazy = LIZJ;
        String str = (String) ((LruCache) lazy.getValue()).get(url);
        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedirectManager getRedirectPath URL:");
        sb.append(url);
        sb.append(",redirectUrl:");
        sb.append(str);
        preloadLogger.i(StringBuilderCache.release(sb));
        if (str != null) {
            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) || (StringsKt__StringsJVMKt.startsWith$default(str, "file", false, 2, null) && new File(Uri.parse(str).getPath()).exists())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RedirectManager file exit,url:");
                sb2.append(url);
                preloadLogger.i(StringBuilderCache.release(sb2));
                return str;
            }
            StringsKt__StringsJVMKt.startsWith$default(str, "asset", false, 2, null);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("RedirectManager file not exit,url:");
        sb3.append(url);
        preloadLogger.i(StringBuilderCache.release(sb3));
        ((LruCache) lazy.getValue()).remove(url);
        return null;
    }

    public final String wrapRedirectPath(String rawFilePath, ResourceType resourceType) {
        Intrinsics.checkNotNullParameter(rawFilePath, "rawFilePath");
        if (resourceType == ResourceType.ASSET) {
            return LIZ(rawFilePath);
        }
        if (resourceType == ResourceType.DISK) {
            return LIZIZ(rawFilePath);
        }
        return null;
    }

    public final String wrapRedirectPath(String filePath, ResourceFrom resourceFrom) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.pre12.red8.red49", "wrared1pat", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (LoaderUtils.INSTANCE.isNotNullOrEmpty(Uri.parse(filePath).getScheme())) {
            return filePath;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        if (resourceFrom == ResourceFrom.BUILTIN) {
            return LIZ(filePath);
        }
        return LIZIZ(filePath);
    }

    public final void putRedirectPath(String url, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!LIZ) {
            PreloadLogger.INSTANCE.i("RedirectManager disable");
            return;
        }
        if (str != null) {
            PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RedirectManager putRedirectPath URL:");
            sb.append(url);
            sb.append(",redirectUrl:");
            sb.append(str);
            preloadLogger.i(StringBuilderCache.release(sb));
            INSTANCE.getClass();
            ((LruCache) LIZJ.getValue()).put(url, str);
        }
    }

    public final void reportRedirect(String bid, String resUrl, String str, boolean z, long j) {
        String str2;
        String str3 = str;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        PreloadLogger preloadLogger = PreloadLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str2 = "命中";
        } else {
            str2 = "错过";
        }
        sb.append(str2);
        sb.append("命中重定向缓存 ");
        sb.append(resUrl);
        sb.append(", ");
        sb.append(str3);
        preloadLogger.i(StringBuilderCache.release(sb));
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(bid, IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_redirect_fetch", null, null, null, null, Boolean.FALSE, null, null);
            reportInfo.setUrl(resUrl);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("res_url", resUrl);
            if (str3 == null) {
                str3 = "null";
            }
            jSONObject.put("redirect_url", str3);
            jSONObject.put("hit", z ? 1 : 0);
            reportInfo.setCategory(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("duration", j);
            reportInfo.setMetrics(jSONObject2);
            iMonitorReportService.report(reportInfo);
        }
    }
}

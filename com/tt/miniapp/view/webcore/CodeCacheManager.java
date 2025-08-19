package com.tt.miniapp.view.webcore;

import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CodeCacheManager {
    public static final CodeCacheManager INSTANCE = new CodeCacheManager();
    public static final boolean enableCollectHitRate;
    public static final boolean enableWebViewTimeline;
    public static final Lazy fileLists$delegate;
    public static final JSONObject mCodeCacheConfig;
    public static final Lazy shortFileLists$delegate;
    public static final Lazy webViewTimelineReportItems$delegate;

    public final boolean getEnableCollectHitRate() {
        return enableCollectHitRate;
    }

    public final boolean getEnableWebViewTimeline() {
        return enableWebViewTimeline;
    }

    public final String[] getFileLists() {
        return (String[]) fileLists$delegate.getValue();
    }

    public final String[] getShortFileLists() {
        return (String[]) shortFileLists$delegate.getValue();
    }

    public final List<String> getWebViewTimelineReportItems() {
        return (List) webViewTimelineReportItems$delegate.getValue();
    }

    static {
        JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_mp_codecache_config");
        if (settings == null) {
            settings = new JSONObject();
        }
        mCodeCacheConfig = settings;
        enableCollectHitRate = settings.optBoolean("enable_collect_hit_rate", true);
        enableWebViewTimeline = settings.optBoolean("enable_wv_timeline", true);
        webViewTimelineReportItems$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(369));
        fileLists$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(635));
        shortFileLists$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(636));
    }
}

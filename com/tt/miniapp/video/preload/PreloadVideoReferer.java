package com.tt.miniapp.video.preload;

import android.app.Application;
import com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.RefererPolicy;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PreloadVideoReferer {
    public static final PreloadVideoReferer INSTANCE = new PreloadVideoReferer();

    public final void appendReferer(BdpAppContext bdpAppContext, PreloaderURLItem urlItem, String src) {
        Intrinsics.checkNotNullParameter(urlItem, "urlItem");
        Intrinsics.checkNotNullParameter(src, "src");
        if (bdpAppContext == null) {
            BdpLogger.e("PreloadVideoReferer", "appendReferer, context cannot be null");
            return;
        }
        Application applicationContext = bdpAppContext.getApplicationContext();
        Settings settings = Settings.BDP_VIDEO_CONFIG;
        if (!SettingsDAO.getJSONObject(applicationContext, settings).optBoolean("enable_video_preload_add_referer", false)) {
            BdpLogger.i("PreloadVideoReferer", "appendReferer, enable == false");
            return;
        }
        JSONObject jSONObject = SettingsDAO.getJSONObject(bdpAppContext.getApplicationContext(), settings);
        Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(mAppContex…ettings.BDP_VIDEO_CONFIG)");
        List<String> listOptListString = MiniAppSettingsHelper.optListString(jSONObject, "black_list_video_preload_add_referer");
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (listOptListString != null && CollectionsKt___CollectionsKt.contains(listOptListString, appId)) {
            BdpLogger.i("PreloadVideoReferer", "appendReferer, the current app id is in the blacklist");
            return;
        }
        AppConfig appConfigCache = ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).getAppConfigCache();
        if (appConfigCache != null) {
            RefererPolicy refererPolicyLIZJ = appConfigCache.LIZJ();
            Lazy<JSONObject> lazy = RefererPolicy.LJIIIIZZ;
            if (!refererPolicyLIZJ.LIZIZ(UGCMonitor.TYPE_VIDEO, src, null)) {
                BdpLogger.i("PreloadVideoReferer", "appendReferer, shouldAddReferer = false");
                return;
            }
        }
        String strBuildRequestReferer = CpRequestHelper.buildRequestReferer(bdpAppContext);
        urlItem.setCustomHeader("referer", strBuildRequestReferer);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendReferer, succeed, ");
        sb.append(strBuildRequestReferer);
        BdpLogger.i("PreloadVideoReferer", StringBuilderCache.release(sb));
    }
}

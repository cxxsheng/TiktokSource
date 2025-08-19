package com.tt.miniapp.video.prerender;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class TTVideoPrerenderConfig {
    public static final TTVideoPrerenderConfig INSTANCE;
    public static final VideoPrerenderConfigBean bean;

    public final VideoPrerenderConfigBean getBean() {
        return bean;
    }

    static {
        TTVideoPrerenderConfig tTVideoPrerenderConfig = new TTVideoPrerenderConfig();
        INSTANCE = tTVideoPrerenderConfig;
        JSONObject json = SettingsDAO.getJSONObject(BdpBaseApp.getApplication(), Settings.BDP_VIDEO_PLAYER_SETTINGS);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, json: ");
        sb.append(json);
        BdpLogger.i("TTVideoPrerenderConfig", StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(json, "json");
        VideoPrerenderConfigBean videoPrerenderConfigBean = tTVideoPrerenderConfig.parse(json);
        bean = videoPrerenderConfigBean;
        if (videoPrerenderConfigBean.getMaxSurfaceCreationCount() < 4) {
            videoPrerenderConfigBean.setMaxSurfaceCreationCount(4);
        } else {
            if (videoPrerenderConfigBean.getMaxSurfaceCreationCount() <= 64) {
                return;
            }
            videoPrerenderConfigBean.setMaxSurfaceCreationCount(64);
        }
    }

    private final VideoPrerenderConfigBean parse(JSONObject jSONObject) {
        try {
            Object objFromJson = new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), VideoPrerenderConfigBean.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "{\n           Gson().from…ean::class.java)\n       }");
            return (VideoPrerenderConfigBean) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.pre7.TTVideoPrerenderConfig", "pa", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse error: ");
            sb.append(Log.getStackTraceString(e));
            BdpLogger.e("TTVideoPrerenderConfig", StringBuilderCache.release(sb));
            return new VideoPrerenderConfigBean();
        }
    }
}

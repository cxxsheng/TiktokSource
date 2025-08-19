package com.bytedance.minigame.webglgame.settings;

import X.C472780IZd;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.stark.container.utils.JsonConverter;
import com.bytedance.minigame.webglgame.config.StarkWebGLConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class StarkWebGLSettings {
    public static StarkWebGLConfig config;
    public static final StarkWebGLSettings INSTANCE = new StarkWebGLSettings();
    public static Object lock = new Object();

    public final StarkWebGLConfig getWebGLConfig() {
        if (config == null) {
            synchronized (lock) {
                if (config == null) {
                    JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("scwebgl_config_android");
                    StarkWebGLConfig starkWebGLConfig = null;
                    if (jSONObjectLIZIZ == null) {
                        BdpLogger.w("StarkWebGLSettings", "unable to get 'scwebgl_config_android' config from SettingsUtil, retry to get settings from BdpInnerSettingsHelper");
                        jSONObjectLIZIZ = BdpInnerSettingsHelper.getMiniGameSettings("scwebgl_config_android");
                        if (jSONObjectLIZIZ == null) {
                            BdpLogger.e("StarkWebGLSettings", "unable to get 'scwebgl_config_android' config");
                            return null;
                        }
                    }
                    try {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "settings.toString()");
                        BdpLogger.d("StarkWebGLSettings", "webgl config: ", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        starkWebGLConfig = (StarkWebGLConfig) JsonConverter.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, StarkWebGLConfig.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.web4.set1.sta75", "gweglcon", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("parse json failed: ");
                        sb.append(e);
                        BdpLogger.e("StarkWebGLSettings", StringBuilderCache.release(sb));
                    }
                    config = starkWebGLConfig;
                }
            }
        }
        return config;
    }
}

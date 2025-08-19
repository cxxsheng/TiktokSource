package com.ss.android.common.lib;

import X.InterfaceC19818612Zh;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class MobClickCombiner {
    public static InterfaceC19818612Zh sAgent;

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        com_ss_android_common_lib_MobClickCombiner_com_ss_android_ugc_aweme_minigame_impl_merge_lancet_AppLogMobClickCombinerLancet_onEvent(context, str, str2, str3, j, j2, jSONObject);
    }

    public static void onPauseWithoutAgent(Context context) {
        AppLog.onPause(context);
    }

    public static void onResumeWithoutAgent(Context context) {
        AppLog.onResume(context);
    }

    public static void setAgent(InterfaceC19818612Zh interfaceC19818612Zh) {
        sAgent = interfaceC19818612Zh;
    }

    public static void setAgentChannel(String str) {
        InterfaceC19818612Zh interfaceC19818612Zh = sAgent;
        if (interfaceC19818612Zh != null) {
            interfaceC19818612Zh.LIZIZ();
        }
    }

    public static void setCustomVersion(String str) {
        InterfaceC19818612Zh interfaceC19818612Zh = sAgent;
        if (interfaceC19818612Zh != null) {
            interfaceC19818612Zh.LIZJ();
        }
    }

    public static synchronized void init(Context context) {
        InterfaceC19818612Zh interfaceC19818612Zh = sAgent;
        if (interfaceC19818612Zh != null) {
            interfaceC19818612Zh.init();
        }
    }

    public static void onPause(Context context) {
        AppLog.onPause(context);
        InterfaceC19818612Zh interfaceC19818612Zh = sAgent;
        if (interfaceC19818612Zh != null) {
            interfaceC19818612Zh.onPause();
        }
    }

    public static void onResume(Context context) {
        AppLog.onResume(context);
        InterfaceC19818612Zh interfaceC19818612Zh = sAgent;
        if (interfaceC19818612Zh != null) {
            interfaceC19818612Zh.onResume();
        }
    }

    public static void setVersionInfo(String str, int i) {
        InterfaceC19818612Zh interfaceC19818612Zh = sAgent;
        if (interfaceC19818612Zh != null) {
            interfaceC19818612Zh.LIZJ();
            interfaceC19818612Zh.LIZ();
        }
    }

    public static void onEvent(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (context != null) {
            AppLog.onEvent(context, str);
        }
        InterfaceC19818612Zh interfaceC19818612Zh = sAgent;
        if (interfaceC19818612Zh != null) {
            interfaceC19818612Zh.onEvent(context, str);
        }
    }

    public static void onEventWithoutAgent(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            AppLog.onEvent(context, str);
        }
    }

    public static void onEvent(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str) && context != null) {
            AppLog.onEvent(context, str, str2);
            InterfaceC19818612Zh interfaceC19818612Zh = sAgent;
            if (interfaceC19818612Zh != null) {
                if (TextUtils.isEmpty(str2)) {
                    interfaceC19818612Zh.onEvent(context, str);
                } else {
                    interfaceC19818612Zh.onEvent(context, str, str2);
                }
            }
        }
    }

    public static void onEventWithoutAgent(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str) && context != null) {
            AppLog.onEvent(context, str, str2);
        }
    }

    public static void onEventCount(Context context, String str, String str2, int i) {
        if (!TextUtils.isEmpty(str) && context != null) {
            AppLog.onEvent(context, "event_v1", str, str2, i, 0L);
        }
    }

    public static void onEvent(Context context, String str, String str2, long j, long j2) {
        onEvent(context, "event_v1", str, str2, j, j2, null);
    }

    public static void onEventWithoutAgent(Context context, String str, String str2, long j, long j2) {
        onEventWithoutAgent(context, "event_v1", str, str2, j, j2, null);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2) {
        onEvent(context, str, str2, str3, j, j2, null);
    }

    public static void onEventWithoutAgent(Context context, String str, String str2, String str3, long j, long j2) {
        onEventWithoutAgent(context, str, str2, str3, j, j2, null);
    }

    public static void onEvent(Context context, String str, String str2, long j, long j2, JSONObject jSONObject) {
        onEvent(context, "event_v1", str, str2, j, j2, jSONObject);
    }

    public static void onEventWithoutAgent(Context context, String str, String str2, long j, long j2, JSONObject jSONObject) {
        onEventWithoutAgent(context, "event_v1", str, str2, j, j2, jSONObject);
    }

    public static void com_ss_android_common_lib_MobClickCombiner__onEvent$___twin___(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        InterfaceC19818612Zh interfaceC19818612Zh;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "event_v1";
        }
        if (context != null) {
            AppLog.onEvent(context, str, str2, str3, j, j2, jSONObject);
            if ("event_v1".equals(str) && (interfaceC19818612Zh = sAgent) != null && "event_v1".equals(str)) {
                if (TextUtils.isEmpty(str3)) {
                    interfaceC19818612Zh.onEvent(context, str2);
                } else {
                    interfaceC19818612Zh.onEvent(context, str2, str3);
                }
            }
        }
    }

    public static void com_ss_android_common_lib_MobClickCombiner_com_ss_android_ugc_aweme_miniapp_impl_lancet_AppLogMobClickCombinerLancet_onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        try {
            if (!ToolUtils.isMainProcess(context) && MiniAppServiceProxy.inst().getService().getMobClickCombinerIpcService().isEnabled()) {
                MiniAppServiceProxy.inst().getService().getMobClickCombinerIpcService().onEvent(context, str, str2, str3, j, j2, jSONObject);
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.lib1.mob6", "com_ss_android_common_lib_MobClickCombiner_com_ss_android_ugc_aweme_miniapp_impl_lancet_AppLogMobClickCombinerLancet_onEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        com_ss_android_common_lib_MobClickCombiner__onEvent$___twin___(context, str, str2, str3, j, j2, jSONObject);
    }

    public static void com_ss_android_common_lib_MobClickCombiner_com_ss_android_ugc_aweme_minigame_impl_merge_lancet_AppLogMobClickCombinerLancet_onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        try {
            if (!ToolUtils.isMainProcess(context) && MiniGameServiceProxy.inst().getService().getMobClickCombinerIpcService().isEnabled()) {
                MiniGameServiceProxy.inst().getService().getMobClickCombinerIpcService().onEvent(context, str, str2, str3, j, j2, jSONObject);
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.lib1.mob6", "com_ss_android_common_lib_MobClickCombiner_com_ss_android_ugc_aweme_minigame_impl_merge_lancet_AppLogMobClickCombinerLancet_onEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        com_ss_android_common_lib_MobClickCombiner_com_ss_android_ugc_aweme_miniapp_impl_lancet_AppLogMobClickCombinerLancet_onEvent(context, str, str2, str3, j, j2, jSONObject);
    }

    public static void onEventWithoutAgent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "event_v1";
        }
        if (context != null) {
            AppLog.onEvent(context, str, str2, str3, j, j2, jSONObject);
        }
    }
}

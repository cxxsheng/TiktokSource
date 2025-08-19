package com.tt.miniapp.business.extra.launchapp.util;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class LaunchAppEventUtil {
    public static final LaunchAppEventUtil INSTANCE = new LaunchAppEventUtil();

    public final void mpComponentPullDownlaodShow(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Event.Builder builder = Event.builder("mp_component_pull_download_show", appContext, null, null);
        builder.kv("style_type", "popup");
        builder.flush();
    }

    public final void reportDownloadPopUp(BdpAppContext appContext, String selectOption) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(selectOption, "selectOption");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selectOption:");
            sb.append(selectOption);
            BdpLogger.d("LaunchAppEventUtil", "reportDownloadPopUp", StringBuilderCache.release(sb));
        }
        Event.Builder builder = Event.builder("micro_app_call_app_download_pop_up", appContext, null, null);
        builder.kv("select_option", selectOption);
        builder.flush();
    }

    public final void reportLaunchPopUp(BdpAppContext baseAppContext, String selectOption) {
        Intrinsics.checkNotNullParameter(baseAppContext, "baseAppContext");
        Intrinsics.checkNotNullParameter(selectOption, "selectOption");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selectOption:");
            sb.append(selectOption);
            BdpLogger.d("LaunchAppEventUtil", "reportLaunchPopUp", StringBuilderCache.release(sb));
        }
        Event.Builder builder = Event.builder("micro_app_call_app_pop_up", baseAppContext, null, null);
        builder.kv("select_option", selectOption);
        builder.flush();
    }

    public final void mpComponentPullDownlaodClick(BdpAppContext appContext, boolean z, boolean z2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Event.Builder builder = Event.builder("mp_component_pull_download_click", appContext, null, null);
        builder.kv("style_type", "popup");
        if (z2) {
            str = "open";
        } else {
            str = "cancel";
        }
        builder.kv("click_type", str);
        if (z) {
            str2 = "pull_up";
        } else {
            str2 = "download";
        }
        builder.kv("action_type", str2);
        builder.flush();
    }

    public final void reportDownloadResult(BdpAppContext appContext, String resultType, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resultType:");
            sb.append(resultType);
            sb.append("errMsg:");
            sb.append(str);
            BdpLogger.d("LaunchAppEventUtil", "reportDownloadResult", StringBuilderCache.release(sb));
        }
        Event.Builder builder = Event.builder("micro_app_call_app_download_result", appContext, null, null);
        builder.kv("result_type", resultType);
        builder.kv("error_msg", str);
        builder.flush();
    }

    public final void reportInstallResult(BdpAppContext baseAppContext, String resultType, String str) {
        Intrinsics.checkNotNullParameter(baseAppContext, "baseAppContext");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resultType:");
            sb.append(resultType);
            sb.append("errMsg:");
            sb.append(str);
            BdpLogger.d("LaunchAppEventUtil", "reportInstallResult", StringBuilderCache.release(sb));
        }
        Event.Builder builder = Event.builder("micro_app_call_app_install_result", baseAppContext, null, null);
        builder.kv("result_type", resultType);
        builder.kv("error_msg", str);
        builder.flush();
    }

    public final void reportLaunchResult(BdpAppContext appContext, String resultType, String errMsg) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resultType:");
            sb.append(resultType);
            sb.append("errMsg:");
            sb.append(errMsg);
            BdpLogger.d("LaunchAppEventUtil", "reportLaunchResult", StringBuilderCache.release(sb));
        }
        Event.Builder builder = Event.builder("micro_app_call_app_result", appContext, null, null);
        builder.kv("result_type", resultType);
        builder.kv("error_msg", errMsg);
        builder.flush();
    }
}

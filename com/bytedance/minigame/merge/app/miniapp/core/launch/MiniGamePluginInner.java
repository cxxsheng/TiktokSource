package com.bytedance.minigame.merge.app.miniapp.core.launch;

import X.C472780IZd;
import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.core.IBdpPluginInstallListener;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.SafeBundle;
import com.tt.miniapp.process.manager.base.StartProcessKey;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS36S1400000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGamePluginInner {
    public static final MiniGamePluginInner INSTANCE = new MiniGamePluginInner();
    public static final AtomicBoolean sdkInit = new AtomicBoolean(false);

    public final void onPluginLoadFailed(Context context) throws InterruptedException, IOException {
        boolean z;
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("bdp_kill_game_process_when_plugin_load_failed");
        if (jSONObjectLIZIZ != null && !jSONObjectLIZIZ.optBoolean("enable", true)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            BdpLogger.w("MiniGamePluginInner", "application on create: ab not match");
            return;
        }
        String curProcessName = ProcessUtil.getCurProcessName(context);
        if (!ProcessUtil.isMiniGameProcess(context, curProcessName)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current process:");
        sb.append(curProcessName);
        sb.append(" plugin is not ready yet, kill!");
        BdpLogger.e("MiniGamePluginInner", StringBuilderCache.release(sb));
        ProcessUtil.killCurrentProcessActivityStack(context, curProcessName);
        ProcessUtil.killCurrentProcess(context);
    }

    public final void sdkInitOnPluginReady(SafeBundle safeBundle) {
        long j;
        if (sdkInit.compareAndSet(false, true)) {
            return;
        }
        DebugUtil.debug();
        String it = safeBundle.getString(StartProcessKey.EntryType.key, "miniappX_init");
        PreloadEntryType.Companion companion = PreloadEntryType.Companion;
        Intrinsics.checkNotNullExpressionValue(it, "it");
        PreloadEntryType preloadEntryTypeFrom = companion.from(it);
        String string = safeBundle.getString(StartProcessKey.PreloadId.key, "");
        Intrinsics.checkNotNullExpressionValue(string, "bundle.getString(StartPr…essKey.PreloadId.key, \"\")");
        String str = StartProcessKey.StartTime.key;
        synchronized (safeBundle) {
            j = safeBundle.a.getLong(str, 0L);
        }
        MiniGamePreload.childServiceCreated(preloadEntryTypeFrom, string, j, true, safeBundle.LIZ(StartProcessKey.TriggerProcessId.key, 0));
    }

    @JvmStatic
    public static final void loadPluginAsync(Context context, String trace, SafeBundle extra, IBdpPluginInstallListener iBdpPluginInstallListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(trace, "trace");
        Intrinsics.checkNotNullParameter(extra, "extra");
        BdpPluginService bdpPluginService = (BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class);
        if (bdpPluginService.isPluginReady(bdpPluginService.getMiniAppPluginName())) {
            INSTANCE.sdkInitOnPluginReady(extra);
            if (iBdpPluginInstallListener != null) {
                iBdpPluginInstallListener.onSuccess(bdpPluginService.getMiniAppPluginName(), false);
                return;
            }
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.trace(trace);
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onCPU();
        builder.runnable(new ALambdaS36S1400000_11(bdpPluginService, context, iBdpPluginInstallListener, trace, extra, 1));
        builder.build().start();
    }
}

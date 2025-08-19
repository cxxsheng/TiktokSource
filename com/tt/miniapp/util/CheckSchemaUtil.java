package com.tt.miniapp.util;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;

/* loaded from: classes4.dex */
public final class CheckSchemaUtil {
    public static final CheckSchemaUtil INSTANCE = new CheckSchemaUtil();

    @JvmStatic
    public static final void showSchemaCheckFailDialog(final String str, final String str2, final boolean z) {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.util.CheckSchemaUtil.showSchemaCheckFailDialog.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity currentActivity;
                final BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(str);
                if (appContextByAppId != null && (currentActivity = appContextByAppId.getCurrentActivity()) != null) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(currentActivity);
                    builder.setMessage(str2);
                    final boolean z2 = z;
                    builder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.util.CheckSchemaUtil.showSchemaCheckFailDialog.1.1
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            if (z2) {
                                ((LaunchScheduler) appContextByAppId.getService(LaunchScheduler.class)).tryFinishApp(1, ExitReason.OTHERS, "scheme invalidate");
                            }
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.create());
                }
            }
        });
    }
}

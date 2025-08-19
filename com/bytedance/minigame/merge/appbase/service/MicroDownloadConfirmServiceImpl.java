package com.bytedance.minigame.merge.appbase.service;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.dialog.ShortCutConfirmDialog;
import com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmListener;
import com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MicroDownloadConfirmServiceImpl extends MicroDownloadConfirmService {
    public ShortCutConfirmDialog dialog;

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmService
    public void dismiss() {
        ShortCutConfirmDialog shortCutConfirmDialog;
        ShortCutConfirmDialog shortCutConfirmDialog2 = this.dialog;
        if (shortCutConfirmDialog2 != null && shortCutConfirmDialog2.isShowing() && (shortCutConfirmDialog = this.dialog) != null) {
            shortCutConfirmDialog.dismiss();
        }
        this.dialog = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MicroDownloadConfirmServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.shortcut.MicroDownloadConfirmService
    public void checkMicroDownload(final String from, final MicroDownloadConfirmListener listener) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Runnable runnable = new Runnable() { // from class: com.bytedance.minigame.merge.appbase.service.MicroDownloadConfirmServiceImpl$checkMicroDownload$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ShortCutConfirmDialog shortCutConfirmDialog = this.this$0.dialog;
                if ((shortCutConfirmDialog == null || !shortCutConfirmDialog.isShowing()) && this.this$0.getAppContext().getCurrentActivity() != null) {
                    this.this$0.dialog = new ShortCutConfirmDialog(this.this$0.getAppContext(), listener, from);
                    ShortCutConfirmDialog shortCutConfirmDialog2 = this.this$0.dialog;
                    if (shortCutConfirmDialog2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shortCutConfirmDialog2);
                    }
                }
            }
        };
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
        } else {
            BdpPool.runOnMain(runnable);
        }
    }
}

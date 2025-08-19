package com.tt.miniapp.monitor.performance;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.Choreographer;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.debug.PerformanceService;
import com.tt.miniapp.monitor.performance.PerfMonitor;
import com.tt.miniapp.monitor.performance.dialog.MiniAppPerformanceDialogImpl;
import com.tt.miniapp.monitor.performance.task.FpsMonitorTask;

/* loaded from: classes4.dex */
public class MiniAppPerformanceDialog extends ContextService<MiniAppContext> {
    public MiniAppPerformanceDialogImpl mDialog;
    public FpsMonitorTask mFpsMonitorTask;
    public long sDownloadTime;
    public long sLaunchTime;
    public long sReRenderTime;
    public long sRenderTime;

    public interface IDismissCallback {
        void onDismiss();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void updatePerfDuration() {
        MiniAppPerformanceDialogImpl miniAppPerformanceDialogImpl = this.mDialog;
        if (miniAppPerformanceDialogImpl != null && miniAppPerformanceDialogImpl.isShowing()) {
            BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MiniAppPerformanceDialog miniAppPerformanceDialog = MiniAppPerformanceDialog.this;
                    MiniAppPerformanceDialogImpl miniAppPerformanceDialogImpl2 = miniAppPerformanceDialog.mDialog;
                    if (miniAppPerformanceDialogImpl2 != null) {
                        miniAppPerformanceDialogImpl2.updatePerformanceInfo(new MiniAppPerformanceDialogImpl.PerfUIEntity(Long.valueOf(miniAppPerformanceDialog.sLaunchTime), Long.valueOf(MiniAppPerformanceDialog.this.sDownloadTime), Long.valueOf(MiniAppPerformanceDialog.this.sRenderTime), Long.valueOf(MiniAppPerformanceDialog.this.sReRenderTime), null));
                    }
                }
            });
        }
    }

    public void dismissDialog() {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MiniAppPerformanceDialogImpl miniAppPerformanceDialogImpl = MiniAppPerformanceDialog.this.mDialog;
                if (miniAppPerformanceDialogImpl != null) {
                    miniAppPerformanceDialogImpl.dismiss();
                    MiniAppPerformanceDialog.this.mDialog = null;
                }
            }
        });
        ((PerformanceService) getAppContext().getService(PerformanceService.class)).closeDebugMode();
        FpsMonitorTask fpsMonitorTask = this.mFpsMonitorTask;
        if (fpsMonitorTask != null) {
            fpsMonitorTask.stopMonitor();
        }
        ((SwitchManager) getAppContext().getService(SwitchManager.class)).setPerformanceSwitchOn(false);
    }

    /* renamed from: com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ IDismissCallback val$callback;
        public final /* synthetic */ Activity val$currentActivity;

        @Override // java.lang.Runnable
        public void run() {
            String appId = MiniAppPerformanceDialog.this.getAppContext().getAppInfo().getAppId();
            MiniAppPerformanceDialogImpl miniAppPerformanceDialogImpl = MiniAppPerformanceDialog.this.mDialog;
            if (miniAppPerformanceDialogImpl != null && miniAppPerformanceDialogImpl.isShowing()) {
                MiniAppPerformanceDialog.this.mDialog.dismiss();
            }
            MiniAppPerformanceDialog miniAppPerformanceDialog = MiniAppPerformanceDialog.this;
            Activity activity = this.val$currentActivity;
            if (appId == null) {
                appId = "";
            }
            miniAppPerformanceDialog.mDialog = new MiniAppPerformanceDialogImpl(activity, R.style.microapp_i_transparentWindow, appId);
            PerformanceService performanceService = (PerformanceService) MiniAppPerformanceDialog.this.getAppContext().getService(PerformanceService.class);
            performanceService.addPerformanceMonitorListener(new PerfMonitorListener() { // from class: com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog.1.1
                @Override // com.tt.miniapp.monitor.performance.PerfMonitorListener
                public void onPerformanceMonitor(final PerformanceEntity performanceEntity, String str) {
                    BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog.1.1.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            MiniAppPerformanceDialogImpl miniAppPerformanceDialogImpl2 = MiniAppPerformanceDialog.this.mDialog;
                            if (miniAppPerformanceDialogImpl2 != null) {
                                miniAppPerformanceDialogImpl2.updatePerformanceInfo(MiniAppPerformanceDialogImpl.createUIEntity(performanceEntity));
                            }
                        }
                    });
                }
            });
            MiniAppPerformanceDialog miniAppPerformanceDialog2 = MiniAppPerformanceDialog.this;
            miniAppPerformanceDialog2.mFpsMonitorTask = new FpsMonitorTask(miniAppPerformanceDialog2.getAppContext(), Choreographer.getInstance(), 10, null);
            MiniAppPerformanceDialog.this.mFpsMonitorTask.setMonitorListener(new PerfMonitor.InnerPerformanceListener() { // from class: com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog.1.2
                @Override // com.tt.miniapp.monitor.performance.PerfMonitor.InnerPerformanceListener
                public void onPerfData(final Object obj) {
                    BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog.1.2.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            MiniAppPerformanceDialogImpl miniAppPerformanceDialogImpl2 = MiniAppPerformanceDialog.this.mDialog;
                            if (miniAppPerformanceDialogImpl2 != null) {
                                Object obj2 = obj;
                                if (obj2 instanceof PerformanceEntity.FpsInfo) {
                                    miniAppPerformanceDialogImpl2.updatePerformanceInfo(MiniAppPerformanceDialogImpl.createFpsUIEntity((PerformanceEntity.FpsInfo) obj2));
                                }
                            }
                        }
                    });
                }
            });
            performanceService.openDebugMode();
            MiniAppPerformanceDialog.this.mFpsMonitorTask.startMonitor(PerfMonitor.MonitorScene.DEFAULT);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(MiniAppPerformanceDialog.this.mDialog, new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.monitor.performance.MiniAppPerformanceDialog.1.3
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    AnonymousClass1.this.val$callback.onDismiss();
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(MiniAppPerformanceDialog.this.mDialog);
            ((SwitchManager) MiniAppPerformanceDialog.this.getAppContext().getService(SwitchManager.class)).setPerformanceSwitchOn(true);
            MiniAppPerformanceDialog.this.updatePerfDuration();
        }

        public AnonymousClass1(Activity activity, IDismissCallback iDismissCallback) {
            this.val$currentActivity = activity;
            this.val$callback = iDismissCallback;
        }
    }

    public void saveLaunchTime(long j) {
        this.sLaunchTime = j;
        updatePerfDuration();
    }

    public void saveReRenderTime(long j) {
        this.sReRenderTime = j;
        updatePerfDuration();
    }

    public void saveRenderTime(long j) {
        this.sRenderTime = j;
        updatePerfDuration();
    }

    public MiniAppPerformanceDialog(MiniAppContext miniAppContext) {
        super(miniAppContext);
        this.sLaunchTime = -1L;
        this.sDownloadTime = -1L;
        this.sRenderTime = -1L;
        this.sReRenderTime = -1L;
    }

    public void showPerformanceDialog(Context context, IDismissCallback iDismissCallback) {
        FragmentActivity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing()) {
            BdpPool.runOnMain(new AnonymousClass1(currentActivity, iDismissCallback));
        }
    }
}

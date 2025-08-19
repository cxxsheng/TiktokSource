package com.tt.miniapp.popup;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.dialog.BdpDialogFragment;
import com.tt.miniapp.popup.IPopupTask;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class BdpDialogFragmentPopupTask implements IPopupTask {
    public static final Companion Companion = new Companion();
    public final FragmentActivity activity;
    public final BdpDialogFragment dialogFragment;
    public boolean firstShow;
    public DialogInterface.OnDismissListener mOriginDismissListener;
    public OnPopupTaskDismissListener mServiceDismissListener;
    public final int priority;
    public long timestamp;

    public static final class Companion {
    }

    @Override // com.tt.miniapp.popup.IPopupTask
    public boolean getFirstShow() {
        return this.firstShow;
    }

    @Override // com.tt.miniapp.popup.IPopupTask
    public int getPriority() {
        return this.priority;
    }

    @Override // com.tt.miniapp.popup.IPopupTask
    public long getTimestamp() {
        return this.timestamp;
    }

    @Override // com.tt.miniapp.popup.IPopupTask
    public void onHide() {
        Dialog dialog = this.dialogFragment.getDialog();
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // com.tt.miniapp.popup.IPopupTask
    public boolean isShowing() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Dialog dialog = this.dialogFragment.getDialog();
        if (dialog == null || !dialog.isShowing() || (window = dialog.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || !viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isShown()) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.popup.IPopupTask
    public final void onShow() {
        if (getFirstShow()) {
            handleDismissListener(this.dialogFragment);
        }
        try {
            onDialogShow(getFirstShow());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.po.bdp96", "os", "java/lang/Throwable", ProfileManager.VERSION);
            callDismiss(this.dialogFragment.getDialog());
            BdpLogger.e("bdp.popup.task.bdp-dialog-fragment", "onDialogShow error", th);
        }
    }

    @Override // com.tt.miniapp.popup.IPopupTask
    public void setFirstShow(boolean z) {
        this.firstShow = z;
    }

    @Override // com.tt.miniapp.popup.IPopupTask
    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    @Override // com.tt.miniapp.popup.IPopupTask
    public final void bindServiceListener(OnPopupTaskDismissListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mServiceDismissListener = listener;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    public int compareTo(IPopupTask iPopupTask) {
        return IPopupTask.DefaultImpls.compareTo(this, iPopupTask);
    }

    private final void handleDismissListener(final BdpDialogFragment bdpDialogFragment) {
        this.mOriginDismissListener = bdpDialogFragment.getCustomDismissListener();
        bdpDialogFragment.setCustomDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tt.miniapp.popup.BdpDialogFragmentPopupTask.handleDismissListener.1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BdpDialogFragmentPopupTask.this.callDismiss(bdpDialogFragment.getDialog());
            }
        });
    }

    public void onDialogShow(boolean z) {
        if (z) {
            this.dialogFragment.show(this.activity.getSupportFragmentManager(), "");
            return;
        }
        Dialog dialog = this.dialogFragment.getDialog();
        if (dialog == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
    }

    public final void callDismiss(Dialog dialog) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setVisibility(0);
        }
        OnPopupTaskDismissListener onPopupTaskDismissListener = this.mServiceDismissListener;
        if (onPopupTaskDismissListener != null) {
            onPopupTaskDismissListener.onTaskDismiss(this);
        }
        DialogInterface.OnDismissListener onDismissListener = this.mOriginDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    public BdpDialogFragmentPopupTask(BdpDialogFragment dialogFragment, FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.dialogFragment = dialogFragment;
        this.activity = activity;
        this.priority = i;
        this.firstShow = true;
    }
}

package com.tt.miniapp.dialog;

import X.C1254720ieB;
import X.C1261570ipE;
import X.C818860VxZ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class NoLeakDialog extends Dialog {
    public DialogInterface.OnCancelListener mCancelListener;
    public DialogInterface.OnDismissListener mDismissListener;
    public Handler mHandler;
    public ListenerHandlerCallback mHandlerCallback;

    public void com_tt_miniapp_dialog_NoLeakDialog__hide$___twin___() {
        super.hide();
    }

    public void com_tt_miniapp_dialog_NoLeakDialog__onStart$___twin___() {
        INVOKESPECIAL_com_tt_miniapp_dialog_NoLeakDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_tt_miniapp_dialog_NoLeakDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_tt_miniapp_dialog_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_tt_miniapp_dialog_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_tt_miniapp_dialog_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public DialogInterface.OnCancelListener getOnCancelListener() {
        return this.mCancelListener;
    }

    public DialogInterface.OnDismissListener getOnDismissListener() {
        return this.mDismissListener;
    }

    private void init() {
        this.mHandlerCallback = new ListenerHandlerCallback(this);
        BdpHandler bdpHandler = new BdpHandler(this.mHandlerCallback);
        QmiHandler.setName2(bdpHandler, "NoLeakDialog_init_mHandler");
        this.mHandler = bdpHandler;
    }

    public static final class ListenerHandlerCallback implements Handler.Callback {
        public WeakReference<DialogInterface> mDialog;
        public WeakReference<DialogInterface.OnCancelListener> mOnCancelListenerRef;
        public WeakReference<DialogInterface.OnDismissListener> mOnDismissListenerRef;

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                return com_tt_miniapp_dialog_NoLeakDialog$ListenerHandlerCallback_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public ListenerHandlerCallback(DialogInterface dialogInterface) {
            this.mDialog = new WeakReference<>(dialogInterface);
        }

        public void setCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            if (onCancelListener == null) {
                this.mOnCancelListenerRef = null;
            } else {
                this.mOnCancelListenerRef = new WeakReference<>(onCancelListener);
            }
        }

        public void setDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            if (onDismissListener == null) {
                this.mOnDismissListenerRef = null;
            } else {
                this.mOnDismissListenerRef = new WeakReference<>(onDismissListener);
            }
        }

        public boolean com_tt_miniapp_dialog_NoLeakDialog$ListenerHandlerCallback_fork_by_async_handleMessage(Message message) {
            DialogInterface.OnDismissListener onDismissListener;
            DialogInterface.OnCancelListener onCancelListener;
            int i = message.what;
            if (i != 67) {
                if (i != 68) {
                    return false;
                }
                WeakReference<DialogInterface.OnCancelListener> weakReference = this.mOnCancelListenerRef;
                if (weakReference != null && (onCancelListener = weakReference.get()) != null) {
                    onCancelListener.onCancel(this.mDialog.get());
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("NoLeakDialog", "NoLeak: onCancel");
                    }
                }
                return true;
            }
            WeakReference<DialogInterface.OnDismissListener> weakReference2 = this.mOnDismissListenerRef;
            if (weakReference2 != null && (onDismissListener = weakReference2.get()) != null) {
                onDismissListener.onDismiss(this.mDialog.get());
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d("NoLeakDialog", "NoLeak: onDismiss");
                }
            }
            return true;
        }
    }

    public static void INVOKESPECIAL_com_tt_miniapp_dialog_NoLeakDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_tt_miniapp_dialog_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(NoLeakDialog noLeakDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(noLeakDialog, false);
        }
        noLeakDialog.com_tt_miniapp_dialog_NoLeakDialog__hide$___twin___();
    }

    public static void com_tt_miniapp_dialog_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(NoLeakDialog noLeakDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(noLeakDialog, true);
        }
        noLeakDialog.com_tt_miniapp_dialog_NoLeakDialog__onStart$___twin___();
    }

    public static void com_tt_miniapp_dialog_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(NoLeakDialog noLeakDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(noLeakDialog, false);
        }
        noLeakDialog.com_tt_miniapp_dialog_NoLeakDialog__onStop$___twin___();
    }

    public NoLeakDialog(Context context) {
        super(context);
        init();
    }

    public static DialogInterface.OnDismissListener tryGetDismissListener(Dialog dialog) {
        if (dialog == null) {
            return null;
        }
        if (dialog instanceof NoLeakDialog) {
            return ((NoLeakDialog) dialog).getOnDismissListener();
        }
        try {
            Object obj = Dialog.class.getField("mDismissMessage").get(dialog);
            if (!(obj instanceof Message)) {
                return null;
            }
            Object obj2 = ((Message) obj).obj;
            if (!(obj2 instanceof DialogInterface.OnDismissListener)) {
                return null;
            }
            return (DialogInterface.OnDismissListener) obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.di.nol", "trgdislis", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        this.mCancelListener = onCancelListener;
        Handler handler = this.mHandler;
        if (handler != null && this.mHandlerCallback != null) {
            if (onCancelListener != null) {
                Message messageObtain = Message.obtain(handler, 68);
                this.mHandlerCallback.setCancelListener(onCancelListener);
                setCancelMessage(messageObtain);
                return;
            } else {
                this.mHandlerCallback.setCancelListener(null);
                setCancelMessage(null);
                return;
            }
        }
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mDismissListener = onDismissListener;
        if (this.mHandler != null && this.mHandlerCallback != null) {
            if (onDismissListener != null) {
                this.mHandlerCallback.setDismissListener(onDismissListener);
                setDismissMessage(Message.obtain(this.mHandler, 67));
                return;
            } else {
                this.mHandlerCallback.setDismissListener(null);
                setDismissMessage(null);
                return;
            }
        }
        INVOKESPECIAL_com_tt_miniapp_dialog_NoLeakDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, onDismissListener);
    }

    public NoLeakDialog(Context context, int i) {
        super(context, i);
        init();
    }

    public static void INVOKESPECIAL_com_tt_miniapp_dialog_NoLeakDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        super.setOnDismissListener(onDismissListener);
    }

    public NoLeakDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        init();
    }
}

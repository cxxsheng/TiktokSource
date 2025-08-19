package com.ss.android.ugc.aweme.hamlet.impl.screenshot;

import X.C0WOI;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C818860VxZ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class NoLeakDialog extends Dialog {
    public DialogInterface.OnCancelListener mCancelListener;
    public DialogInterface.OnDismissListener mDismissListener;
    public Handler mHandler;
    public C0WOI mHandlerCallback;

    public void com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public DialogInterface.OnCancelListener getOnCancelListener() {
        return this.mCancelListener;
    }

    public DialogInterface.OnDismissListener getOnDismissListener() {
        return this.mDismissListener;
    }

    private void init() {
        this.mHandlerCallback = new C0WOI(this);
        TransmitHandler transmitHandler = new TransmitHandler(this.mHandlerCallback);
        QmiHandler.setName2(transmitHandler, "NoLeakDialog_init_mHandler");
        this.mHandler = transmitHandler;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(NoLeakDialog noLeakDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(noLeakDialog, false);
        }
        noLeakDialog.com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(NoLeakDialog noLeakDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(noLeakDialog, true);
        }
        noLeakDialog.com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(NoLeakDialog noLeakDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(noLeakDialog, false);
        }
        noLeakDialog.com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog__onStop$___twin___();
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.scr.nol", "trgdislis", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // android.app.Dialog
    public void setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        C0WOI c0woi;
        this.mCancelListener = onCancelListener;
        Handler handler = this.mHandler;
        if (handler != null && (c0woi = this.mHandlerCallback) != null) {
            if (onCancelListener != null) {
                Message messageObtain = Message.obtain(handler, 68);
                C0WOI c0woi2 = this.mHandlerCallback;
                c0woi2.getClass();
                c0woi2.b = new WeakReference<>(onCancelListener);
                setCancelMessage(messageObtain);
                return;
            }
            c0woi.b = null;
            setCancelMessage(null);
            return;
        }
        super.setOnCancelListener(onCancelListener);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        C0WOI c0woi;
        this.mDismissListener = onDismissListener;
        if (this.mHandler != null && (c0woi = this.mHandlerCallback) != null) {
            if (onDismissListener != null) {
                c0woi.getClass();
                c0woi.c = new WeakReference<>(onDismissListener);
                setDismissMessage(Message.obtain(this.mHandler, 67));
                return;
            } else {
                c0woi.c = null;
                setDismissMessage(null);
                return;
            }
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, onDismissListener);
    }

    public NoLeakDialog(Context context, int i) {
        super(context, i);
        init();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_hamlet_impl_screenshot_NoLeakDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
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

package com.ss.android.ugc.aweme.shortvideo.ui;

import X.C0JUE;
import X.C1261570ipE;
import X.C818860VxZ;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BlankNoFocusNoTouchDialog extends Dialog {
    public static final C0JUE Companion = new Object() { // from class: X.0JUE
    };
    public final Activity activity;

    public void com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BlankNoFocusNoTouchDialog blankNoFocusNoTouchDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(blankNoFocusNoTouchDialog, false);
        }
        blankNoFocusNoTouchDialog.com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BlankNoFocusNoTouchDialog blankNoFocusNoTouchDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(blankNoFocusNoTouchDialog, true);
        }
        blankNoFocusNoTouchDialog.com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BlankNoFocusNoTouchDialog blankNoFocusNoTouchDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(blankNoFocusNoTouchDialog, false);
        }
        blankNoFocusNoTouchDialog.com_ss_android_ugc_aweme_shortvideo_ui_BlankNoFocusNoTouchDialog__onStop$___twin___();
    }

    @JvmStatic
    public static final BlankNoFocusNoTouchDialog show(Context context) {
        Companion.getClass();
        if (context != null && (context instanceof Activity) && !((Activity) context).isFinishing()) {
            BlankNoFocusNoTouchDialog blankNoFocusNoTouchDialog = new BlankNoFocusNoTouchDialog(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(blankNoFocusNoTouchDialog);
            return blankNoFocusNoTouchDialog;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlankNoFocusNoTouchDialog(Context context) {
        Activity activity;
        super(context, R.style.Theme);
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        this.activity = activity;
        Window window = getWindow();
        requestWindowFeature(1);
        Intrinsics.checkNotNull(window);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
        window.setBackgroundDrawableResource(R.color.transparent);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        attributes.dimAmount = 0.0f;
        window.setAttributes(attributes);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        MotionEvent motionEventObtain = MotionEvent.obtain(event.getDownTime(), event.getEventTime(), event.getAction(), event.getRawX(), event.getRawY(), event.getPressure(), event.getSize(), event.getMetaState(), event.getXPrecision(), event.getYPrecision(), event.getDeviceId(), event.getEdgeFlags());
        try {
        } catch (Exception e) {
            e = e;
        }
        if (!super.onTouchEvent(event)) {
            try {
                Activity activity = this.activity;
                if (activity != null) {
                    if (activity.dispatchTouchEvent(motionEventObtain)) {
                        return true;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.bla7", "otoe", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
            return false;
        }
        return true;
    }
}

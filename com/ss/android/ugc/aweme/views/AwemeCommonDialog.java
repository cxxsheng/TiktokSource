package com.ss.android.ugc.aweme.views;

import X.C1261570ipE;
import X.C2255001D7v;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;

/* loaded from: classes44.dex */
public class AwemeCommonDialog extends Dialog {
    public C2255001D7v builder;
    public View.OnClickListener dismissOnClickListener;
    public ImageView imgContent;
    public ViewGroup rootView;
    public TextView txtCaution;
    public TextView txtDesc;
    public TextView txtNo;
    public TextView txtSubTitle;
    public TextView txtTitle;
    public TextView txtYes;

    public void com_ss_android_ugc_aweme_views_AwemeCommonDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_views_AwemeCommonDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_views_AwemeCommonDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_views_AwemeCommonDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_views_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_views_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_views_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void setBuilder(C2255001D7v c2255001D7v) {
        this.builder = c2255001D7v;
    }

    public AwemeCommonDialog(Context context) {
        super(context, R.style.__res_0x7f120946);
        this.dismissOnClickListener = new ACListenerS40S0100000_2(this, 4372);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_views_AwemeCommonDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_views_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AwemeCommonDialog awemeCommonDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(awemeCommonDialog, false);
        }
        awemeCommonDialog.com_ss_android_ugc_aweme_views_AwemeCommonDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_views_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AwemeCommonDialog awemeCommonDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(awemeCommonDialog, true);
        }
        awemeCommonDialog.com_ss_android_ugc_aweme_views_AwemeCommonDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_views_AwemeCommonDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AwemeCommonDialog awemeCommonDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(awemeCommonDialog, false);
        }
        awemeCommonDialog.com_ss_android_ugc_aweme_views_AwemeCommonDialog__onStop$___twin___();
    }

    public void setLeftButtonListener(View.OnClickListener onClickListener) {
        C2255001D7v c2255001D7v = this.builder;
        if (c2255001D7v != null) {
            c2255001D7v.LJIIIIZZ = onClickListener;
            return;
        }
        throw new IllegalStateException("You must init Builder first !");
    }

    public void setRightButtonListener(View.OnClickListener onClickListener) {
        C2255001D7v c2255001D7v = this.builder;
        if (c2255001D7v != null) {
            c2255001D7v.LJIIIZ = onClickListener;
            return;
        }
        throw new IllegalStateException("You must init Builder first !");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x018f  */
    @Override // android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.views.AwemeCommonDialog.onCreate(android.os.Bundle):void");
    }
}

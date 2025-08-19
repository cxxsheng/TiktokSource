package com.ss.android.ugc.aweme.tools.infini.im.ui;

import X.C049L;
import X.C058N;
import X.C05NT;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.tools.infini.im.ui.SaveLocalProgressDialogForNoteInEditPage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class SaveLocalProgressDialogForNoteInEditPage extends Dialog implements DialogInterface.OnKeyListener {
    public static final C05NT Companion = new Object() { // from class: X.05NT
    };
    public final Activity activity;
    public RelativeLayout close;
    public C058N closeListener;
    public TextView progressText;
    public ImageView spinner;
    public final C049L spinnerDrawable;

    public void com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final void initView() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.c_x_res_0x7f0a19ab);
        ImageView imageView = null;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS40S0100000_2(this, 4268));
        } else {
            relativeLayout = null;
        }
        this.close = relativeLayout;
        ImageView imageView2 = (ImageView) findViewById(R.id.kif);
        if (imageView2 != null) {
            imageView2.setImageDrawable(this.spinnerDrawable);
            imageView = imageView2;
        }
        this.spinner = imageView;
        this.progressText = (TextView) findViewById(R.id.xwy);
    }

    public final void setCloseListener(C058N closeListener) {
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        this.closeListener = closeListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SaveLocalProgressDialogForNoteInEditPage saveLocalProgressDialogForNoteInEditPage) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(saveLocalProgressDialogForNoteInEditPage, false);
        }
        saveLocalProgressDialogForNoteInEditPage.com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SaveLocalProgressDialogForNoteInEditPage saveLocalProgressDialogForNoteInEditPage) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(saveLocalProgressDialogForNoteInEditPage, true);
        }
        saveLocalProgressDialogForNoteInEditPage.com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SaveLocalProgressDialogForNoteInEditPage saveLocalProgressDialogForNoteInEditPage) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(saveLocalProgressDialogForNoteInEditPage, false);
        }
        saveLocalProgressDialogForNoteInEditPage.com_ss_android_ugc_aweme_tools_infini_im_ui_SaveLocalProgressDialogForNoteInEditPage__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        setContentView(R.layout.__res_0x7f0d0baf);
        initView();
    }

    public final void startLoading(final int i, final String progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        TimonTransmit.android_app_Activity_runOnUiThread(this.activity, new Runnable() { // from class: X.05NS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.a);
                this.a.updateLoading(i, progress);
            }
        });
    }

    public final void updateLoading(final int i, final String progress) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        TimonTransmit.android_app_Activity_runOnUiThread(this.activity, new Runnable() { // from class: X.05NP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C049L c049l = this.a.spinnerDrawable;
                c049l.LIZIZ = i;
                c049l.invalidateSelf();
                TextView textView = this.a.progressText;
                if (textView != null) {
                    textView.setText(progress);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SaveLocalProgressDialogForNoteInEditPage(Activity activity, int i) {
        super(activity, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.spinnerDrawable = new C049L();
    }

    public final void finishLoading(int i, String progress, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(progress, "progress");
        updateLoading(i, progress);
        ImageView imageView = this.spinner;
        if (imageView != null) {
            TimonTransmit.android_view_View_postDelayed(imageView, new Runnable() { // from class: X.05NQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final SaveLocalProgressDialogForNoteInEditPage saveLocalProgressDialogForNoteInEditPage = this.a;
                    Activity activity = saveLocalProgressDialogForNoteInEditPage.activity;
                    final Function0<Unit> function02 = function0;
                    TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.05NR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                            if (!saveLocalProgressDialogForNoteInEditPage.activity.isFinishing()) {
                                saveLocalProgressDialogForNoteInEditPage.dismiss();
                            }
                        }
                    });
                }
            }, 200L);
        }
    }
}

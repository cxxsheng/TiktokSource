package com.ss.android.ugc.aweme.account.ui.dialog;

import X.C0XNL;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AfterLoginWithoutImgDialog extends Dialog implements View.OnClickListener {
    public View.OnClickListener btnClick;
    public final String btnText;
    public final String description;
    public TextView descriptionView;
    public TextView dialogBtn;
    public final String imgUrl;
    public AvatarImageView imgView;
    public final String subTitle;
    public TextView subTitleView;
    public final String title;
    public TextView titleView;

    public void com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog__onClick$___twin___(View view) {
        View.OnClickListener onClickListener = this.btnClick;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public final void setClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.btnClick = clickListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AfterLoginWithoutImgDialog afterLoginWithoutImgDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(afterLoginWithoutImgDialog, false);
        }
        afterLoginWithoutImgDialog.com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AfterLoginWithoutImgDialog afterLoginWithoutImgDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(afterLoginWithoutImgDialog, true);
        }
        afterLoginWithoutImgDialog.com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AfterLoginWithoutImgDialog afterLoginWithoutImgDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(afterLoginWithoutImgDialog, false);
        }
        afterLoginWithoutImgDialog.com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean z;
        int i;
        int i2;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d038e);
        View viewFindViewById = findViewById(R.id.eny);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleView = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f3__res_0x7f0a2b75);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.subTitleView = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f3c);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.imgView = (AvatarImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f23);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.descriptionView = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.d4c);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.dialogBtn = (TextView) viewFindViewById5;
        TextView textView = this.titleView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView = null;
        }
        textView.setText(this.title);
        TextView textView3 = this.titleView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            textView3 = null;
        }
        String str = this.title;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        textView3.setVisibility(i);
        TextView textView4 = this.subTitleView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitleView");
            textView4 = null;
        }
        textView4.setText(this.subTitle);
        TextView textView5 = this.subTitleView;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitleView");
            textView5 = null;
        }
        String str2 = this.subTitle;
        if (str2 != null && str2.length() != 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView5.setVisibility(i2);
        if (!TextUtils.isEmpty(this.description) && !TextUtils.isEmpty(this.imgUrl)) {
            TextView textView6 = this.descriptionView;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descriptionView");
                textView6 = null;
            }
            textView6.setVisibility(0);
            AvatarImageView avatarImageView = this.imgView;
            if (avatarImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgView");
                avatarImageView = null;
            }
            avatarImageView.setVisibility(0);
            TextView textView7 = this.descriptionView;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descriptionView");
                textView7 = null;
            }
            textView7.setText(this.description);
            AvatarImageView avatarImageView2 = this.imgView;
            if (avatarImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgView");
                avatarImageView2 = null;
            }
            FrescoHelper.bindImage((RemoteImageView) avatarImageView2, this.imgUrl);
        } else {
            TextView textView8 = this.descriptionView;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("descriptionView");
                textView8 = null;
            }
            textView8.setVisibility(8);
            AvatarImageView avatarImageView3 = this.imgView;
            if (avatarImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imgView");
                avatarImageView3 = null;
            }
            avatarImageView3.setVisibility(8);
        }
        TextView textView9 = this.dialogBtn;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogBtn");
            textView9 = null;
        }
        textView9.setText(this.btnText);
        TextView textView10 = this.dialogBtn;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogBtn");
        } else {
            textView2 = textView10;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AfterLoginWithoutImgDialog afterLoginWithoutImgDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(afterLoginWithoutImgDialog, view);
        } else {
            OperateMonitor.onClick(view, afterLoginWithoutImgDialog.getClass().getName());
            com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(afterLoginWithoutImgDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AfterLoginWithoutImgDialog afterLoginWithoutImgDialog, View view) {
        String simpleName;
        afterLoginWithoutImgDialog.com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(afterLoginWithoutImgDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ui.di.AfterLoginWithoutImgDialog", "com_ss_android_ugc_aweme_account_ui_dialog_AfterLoginWithoutImgDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AfterLoginWithoutImgDialog(Context context, String str, String str2, String str3, String str4, String str5) {
        super(context, R.style.__res_0x7f120632);
        Intrinsics.checkNotNullParameter(context, "context");
        this.title = str;
        this.subTitle = str2;
        this.imgUrl = str3;
        this.btnText = str4;
        this.description = str5;
    }
}

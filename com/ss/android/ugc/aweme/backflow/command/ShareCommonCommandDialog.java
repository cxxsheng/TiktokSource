package com.ss.android.ugc.aweme.backflow.command;

import X.C0XNL;
import X.C1261570ipE;
import X.C3059010k;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.views.ReportTextView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ShareCommonCommandDialog extends Dialog implements View.OnClickListener {
    public final String command;
    public final String desStr;
    public View.OnClickListener dismissListener;
    public View.OnClickListener goListener;
    public final String subHeadStr;
    public final String tag;
    public final String titleStr;
    public final String type;

    public void com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final String getCommand() {
        return this.command;
    }

    public final String getDesStr() {
        return this.desStr;
    }

    public final String getSubHeadStr() {
        return this.subHeadStr;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitleStr() {
        return this.titleStr;
    }

    public final String getType() {
        return this.type;
    }

    private final void initView() {
        ((TextView) findViewById(R.id.tv_title)).setText(this.titleStr);
        ((TextView) findViewById(R.id._13__res_0x7f0ab684)).setText(this.desStr);
        TextView textView = (TextView) findViewById(R.id.uvg);
        String str = this.subHeadStr;
        if (str != null && str.length() != 0) {
            textView.setText(this.subHeadStr);
        } else {
            Intrinsics.checkNotNull(textView);
            UtilityKotlinExtentionsKt.setVisibilityGone(textView);
        }
        ((SimpleDraweeView) findViewById(R.id.fca)).setActualImageResource(R.drawable.__res_0x7f08597c);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cjk), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.sj3), this);
        if (!C3059010k.LIZ()) {
            View viewFindViewById = findViewById(R.id.v3a);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            UtilityKotlinExtentionsKt.setVisibilityGone(viewFindViewById);
        }
        ((ReportTextView) findViewById(R.id.v3a)).LJJ(this, this.type, this.tag, this.command, null, null);
    }

    public final void setDismissListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dismissListener = listener;
    }

    public final void setOpenListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.goListener = listener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ShareCommonCommandDialog shareCommonCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareCommonCommandDialog, false);
        }
        shareCommonCommandDialog.com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ShareCommonCommandDialog shareCommonCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareCommonCommandDialog, true);
        }
        shareCommonCommandDialog.com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ShareCommonCommandDialog shareCommonCommandDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(shareCommonCommandDialog, false);
        }
        shareCommonCommandDialog.com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d336a);
        setCanceledOnTouchOutside(false);
        initView();
    }

    public void com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() == R.id.cjk) {
            View.OnClickListener onClickListener = this.dismissListener;
            if (onClickListener != null) {
                onClickListener.onClick(v);
            }
            dismiss();
        }
        if (v.getId() == R.id.sj3) {
            View.OnClickListener onClickListener2 = this.goListener;
            if (onClickListener2 != null) {
                onClickListener2.onClick(v);
            }
            dismiss();
        }
    }

    public static void com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ShareCommonCommandDialog shareCommonCommandDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(shareCommonCommandDialog, view);
        } else {
            OperateMonitor.onClick(view, shareCommonCommandDialog.getClass().getName());
            com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(shareCommonCommandDialog, view);
        }
    }

    public static void com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ShareCommonCommandDialog shareCommonCommandDialog, View view) {
        String simpleName;
        shareCommonCommandDialog.com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(shareCommonCommandDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.ShareCommonCommandDialog", "com_ss_android_ugc_aweme_backflow_command_ShareCommonCommandDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommonCommandDialog(Context context, String titleStr, String desStr, String str, String type, String tag, String command) {
        super(context, R.style.__res_0x7f120946);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(titleStr, "titleStr");
        Intrinsics.checkNotNullParameter(desStr, "desStr");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(command, "command");
        this.titleStr = titleStr;
        this.desStr = desStr;
        this.subHeadStr = str;
        this.type = type;
        this.tag = tag;
        this.command = command;
    }
}

package com.bytedance.oscar.channel;

import X.C0WH0;
import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.channel.model.ServerCmd;
import com.bytedance.oscar.channel.model.ServerCmdData;
import com.bytedance.oscar.common.screen.ScreenUtils;
import com.bytedance.oscar.logger.LLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LoadingDialog extends Dialog {
    public static final C0WH0 Companion = new Object() { // from class: X.0WH0
    };
    public View rootView;
    public final String text;

    public void com_bytedance_oscar_channel_LoadingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_oscar_channel_LoadingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_oscar_channel_LoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_oscar_channel_LoadingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_oscar_channel_LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_oscar_channel_LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_oscar_channel_LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public static void INVOKESPECIAL_com_bytedance_oscar_channel_LoadingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_oscar_channel_LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LoadingDialog loadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(loadingDialog, false);
        }
        loadingDialog.com_bytedance_oscar_channel_LoadingDialog__hide$___twin___();
    }

    public static void com_bytedance_oscar_channel_LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LoadingDialog loadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(loadingDialog, true);
        }
        loadingDialog.com_bytedance_oscar_channel_LoadingDialog__onStart$___twin___();
    }

    public static void com_bytedance_oscar_channel_LoadingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LoadingDialog loadingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(loadingDialog, false);
        }
        loadingDialog.com_bytedance_oscar_channel_LoadingDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        String caseVersion;
        WindowManager.LayoutParams attributes;
        ServerCmdData data;
        ServerCmdData data2;
        TextView textView;
        String caseId;
        ServerCmdData data3;
        TextView textView2;
        String caseVersion2;
        ServerCmdData data4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView3;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        String caseId2 = null;
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d2776, null);
        this.rootView = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwNpe();
        }
        setContentView(viewInflate);
        setCanceledOnTouchOutside(false);
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag("ignore_window");
        }
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.drawable.__res_0x7f080ee5);
        }
        View view = this.rootView;
        if (view != null && (textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xns)) != null) {
            textView3.setText(this.text);
        }
        View view2 = this.rootView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.d5y)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1165));
        }
        View view3 = this.rootView;
        if (view3 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1uz_res_0x7f0ab50e)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CaseVersion:");
            CmdManager.LJJI.getClass();
            ServerCmd serverCmd = CmdManager.LIZIZ;
            if (serverCmd != null && (data4 = serverCmd.getData()) != null) {
                caseVersion2 = data4.getCaseVersion();
            } else {
                caseVersion2 = null;
            }
            sb.append(caseVersion2);
            textView2.setText(StringBuilderCache.release(sb));
        }
        View view4 = this.rootView;
        if (view4 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._1uy_res_0x7f0ab50d)) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CaseID:");
            CmdManager.LJJI.getClass();
            ServerCmd serverCmd2 = CmdManager.LIZIZ;
            if (serverCmd2 != null && (data3 = serverCmd2.getData()) != null) {
                caseId = data3.getCaseId();
            } else {
                caseId = null;
            }
            sb2.append(caseId);
            textView.setText(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CaseVersion:");
        CmdManager.LJJI.getClass();
        ServerCmd serverCmd3 = CmdManager.LIZIZ;
        if (serverCmd3 != null && (data2 = serverCmd3.getData()) != null) {
            caseVersion = data2.getCaseVersion();
        } else {
            caseVersion = null;
        }
        sb3.append(caseVersion);
        LLog.LIZIZ("LoadingDialog", StringBuilderCache.release(sb3), new Object[0]);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("CaseID:");
        ServerCmd serverCmd4 = CmdManager.LIZIZ;
        if (serverCmd4 != null && (data = serverCmd4.getData()) != null) {
            caseId2 = data.getCaseId();
        }
        sb4.append(caseId2);
        LLog.LIZIZ("LoadingDialog", StringBuilderCache.release(sb4), new Object[0]);
        Window window3 = getWindow();
        if (window3 != null && (attributes = window3.getAttributes()) != null) {
            int iLJ = ScreenUtils.LJ();
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            attributes.width = iLJ - ((int) (30 * resources.getDisplayMetrics().density));
        }
    }

    public LoadingDialog(Context context, String str) {
        super(context);
        this.text = str;
    }

    public final void updateState(String str, boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        TextView textView;
        View view = this.rootView;
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xns)) != null) {
            textView.setText(str);
        }
        View view2 = this.rootView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pf1)) != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }
}

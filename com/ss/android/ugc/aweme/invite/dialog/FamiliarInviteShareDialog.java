package com.ss.android.ugc.aweme.invite.dialog;

import X.C1261570ipE;
import X.C2247561CrH;
import X.C818860VxZ;
import X.InterfaceC1245004nF;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.invite.model.FamiliarInviteShareConfig;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FamiliarInviteShareDialog extends Dialog {
    public ViewGroup channelLayout;
    public ImageView imgClose;
    public FamiliarInviteShareConfig mConfig;
    public TextView txtCommand;
    public TextView txtShareQRCode;
    public TextView txtTitle;

    public void com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void shareQRCode() {
        dismiss();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FamiliarInviteShareDialog_shareQRCode_handler");
        transmitHandler.postDelayed(new Runnable() { // from class: X.15rj
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 259
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20694815rj.run():void");
            }
        }, 200L);
    }

    private final void inflateChannels() {
        List<InterfaceC1245004nF> list;
        ViewGroup viewGroup;
        FamiliarInviteShareConfig familiarInviteShareConfig;
        List<InterfaceC1245004nF> list2;
        ViewGroup.LayoutParams marginLayoutParams;
        FamiliarInviteShareConfig familiarInviteShareConfig2 = this.mConfig;
        if (familiarInviteShareConfig2 != null && (list = familiarInviteShareConfig2.LJII) != null && !list.isEmpty() && (viewGroup = this.channelLayout) != null && (familiarInviteShareConfig = this.mConfig) != null && (list2 = familiarInviteShareConfig.LJII) != null) {
            for (InterfaceC1245004nF interfaceC1245004nF : list2) {
                View view = interfaceC1245004nF.getView(viewGroup.getContext());
                if (view == null || (marginLayoutParams = view.getLayoutParams()) == null) {
                    marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                }
                ViewGroup viewGroup2 = this.channelLayout;
                if (viewGroup2 != null && viewGroup2.getChildCount() > 0 && (marginLayoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    ((ViewGroup.MarginLayoutParams) marginLayoutParams).topMargin = (int) UIUtils.dip2Px(viewGroup.getContext(), 4.0f);
                }
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(this, interfaceC1245004nF, viewGroup, 105));
                }
                ViewGroup viewGroup3 = this.channelLayout;
                if (viewGroup3 != null) {
                    viewGroup3.addView(view, marginLayoutParams);
                }
            }
        }
    }

    private final void initView() throws Resources.NotFoundException {
        String str;
        String str2;
        CharSequence text;
        this.imgClose = (ImageView) findViewById(R.id.li8);
        this.txtTitle = (TextView) findViewById(R.id._3og_res_0x7f0ac0a3);
        this.txtCommand = (TextView) findViewById(R.id._3nt_res_0x7f0ac088);
        this.channelLayout = (ViewGroup) findViewById(R.id.db9);
        ImageView imageView = this.imgClose;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 3001));
        }
        TextView textView = this.txtTitle;
        if (textView != null) {
            FamiliarInviteShareConfig familiarInviteShareConfig = this.mConfig;
            if (familiarInviteShareConfig == null || (text = familiarInviteShareConfig.LIZ) == null) {
                text = textView.getContext().getResources().getText(R.string.__res_0x7f112e04);
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            }
            textView.setText(text);
        }
        TextView textView2 = this.txtCommand;
        if (textView2 != null) {
            FamiliarInviteShareConfig familiarInviteShareConfig2 = this.mConfig;
            if (familiarInviteShareConfig2 == null || (str2 = familiarInviteShareConfig2.LJ) == null) {
                str2 = "";
            }
            textView2.setText(str2);
        }
        TextView textView3 = (TextView) findViewById(R.id._3oa_res_0x7f0ac09d);
        this.txtShareQRCode = textView3;
        if (textView3 != null) {
            textView3.setVisibility(8);
            FamiliarInviteShareConfig familiarInviteShareConfig3 = this.mConfig;
            if (familiarInviteShareConfig3 == null || (str = familiarInviteShareConfig3.LJFF) == null) {
                str = "分享";
            }
            textView3.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 3002));
        }
    }

    private final void reportOnShow() {
        String strLIZ;
        String string;
        String string2;
        String string3;
        String strLIZJ;
        String str;
        String str2;
        String string4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FamiliarInviteShareConfig familiarInviteShareConfig = this.mConfig;
        String str3 = null;
        if (familiarInviteShareConfig != null) {
            strLIZ = familiarInviteShareConfig.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZ);
        FamiliarInviteShareConfig familiarInviteShareConfig2 = this.mConfig;
        if (familiarInviteShareConfig2 != null) {
            string = familiarInviteShareConfig2.LIZIZ().getString("enter_from_merge", "");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", string);
        FamiliarInviteShareConfig familiarInviteShareConfig3 = this.mConfig;
        if (familiarInviteShareConfig3 != null) {
            string2 = familiarInviteShareConfig3.LIZIZ().getString("enter_method", "");
        } else {
            string2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        FamiliarInviteShareConfig familiarInviteShareConfig4 = this.mConfig;
        if (familiarInviteShareConfig4 != null) {
            string3 = familiarInviteShareConfig4.LIZIZ().getString("action_type", "");
        } else {
            string3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("action_type", string3);
        FamiliarInviteShareConfig familiarInviteShareConfig5 = this.mConfig;
        if (familiarInviteShareConfig5 != null) {
            strLIZJ = familiarInviteShareConfig5.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("function_type", strLIZJ);
        FamiliarInviteShareConfig familiarInviteShareConfig6 = this.mConfig;
        if (familiarInviteShareConfig6 != null) {
            str = familiarInviteShareConfig6.LIZIZ;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", str);
        FamiliarInviteShareConfig familiarInviteShareConfig7 = this.mConfig;
        if (familiarInviteShareConfig7 != null) {
            str2 = familiarInviteShareConfig7.LIZJ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str2);
        FamiliarInviteShareConfig familiarInviteShareConfig8 = this.mConfig;
        if (familiarInviteShareConfig8 != null) {
            string4 = familiarInviteShareConfig8.LIZIZ().getString("privacy_status", "");
        } else {
            string4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", string4);
        FamiliarInviteShareConfig familiarInviteShareConfig9 = this.mConfig;
        if (familiarInviteShareConfig9 != null) {
            str3 = familiarInviteShareConfig9.LIZJ;
        }
        eventMapBuilderNewBuilder.appendParam("user_type", C2247561CrH.LIZIZ(str3));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_invite_password_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteShareDialog", "com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteShareDialog", "reportOnShow", "()V", "0");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(FamiliarInviteShareDialog familiarInviteShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(familiarInviteShareDialog, false);
        }
        familiarInviteShareDialog.com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(FamiliarInviteShareDialog familiarInviteShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(familiarInviteShareDialog, true);
        }
        familiarInviteShareDialog.com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(FamiliarInviteShareDialog familiarInviteShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(familiarInviteShareDialog, false);
        }
        familiarInviteShareDialog.com_ss_android_ugc_aweme_invite_dialog_FamiliarInviteShareDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.5f;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
        }
        setContentView(R.layout.__res_0x7f0d1078);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        initView();
        inflateChannels();
        reportOnShow();
    }

    public final void reportOnClick(String str) {
        String strLIZ;
        String string;
        String string2;
        String string3;
        String strLIZJ;
        String string4;
        String str2;
        String str3;
        String string5;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FamiliarInviteShareConfig familiarInviteShareConfig = this.mConfig;
        String str4 = null;
        if (familiarInviteShareConfig != null) {
            strLIZ = familiarInviteShareConfig.LIZ();
        } else {
            strLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZ);
        FamiliarInviteShareConfig familiarInviteShareConfig2 = this.mConfig;
        if (familiarInviteShareConfig2 != null) {
            string = familiarInviteShareConfig2.LIZIZ().getString("enter_from_merge", "");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", string);
        FamiliarInviteShareConfig familiarInviteShareConfig3 = this.mConfig;
        if (familiarInviteShareConfig3 != null) {
            string2 = familiarInviteShareConfig3.LIZIZ().getString("enter_method", "");
        } else {
            string2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        FamiliarInviteShareConfig familiarInviteShareConfig4 = this.mConfig;
        if (familiarInviteShareConfig4 != null) {
            string3 = familiarInviteShareConfig4.LIZIZ().getString("action_type", "");
        } else {
            string3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("action_type", string3);
        FamiliarInviteShareConfig familiarInviteShareConfig5 = this.mConfig;
        if (familiarInviteShareConfig5 != null) {
            strLIZJ = familiarInviteShareConfig5.LIZJ();
        } else {
            strLIZJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("function_type", strLIZJ);
        FamiliarInviteShareConfig familiarInviteShareConfig6 = this.mConfig;
        if (familiarInviteShareConfig6 != null) {
            string4 = familiarInviteShareConfig6.LIZIZ().getString("event_page", "");
        } else {
            string4 = null;
        }
        eventMapBuilderNewBuilder.appendParam("event_page", string4);
        FamiliarInviteShareConfig familiarInviteShareConfig7 = this.mConfig;
        if (familiarInviteShareConfig7 != null) {
            str2 = familiarInviteShareConfig7.LIZIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", str2);
        FamiliarInviteShareConfig familiarInviteShareConfig8 = this.mConfig;
        if (familiarInviteShareConfig8 != null) {
            str3 = familiarInviteShareConfig8.LIZJ;
        } else {
            str3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str3);
        FamiliarInviteShareConfig familiarInviteShareConfig9 = this.mConfig;
        if (familiarInviteShareConfig9 != null) {
            string5 = familiarInviteShareConfig9.LIZIZ().getString("privacy_status", "");
        } else {
            string5 = null;
        }
        eventMapBuilderNewBuilder.appendParam("privacy_status", string5);
        FamiliarInviteShareConfig familiarInviteShareConfig10 = this.mConfig;
        if (familiarInviteShareConfig10 != null) {
            str4 = familiarInviteShareConfig10.LIZJ;
        }
        eventMapBuilderNewBuilder.appendParam("user_type", C2247561CrH.LIZIZ(str4));
        eventMapBuilderNewBuilder.appendParam("platform", str);
        eventMapBuilderNewBuilder.appendParam("invite_type", "password");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_invite", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteShareDialog", "com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteShareDialog", "reportOnClick", "(Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarInviteShareDialog(Context context, FamiliarInviteShareConfig config) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.mConfig = config;
    }
}

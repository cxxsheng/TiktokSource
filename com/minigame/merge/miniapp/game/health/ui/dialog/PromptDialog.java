package com.minigame.merge.miniapp.game.health.ui.dialog;

import X.C0XNL;
import X.C496360JRv;
import X.InterfaceC1797360wlP;
import X.InterfaceC1797370wlQ;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class PromptDialog extends AbsCloseBtnDialog {
    public InterfaceC1797370wlQ mBtnLListener;
    public CharSequence mBtnLText;
    public InterfaceC1797370wlQ mBtnRListener;
    public CharSequence mBtnRText;
    public CharSequence mContentText;
    public CharSequence mTitleText;

    @Override // com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog, com.minigame.merge.miniapp.game.health.ui.AbsDialog, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_minigame_merge_miniapp_game_health_ui_dialog_PromptDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public PromptDialog clickLeft(InterfaceC1797370wlQ interfaceC1797370wlQ) {
        this.mBtnLListener = interfaceC1797370wlQ;
        return this;
    }

    public PromptDialog clickRight(InterfaceC1797370wlQ interfaceC1797370wlQ) {
        this.mBtnRListener = interfaceC1797370wlQ;
        return this;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog
    public /* bridge */ /* synthetic */ AbsDialog runOnDismiss(InterfaceC1797360wlP interfaceC1797360wlP) {
        runOnDismiss(interfaceC1797360wlP);
        return this;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog
    public /* bridge */ /* synthetic */ AbsDialog show(FragmentActivity fragmentActivity) {
        show(fragmentActivity);
        return this;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog
    public PromptDialog runOnDismiss(InterfaceC1797360wlP interfaceC1797360wlP) {
        super.runOnDismiss(interfaceC1797360wlP);
        return this;
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog
    public PromptDialog show(FragmentActivity fragmentActivity) {
        super.show(fragmentActivity);
        return this;
    }

    public void com_minigame_merge_miniapp_game_health_ui_dialog_PromptDialog__onClick$___twin___(View view) {
        if (R.id.qty == view.getId()) {
            InterfaceC1797370wlQ interfaceC1797370wlQ = this.mBtnLListener;
            if (interfaceC1797370wlQ != null) {
                interfaceC1797370wlQ.LIZ(this);
                return;
            } else {
                dismissAllowingStateLoss();
                return;
            }
        }
        if (R.id.qt0 == view.getId()) {
            InterfaceC1797370wlQ interfaceC1797370wlQ2 = this.mBtnRListener;
            if (interfaceC1797370wlQ2 != null) {
                interfaceC1797370wlQ2.LIZ(this);
                return;
            } else {
                dismissAllowingStateLoss();
                return;
            }
        }
        super.onClick(view);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        final View view = getView();
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.getContext();
        layoutParams.width = (int) C496360JRv.LIZIZ(290.0f);
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04GY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.getContext();
                int iLIZIZ = (int) C496360JRv.LIZIZ(200.0f);
                if (view.getMeasuredHeight() > iLIZIZ) {
                    view.getLayoutParams().height = iLIZIZ;
                    view.requestLayout();
                }
            }
        });
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.AbsDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        this.mTitleText = arguments.getCharSequence("key_title", "");
        this.mContentText = arguments.getCharSequence("key_content", "");
        this.mBtnLText = arguments.getCharSequence("key_btn_left", "");
        this.mBtnRText = arguments.getCharSequence("key_btn_right", "");
    }

    public static void com_minigame_merge_miniapp_game_health_ui_dialog_PromptDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PromptDialog promptDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_minigame_merge_miniapp_game_health_ui_dialog_PromptDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(promptDialog, view);
        } else {
            OperateMonitor.onClick(view, promptDialog.getClass().getName());
            com_minigame_merge_miniapp_game_health_ui_dialog_PromptDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(promptDialog, view);
        }
    }

    public static void com_minigame_merge_miniapp_game_health_ui_dialog_PromptDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PromptDialog promptDialog, View view) {
        String simpleName;
        promptDialog.com_minigame_merge_miniapp_game_health_ui_dialog_PromptDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(promptDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.hea.ui.di.PromptDialog", "com_minigame_merge_miniapp_game_health_ui_dialog_PromptDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.minigame.merge.miniapp.game.health.ui.dialog.AbsCloseBtnDialog, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int i;
        int i2;
        int i3;
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qx7);
        CharSequence charSequence = this.mTitleText;
        int i4 = 0;
        if (charSequence != null && !charSequence.toString().isEmpty()) {
            textView.setVisibility(0);
            textView.setText(this.mTitleText);
        } else {
            textView.setVisibility(8);
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qx5)).setText(this.mContentText);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qty);
        textView2.setText(this.mBtnLText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        if (TextUtils.isEmpty(this.mBtnLText)) {
            i = 8;
        } else {
            i = 0;
        }
        textView2.setVisibility(i);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qt0);
        textView3.setText(this.mBtnRText);
        if (textView2.getVisibility() == 0) {
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getMglPositiveTextColor()));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        if (TextUtils.isEmpty(this.mBtnRText)) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView3.setVisibility(i2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cp__res_0x7f0a161e);
        if (TextUtils.isEmpty(this.mBtnLText) && TextUtils.isEmpty(this.mBtnRText)) {
            i3 = 8;
        } else {
            i3 = 0;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ckx);
        if (TextUtils.isEmpty(this.mBtnLText) || TextUtils.isEmpty(this.mBtnRText)) {
            i4 = 8;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i4);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2583, viewGroup, false);
    }

    public static PromptDialog newInst(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, byte b) {
        PromptDialog promptDialog = new PromptDialog();
        Bundle bundle = new Bundle();
        bundle.putCharSequence("key_title", charSequence);
        bundle.putByte("key_close_setting", b);
        bundle.putCharSequence("key_content", charSequence2);
        bundle.putCharSequence("key_btn_left", charSequence3);
        bundle.putCharSequence("key_btn_right", charSequence4);
        promptDialog.setArguments(bundle);
        return promptDialog;
    }
}

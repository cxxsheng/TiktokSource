package com.ss.android.ugc.aweme.tools.infini.effect.ai;

import X.C0GOD;
import X.C1261570ipE;
import X.C1403405Un;
import X.C739390Ssg;
import X.C817760Vvn;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.property.EnableTopbarItemsAlignment;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.AIGCDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AIGCDialog extends Dialog {
    public static final C1403405Un Companion = new Object() { // from class: X.05Un
    };
    public View back;
    public final DialogInterface.OnKeyListener backKeyListener;
    public final C0GOD infiniExitStateDialogApi;
    public View.OnClickListener onCancelViewListener;
    public DmtStatusView statusView;

    public void com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void setOnCancelViewListener(View.OnClickListener onClickListener) {
        this.onCancelViewListener = onClickListener;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(AIGCDialog aIGCDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(aIGCDialog, false);
        }
        aIGCDialog.com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(AIGCDialog aIGCDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(aIGCDialog, true);
        }
        aIGCDialog.com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(AIGCDialog aIGCDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(aIGCDialog, false);
        }
        aIGCDialog.com_ss_android_ugc_aweme_tools_infini_effect_ai_AIGCDialog__onStop$___twin___();
    }

    public final void showOrHideLoading(boolean z) {
        if (z) {
            DmtStatusView dmtStatusView = this.statusView;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
                return;
            }
            return;
        }
        DmtStatusView dmtStatusView2 = this.statusView;
        if (dmtStatusView2 == null) {
            return;
        }
        dmtStatusView2.reset(true);
    }

    public final void setTopMargin(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.back;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("back");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i;
            View view3 = this.back;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("back");
            } else {
                view2 = view3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        int iLIZJ;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0286);
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            window.setAttributes(attributes);
        }
        DmtStatusView dmtStatusView = (DmtStatusView) findViewById(R.id.uje);
        this.statusView = dmtStatusView;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        }
        View viewFindViewById = findViewById(R.id.a5s);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.back = viewFindViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 4253));
        if (EnableTopbarItemsAlignment.LIZ()) {
            iLIZJ = C739390Ssg.LIZ(6.0f);
        } else {
            iLIZJ = C817760Vvn.LIZJ(R.dimen.__res_0x7f0706fc);
        }
        setTopMargin(iLIZJ);
        setOnKeyListener(this.backKeyListener);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCDialog(Context context, C0GOD c0god) {
        super(context, R.style.__res_0x7f120485);
        Intrinsics.checkNotNullParameter(context, "context");
        this.infiniExitStateDialogApi = c0god;
        this.backKeyListener = new DialogInterface.OnKeyListener() { // from class: X.05Um
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i == 4) {
                    AIGCDialog aIGCDialog = this.a;
                    C0GOD c0god2 = aIGCDialog.infiniExitStateDialogApi;
                    if (c0god2 != null) {
                        View view = aIGCDialog.back;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("back");
                            view = null;
                        }
                        c0god2.MG0(view);
                        return true;
                    }
                    return true;
                }
                return false;
            }
        };
    }
}

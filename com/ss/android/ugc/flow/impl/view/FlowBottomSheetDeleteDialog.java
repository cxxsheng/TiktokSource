package com.ss.android.ugc.flow.impl.view;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class FlowBottomSheetDeleteDialog extends BottomSheetDialog {
    public String cancelText;
    public DmtTextView cancelTv;
    public String confirmText;
    public DmtTextView confirmTv;
    public DialogInterface.OnClickListener listener;
    public DmtTextView neturalConfirmBtn;
    public String titleText;
    public DmtTextView titleTv;

    public final String getCancelText() {
        return this.cancelText;
    }

    public final String getConfirmText() {
        return this.confirmText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    private final void initView() {
        Drawable background;
        Drawable drawableMutate;
        Drawable background2;
        Drawable drawableMutate2;
        Drawable background3;
        Drawable drawableMutate3;
        Drawable background4;
        Drawable drawableMutate4;
        this.titleTv = (DmtTextView) findViewById(R.id.vz6);
        this.confirmTv = (DmtTextView) findViewById(R.id.edp);
        this.cancelTv = (DmtTextView) findViewById(R.id.bz6);
        DmtTextView dmtTextView = this.titleTv;
        if (dmtTextView != null && (background4 = dmtTextView.getBackground()) != null && (drawableMutate4 = background4.mutate()) != null) {
            drawableMutate4.setAlpha(0);
        }
        DmtTextView dmtTextView2 = this.confirmTv;
        if (dmtTextView2 != null && (background3 = dmtTextView2.getBackground()) != null && (drawableMutate3 = background3.mutate()) != null) {
            drawableMutate3.setAlpha(0);
        }
        DmtTextView dmtTextView3 = this.cancelTv;
        if (dmtTextView3 != null && (background2 = dmtTextView3.getBackground()) != null && (drawableMutate2 = background2.mutate()) != null) {
            drawableMutate2.setAlpha(0);
        }
        DmtTextView dmtTextView4 = this.neturalConfirmBtn;
        if (dmtTextView4 != null && (background = dmtTextView4.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
            drawableMutate.setAlpha(0);
        }
        DmtTextView dmtTextView5 = this.confirmTv;
        if (dmtTextView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView5, new ACListenerS40S0100000_2(this, 4416));
        }
        DmtTextView dmtTextView6 = this.cancelTv;
        if (dmtTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS40S0100000_2(this, 4417));
        }
        DmtTextView dmtTextView7 = this.neturalConfirmBtn;
        if (dmtTextView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView7, new ACListenerS40S0100000_2(this, 4418));
        }
        if (!TextUtils.isEmpty(this.titleText)) {
            DmtTextView dmtTextView8 = this.titleTv;
            if (dmtTextView8 != null) {
                dmtTextView8.setText(this.titleText);
            }
            DmtTextView dmtTextView9 = this.titleTv;
            if (dmtTextView9 != null) {
                dmtTextView9.setVisibility(0);
            }
        } else {
            DmtTextView dmtTextView10 = this.titleTv;
            if (dmtTextView10 != null) {
                dmtTextView10.setVisibility(8);
            }
        }
        if (!TextUtils.isEmpty(this.confirmText)) {
            DmtTextView dmtTextView11 = this.confirmTv;
            if (dmtTextView11 != null) {
                dmtTextView11.setText(this.confirmText);
            }
            DmtTextView dmtTextView12 = this.confirmTv;
            if (dmtTextView12 != null) {
                dmtTextView12.setVisibility(0);
            }
        } else {
            DmtTextView dmtTextView13 = this.confirmTv;
            if (dmtTextView13 != null) {
                dmtTextView13.setVisibility(8);
            }
        }
        if (!TextUtils.isEmpty(this.cancelText)) {
            DmtTextView dmtTextView14 = this.cancelTv;
            if (dmtTextView14 != null) {
                dmtTextView14.setText(this.cancelText);
            }
            DmtTextView dmtTextView15 = this.cancelTv;
            if (dmtTextView15 != null) {
                dmtTextView15.setVisibility(0);
                return;
            }
            return;
        }
        DmtTextView dmtTextView16 = this.cancelTv;
        if (dmtTextView16 == null) {
            return;
        }
        dmtTextView16.setVisibility(8);
    }

    public final void setCancelText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cancelText = str;
    }

    public final void setClickListener(DialogInterface.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setConfirmText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.confirmText = str;
    }

    public final void setTitleText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.titleText = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowBottomSheetDeleteDialog(Context context) {
        super(context, R.style.__res_0x7f1207b2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleText = "";
        String string = context.getString(R.string.__res_0x7f111e60);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.confirmText = string;
        String string2 = context.getString(R.string.__res_0x7f110cca);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.cancelText = string2;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1176);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
            window.setLayout(-1, -2);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            if (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundDrawable(new ColorDrawable(0));
            }
            setCanceledOnTouchOutside(true);
        }
        initView();
    }
}

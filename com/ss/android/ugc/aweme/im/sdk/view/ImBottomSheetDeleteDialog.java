package com.ss.android.ugc.aweme.im.sdk.view;

import X.C0FEA;
import X.C1754270vdu;
import X.InterfaceC2247141Cqb;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ImBottomSheetDeleteDialog extends BaseBottomShareDialog implements InterfaceC2247141Cqb {
    public String cancelText;
    public DmtTextView cancelTv;
    public String confirmText;
    public DmtTextView confirmTv;
    public DialogInterface.OnClickListener listener;
    public DmtTextView neturalConfirmBtn;
    public String neutralText;
    public String titleText;
    public DmtTextView titleTv;

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterForeground() {
    }

    @Override // X.InterfaceC2247141Cqb
    public void onMainActivityResumed() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final String getCancelText() {
        return this.cancelText;
    }

    public final String getConfirmText() {
        return this.confirmText;
    }

    public final String getNeutralText() {
        return this.neutralText;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterBackGround() {
        dismiss();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        dismiss();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        if (this.neutralText == null) {
            return R.layout.__res_0x7f0d1730;
        }
        return R.layout.__res_0x7f0d1731;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (PlatformAbility.LIZIZ.getPerfOpt().LJJIL()) {
            C1754270vdu.LIZ().getProxy().unregisterAppStateCallback(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        DmtTextView dmtTextView;
        Drawable background;
        Drawable drawableMutate;
        Drawable background2;
        Drawable drawableMutate2;
        Drawable background3;
        Drawable drawableMutate3;
        Drawable background4;
        Drawable drawableMutate4;
        super.initView();
        this.titleTv = (DmtTextView) findViewById(R.id.vz6);
        this.confirmTv = (DmtTextView) findViewById(R.id.edp);
        this.cancelTv = (DmtTextView) findViewById(R.id.bz6);
        this.neturalConfirmBtn = (DmtTextView) findViewById(R.id.r4a);
        DmtTextView dmtTextView2 = this.titleTv;
        if (dmtTextView2 != null && (background4 = dmtTextView2.getBackground()) != null && (drawableMutate4 = background4.mutate()) != null) {
            drawableMutate4.setAlpha(0);
        }
        DmtTextView dmtTextView3 = this.confirmTv;
        if (dmtTextView3 != null && (background3 = dmtTextView3.getBackground()) != null && (drawableMutate3 = background3.mutate()) != null) {
            drawableMutate3.setAlpha(0);
        }
        DmtTextView dmtTextView4 = this.cancelTv;
        if (dmtTextView4 != null && (background2 = dmtTextView4.getBackground()) != null && (drawableMutate2 = background2.mutate()) != null) {
            drawableMutate2.setAlpha(0);
        }
        DmtTextView dmtTextView5 = this.neturalConfirmBtn;
        if (dmtTextView5 != null && (background = dmtTextView5.getBackground()) != null && (drawableMutate = background.mutate()) != null) {
            drawableMutate.setAlpha(0);
        }
        DmtTextView dmtTextView6 = this.confirmTv;
        if (dmtTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView6, new ACListenerS40S0100000_2(this, 2921));
        }
        DmtTextView dmtTextView7 = this.cancelTv;
        if (dmtTextView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView7, new ACListenerS40S0100000_2(this, 2922));
        }
        DmtTextView dmtTextView8 = this.neturalConfirmBtn;
        if (dmtTextView8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView8, new ACListenerS40S0100000_2(this, 2923));
        }
        if (!TextUtils.isEmpty(this.titleText)) {
            DmtTextView dmtTextView9 = this.titleTv;
            if (dmtTextView9 != null) {
                dmtTextView9.setText(this.titleText);
            }
            DmtTextView dmtTextView10 = this.titleTv;
            if (dmtTextView10 != null) {
                dmtTextView10.setVisibility(0);
            }
        } else {
            DmtTextView dmtTextView11 = this.titleTv;
            if (dmtTextView11 != null) {
                dmtTextView11.setVisibility(8);
            }
        }
        if (!TextUtils.isEmpty(this.confirmText)) {
            DmtTextView dmtTextView12 = this.confirmTv;
            if (dmtTextView12 != null) {
                dmtTextView12.setText(this.confirmText);
            }
            DmtTextView dmtTextView13 = this.confirmTv;
            if (dmtTextView13 != null) {
                dmtTextView13.setVisibility(0);
            }
        } else {
            DmtTextView dmtTextView14 = this.confirmTv;
            if (dmtTextView14 != null) {
                dmtTextView14.setVisibility(8);
            }
        }
        if (!TextUtils.isEmpty(this.cancelText)) {
            DmtTextView dmtTextView15 = this.cancelTv;
            if (dmtTextView15 != null) {
                dmtTextView15.setText(this.cancelText);
            }
            DmtTextView dmtTextView16 = this.cancelTv;
            if (dmtTextView16 != null) {
                dmtTextView16.setVisibility(0);
            }
        } else {
            DmtTextView dmtTextView17 = this.cancelTv;
            if (dmtTextView17 != null) {
                dmtTextView17.setVisibility(8);
            }
        }
        String str = this.neutralText;
        if (str != null && str.length() != 0 && (dmtTextView = this.neturalConfirmBtn) != null) {
            dmtTextView.setText(this.neutralText);
        }
    }

    public final void setNeutralText(String str) {
        this.neutralText = str;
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
    public ImBottomSheetDeleteDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleText = "";
        this.confirmText = C0FEA.LIZ(R.string.__res_0x7f111e60);
        this.cancelText = C0FEA.LIZ(R.string.__res_0x7f110cca);
        C1754270vdu.LIZ().getProxy().registerAppStateCallback(this);
    }
}

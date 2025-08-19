package com.bytedance.android.xr.fusion;

import X.C1812040x95;
import X.C1814110xCQ;
import X.C1824700xTV;
import X.C20956082t;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.widget.OvalClipImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ShareFeedSpreadGuideDialog extends BottomSheetDialog {
    public final Activity activity;
    public DmtTextView cancel;
    public ImageView close;
    public DmtTextView confirm;
    public DismissType dismissType;
    public Function1<? super DismissType, Unit> listener;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public DmtTextView name;
    public OvalClipImageView userAvatar;

    public final Activity getActivity() {
        return this.activity;
    }

    public final DmtTextView getCancel() {
        return this.cancel;
    }

    public final ImageView getClose() {
        return this.close;
    }

    public final DmtTextView getConfirm() {
        return this.confirm;
    }

    public final DismissType getDismissType() {
        return this.dismissType;
    }

    public final Function1<DismissType, Unit> getListener() {
        return this.listener;
    }

    public final BottomSheetBehavior<FrameLayout> getMBehavior() {
        return this.mBehavior;
    }

    public final DmtTextView getName() {
        return this.name;
    }

    public final OvalClipImageView getUserAvatar() {
        return this.userAvatar;
    }

    public final void release() {
        dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_xr_fusion_ShareFeedSpreadGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Activity activity = this.activity;
        if (activity != null) {
            Intrinsics.checkNotNull(activity);
            if (!activity.isFinishing() && isShowing()) {
                super.dismiss();
                Function1<? super DismissType, Unit> function1 = this.listener;
                if (function1 != null) {
                    function1.invoke(this.dismissType);
                }
            }
        }
    }

    public final void setCancel(DmtTextView dmtTextView) {
        this.cancel = dmtTextView;
    }

    public final void setClose(ImageView imageView) {
        this.close = imageView;
    }

    public final void setConfirm(DmtTextView dmtTextView) {
        this.confirm = dmtTextView;
    }

    public final void setListener(Function1<? super DismissType, Unit> function1) {
        this.listener = function1;
    }

    public final void setMBehavior(BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
        this.mBehavior = bottomSheetBehavior;
    }

    public final void setName(DmtTextView dmtTextView) {
        this.name = dmtTextView;
    }

    public final void setUserAvatar(OvalClipImageView ovalClipImageView) {
        this.userAvatar = ovalClipImageView;
    }

    public final void setDismissType(DismissType dismissType) {
        Intrinsics.checkNotNullParameter(dismissType, "<set-?>");
        this.dismissType = dismissType;
    }

    public static void INVOKESPECIAL_com_bytedance_android_xr_fusion_ShareFeedSpreadGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String strLIZ;
        C20956082t c20956082tLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
        Window window2 = getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window2, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(0);
        }
        View viewFindViewById = findViewById(R.id.ehu);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.mBehavior = BottomSheetBehavior.from(viewFindViewById);
        this.userAvatar = (OvalClipImageView) findViewById(R.id.user_avatar);
        this.close = (ImageView) findViewById(R.id.close);
        this.cancel = (DmtTextView) findViewById(R.id.b5b);
        this.confirm = (DmtTextView) findViewById(R.id.d5y);
        this.name = (DmtTextView) findViewById(R.id.ob2);
        ImageView imageView = this.close;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, C1812040x95.LIZ(new ALambdaS920S0100000_36(this, 19)));
        }
        DmtTextView dmtTextView = this.cancel;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, C1812040x95.LIZ(new ALambdaS920S0100000_36(this, 20)));
        }
        DmtTextView dmtTextView2 = this.confirm;
        if (dmtTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView2, C1812040x95.LIZ(new ALambdaS920S0100000_36(this, 21)));
        }
        OvalClipImageView ovalClipImageView = this.userAvatar;
        String strLIZLLL = null;
        if (ovalClipImageView != null) {
            C1824700xTV c1824700xTVLIZ = XrUserManager.LIZ();
            if (c1824700xTVLIZ != null && (c20956082tLIZ = c1824700xTVLIZ.LIZ()) != null) {
                strLIZ = c20956082tLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            ovalClipImageView.LJI(Integer.valueOf(C1814110xCQ.LIZJ(40)), Integer.valueOf(C1814110xCQ.LIZJ(40)), strLIZ);
        }
        DmtTextView dmtTextView3 = this.name;
        if (dmtTextView3 != null) {
            C1824700xTV c1824700xTVLIZ2 = XrUserManager.LIZ();
            if (c1824700xTVLIZ2 != null) {
                strLIZLLL = c1824700xTVLIZ2.LIZLLL();
            }
            dmtTextView3.setText(strLIZLLL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareFeedSpreadGuideDialog(Activity activity, Function1<? super DismissType, Unit> function1, int i) {
        super(activity, i);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.listener = function1;
        this.dismissType = DismissType.DEFAULT;
    }
}

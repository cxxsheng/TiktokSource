package com.bytedance.android.livesdk.widget;

import X.C04N4;
import X.C0BVE;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C297850BfA;
import X.C297860BfB;
import X.C818860VxZ;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS1S0201000_2;
import Y.ADListenerS425S0200000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class LiveDialog extends Dialog {
    public Button mButton1;
    public Button mButton2;
    public Button mButton3;
    public RelativeLayout mCloseView;
    public HSImageView mImageView;
    public Animation mLoadingAnimation;
    public TextView mMessageView;
    public View mTitleMessageBlock;
    public TextView mTitleView;

    public void com_bytedance_android_livesdk_widget_LiveDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_widget_LiveDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_widget_LiveDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public TextView getMessageView() {
        return this.mMessageView;
    }

    public View getTitleMessageBlockView() {
        return this.mTitleMessageBlock;
    }

    public TextView getTitleView() {
        return this.mTitleView;
    }

    public static class Builder implements C0BVE {
        public final C297850BfA LIZ;

        public Builder() {
            throw null;
        }

        public final LiveDialog LJII() {
            LiveDialog liveDialogLIZ = LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLIZ);
            return liveDialogLIZ;
        }

        public final LiveDialog LIZ() {
            C297850BfA c297850BfA = this.LIZ;
            return new LiveDialog(c297850BfA.LIZIZ, c297850BfA, null);
        }

        public Builder setCheckBoxText(String str) {
            this.LIZ.LJIILJJIL = str;
            return this;
        }

        public Builder setHasCheckBox(boolean z) {
            this.LIZ.LJIILIIL = z;
            return this;
        }

        public Builder setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
            this.LIZ.LJIILL = onCheckedChangeListener;
            return this;
        }

        public final Builder LJ(float f) {
            this.LIZ.LJIIL = Float.valueOf(f);
            return this;
        }

        public final void LJFF(int i) {
            this.LIZ.LIZLLL = this.LIZ.LIZIZ.getText(i);
        }

        public final void LJI(int i) {
            this.LIZ.LIZJ = this.LIZ.LIZIZ.getText(i);
        }

        public final void LJIIIIZZ(boolean z) {
            if (z) {
                LiveDialog liveDialogLIZ = LIZ();
                if (Build.VERSION.SDK_INT >= 26) {
                    liveDialogLIZ.getWindow().setType(2038);
                } else {
                    liveDialogLIZ.getWindow().setType(2002);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveDialogLIZ);
                return;
            }
            LJII();
        }

        public Builder(Context context, int i) {
            C297850BfA c297850BfA = new C297850BfA();
            this.LIZ = c297850BfA;
            c297850BfA.LIZIZ = context;
            c297850BfA.LIZ = i;
        }

        public final Builder LIZLLL(int i, boolean z) {
            if (i > 4) {
                return this;
            }
            C297860BfB[] c297860BfBArr = this.LIZ.LJI;
            C297860BfB c297860BfB = c297860BfBArr[i];
            if (c297860BfB == null) {
                c297860BfB = new C297860BfB();
                c297860BfBArr[i] = c297860BfB;
            }
            c297860BfB.LIZJ = z;
            return this;
        }

        public final void LIZIZ(int i, int i2, DialogInterface.OnClickListener onClickListener) {
            LIZJ(i, this.LIZ.LIZIZ.getText(i2), onClickListener);
        }

        public final void LIZJ(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            if (i > 4) {
                return;
            }
            C297860BfB[] c297860BfBArr = this.LIZ.LJI;
            C297860BfB c297860BfB = c297860BfBArr[i];
            if (c297860BfB == null) {
                c297860BfB = new C297860BfB();
                c297860BfBArr[i] = c297860BfB;
            }
            c297860BfB.LIZ = charSequence;
            c297860BfB.LIZIZ = onClickListener;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        int i = C04N4.LIZ - 1;
        C04N4.LIZ = i;
        if (i < 0) {
            C04N4.LIZ = 0;
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C04N4.LIZ++;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public void setImage(Uri uri) {
        HSImageView hSImageView = this.mImageView;
        if (hSImageView != null) {
            hSImageView.setImageURI(uri);
        }
    }

    public void setMessage(CharSequence charSequence) {
        TextView textView = this.mMessageView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveDialog liveDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveDialog, false);
        }
        liveDialog.com_bytedance_android_livesdk_widget_LiveDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveDialog liveDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveDialog, true);
        }
        liveDialog.com_bytedance_android_livesdk_widget_LiveDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveDialog liveDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveDialog, false);
        }
        liveDialog.com_bytedance_android_livesdk_widget_LiveDialog__onStop$___twin___();
    }

    public void setClostViewListener(View.OnClickListener onClickListener) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCloseView, new ACListenerS19S0200000_6(this, onClickListener, 51));
    }

    public void setMessage(int i) {
        setMessage(getContext().getText(i));
    }

    @Override // android.app.Dialog
    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public Button getButton(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return this.mButton3;
                    }
                    return this.mButton2;
                }
                return this.mButton1;
            }
            return this.mButton2;
        }
        return this.mButton1;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    private void setupLoading(final C297850BfA c297850BfA) {
        CharSequence charSequence;
        TextView textView = (TextView) findViewById(R.id.o4n);
        this.mMessageView = textView;
        if (textView != null && (charSequence = c297850BfA.LIZLLL) != null) {
            textView.setText(charSequence);
        }
        setCancelable(c297850BfA.LJIIJ);
        setCanceledOnTouchOutside(c297850BfA.LJIIJJI);
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, c297850BfA.LJII);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS425S0200000_6(c297850BfA, this, 2));
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0BfC
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                DialogInterface.OnShowListener onShowListener = c297850BfA.LJIIIZ;
                if (onShowListener != null) {
                    onShowListener.onShow(dialogInterface);
                }
                View viewFindViewById = this.b.findViewById(R.id.o4m);
                if (viewFindViewById == null) {
                    return;
                }
                this.b.mLoadingAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
                this.b.mLoadingAnimation.setInterpolator(new LinearInterpolator());
                this.b.mLoadingAnimation.setRepeatMode(1);
                this.b.mLoadingAnimation.setRepeatCount(-1);
                this.b.mLoadingAnimation.setDuration(1000L);
                viewFindViewById.startAnimation(this.b.mLoadingAnimation);
            }
        });
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_widget_LiveDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void setupNormal(X.C297850BfA r15) {
        /*
            Method dump skipped, instructions count: 656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.widget.LiveDialog.setupNormal(X.0BfA):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setClostViewListener$1(View.OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupNormal$0(C297850BfA c297850BfA, View view) {
        c297850BfA.LJIIZILJ.onClick(view);
        dismiss();
    }

    public LiveDialog(Context context, C297850BfA c297850BfA) {
        super(context, R.style.__res_0x7f120bfa);
        View view = c297850BfA.LJ;
        if (view != null) {
            setContentView(view);
            return;
        }
        int i = c297850BfA.LIZ;
        if (2 == i) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d395e, (ViewGroup) null);
            setContentView(viewInflate);
            setupLoading(c297850BfA);
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 80.0f);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            layoutParams.width = iDip2Px;
            layoutParams.height = iDip2Px;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
            return;
        }
        if (1 == i) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3960, (ViewGroup) null));
            setupNormal(c297850BfA);
            return;
        }
        if (11 == i) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3961, (ViewGroup) null));
            setupNormal(c297850BfA);
            return;
        }
        if (i == 4) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d395a, (ViewGroup) null));
            setupNormal(c297850BfA);
            return;
        }
        if (i == 8) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d395b, (ViewGroup) null));
            setupNormal(c297850BfA);
            return;
        }
        if (i == 5) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3959, (ViewGroup) null));
            setupNormal(c297850BfA);
            return;
        }
        if (i == 6) {
            View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d395a, (ViewGroup) null);
            setContentView(viewInflate2);
            setupNormal(c297850BfA);
            int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 280.0f);
            ViewGroup.LayoutParams layoutParams2 = viewInflate2.getLayoutParams();
            layoutParams2.width = iDip2Px2;
            layoutParams2.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate2, layoutParams2);
            return;
        }
        if (i == 7) {
            View viewInflate3 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d395c, (ViewGroup) null);
            setContentView(viewInflate3);
            setupNormal(c297850BfA);
            int iDip2Px3 = (int) UIUtils.dip2Px(getContext(), 280.0f);
            ViewGroup.LayoutParams layoutParams3 = viewInflate3.getLayoutParams();
            layoutParams3.width = iDip2Px3;
            layoutParams3.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate3, layoutParams3);
            return;
        }
        if (i == 10) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a6d, (ViewGroup) null));
            setupNormal(c297850BfA);
            return;
        }
        if (i == 11) {
            View viewInflate4 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d393e, (ViewGroup) null);
            setContentView(viewInflate4);
            setupNormal(c297850BfA);
            int iDip2Px4 = (int) UIUtils.dip2Px(getContext(), 280.0f);
            ViewGroup.LayoutParams layoutParams4 = viewInflate4.getLayoutParams();
            layoutParams4.width = iDip2Px4;
            layoutParams4.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate4, layoutParams4);
            return;
        }
        if (i == 12) {
            View viewInflate5 = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d395f, (ViewGroup) null);
            setContentView(viewInflate5);
            setupNormal(c297850BfA);
            int iDip2Px5 = (int) UIUtils.dip2Px(getContext(), 280.0f);
            ViewGroup.LayoutParams layoutParams5 = viewInflate5.getLayoutParams();
            layoutParams5.width = iDip2Px5;
            layoutParams5.height = -2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate5, layoutParams5);
            return;
        }
        if (i == 13) {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a89, (ViewGroup) null));
            setupNormal(c297850BfA);
        } else {
            setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3956, (ViewGroup) null));
            setupNormal(c297850BfA);
        }
    }

    public /* synthetic */ LiveDialog(Context context, C297850BfA c297850BfA, ADListenerS425S0200000_6 aDListenerS425S0200000_6) {
        this(context, c297850BfA);
    }

    private void setButton(Button button, int i, View view, C297850BfA c297850BfA) {
        C297860BfB c297860BfB = c297850BfA.LJI[i];
        if (c297860BfB != null) {
            button.setText(c297860BfB.LIZ);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS1S0201000_2(i, c297860BfB, this, 3));
            if (c297860BfB.LIZJ) {
                button.setTypeface(null, 1);
                return;
            } else {
                button.setTypeface(null, 0);
                return;
            }
        }
        button.setVisibility(8);
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }
}

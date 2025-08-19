package com.ss.android.ugc.aweme.update.dialog.ui;

import X.C1261570ipE;
import X.C12F2;
import X.C12FB;
import X.C19765312Eu;
import X.C818860VxZ;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS7S0110000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.dialog.UpdateDialogActionHandler;
import com.ss.android.ugc.aweme.update.dialog.ui.UpdateNotifyDialog;
import com.ss.android.ugc.aweme.views.RoundedRelativeLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class UpdateNotifyDialog extends Dialog {
    public final C12F2 downloaderListener;
    public final String enterFrom;
    public final boolean mAutoUpdate;
    public final int mCallType;
    public TextView mCancelBtn;
    public View mContentRootView;
    public TextView mDescriptionView;
    public View mDividerView;
    public final boolean mForceUpdate;
    public ImageView mImageView;
    public View mRootView;
    public TextView mTitleView;
    public TextView mUpdateBtnText;
    public View mUpdateProgressView;
    public final String mUpdatingText;
    public final Lazy overrideImageRes$delegate;
    public final UpdateDialogActionHandler updateDialogActionHandler;

    public void com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private final int determineUpdateImageRes() {
        Integer overrideImageRes = getOverrideImageRes();
        if (overrideImageRes != null) {
            return overrideImageRes.intValue();
        }
        return R.drawable.__res_0x7f0840a5;
    }

    private final Integer getOverrideImageRes() {
        return (Integer) this.overrideImageRes$delegate.getValue();
    }

    private final void initView() {
        this.mRootView = findViewById(R.id.root);
        this.mContentRootView = findViewById(R.id.rootview);
        this.mTitleView = (TextView) findViewById(R.id.v02);
        this.mImageView = (ImageView) findViewById(R.id.ic_img);
        this.mDescriptionView = (TextView) findViewById(R.id.ehv);
        this.mUpdateProgressView = findViewById(R.id._3v__res_0x7f0ac1df);
        this.mUpdateBtnText = (TextView) findViewById(R.id._3vg_res_0x7f0ac1c0);
        this.mCancelBtn = (TextView) findViewById(R.id.n_l_res_0x7f0a5f38);
        this.mDividerView = findViewById(R.id.evc);
    }

    private final void initWindowConfig() {
        WindowManager.LayoutParams attributes;
        Window window = getWindow();
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = DmtDialog.dimAmount;
            }
        } else {
            attributes = null;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 2);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawableResource(R.drawable.__res_0x7f084279);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setGravity(17);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setAttributes(attributes);
        }
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    public final void initData() {
        boolean z;
        String strLIZ;
        int i;
        int i2;
        RoundedRelativeLayout roundedRelativeLayout;
        int iDip2Px;
        String strLJIIL;
        UpdateLogKt.LJFF("refresh dialog UI");
        boolean z2 = this.updateDialogActionHandler.LJII;
        if (this.mForceUpdate && this.mAutoUpdate) {
            z = true;
        } else {
            z = false;
        }
        UpdateManager.LIZ.getClass();
        String strLJIIJ = UpdateManager.LJIIJ();
        String str = "";
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        C19765312Eu c19765312Eu = UpdateManager.LIZJ;
        if (c19765312Eu == null || (strLIZ = c19765312Eu.LIZ()) == null) {
            strLIZ = "";
        }
        if (!TextUtils.isEmpty(strLJIIJ)) {
            StringsKt__StringsKt.trim(strLJIIJ, '\n');
        }
        C19765312Eu c19765312Eu2 = UpdateManager.LIZJ;
        if (c19765312Eu2 != null && (strLJIIL = c19765312Eu2.LJIIL()) != null) {
            str = strLJIIL;
        }
        int i3 = R.string.__res_0x7f114fd5;
        if (z2) {
            i = R.string.__res_0x7f114fd5;
        } else {
            i = R.string.__res_0x7f114fd4;
        }
        if (z) {
            if (!z2) {
                i3 = R.string.__res_0x7f114fd7;
            }
            i = i3;
            i2 = R.string.__res_0x7f114fd3;
        } else {
            i2 = R.string.__res_0x7f114fd6;
        }
        if (z2) {
            strLJIIJ = strLIZ;
        }
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(str);
        }
        ImageView imageView = this.mImageView;
        if (imageView != null) {
            imageView.setImageResource(determineUpdateImageRes());
        }
        View view = this.mContentRootView;
        if ((view instanceof RoundedRelativeLayout) && (roundedRelativeLayout = (RoundedRelativeLayout) view) != null) {
            if (getOverrideImageRes() != null) {
                iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
            } else {
                iDip2Px = 0;
            }
            roundedRelativeLayout.setBorderRadius(iDip2Px);
        }
        TextView textView2 = this.mDescriptionView;
        if (textView2 != null) {
            textView2.setText(strLJIIJ);
        }
        TextView textView3 = this.mUpdateBtnText;
        if (textView3 != null) {
            textView3.setText(i);
        }
        TextView textView4 = this.mCancelBtn;
        if (textView4 != null) {
            textView4.setText(i2);
        }
        TextView textView5 = this.mUpdateBtnText;
        if (textView5 != null) {
            textView5.setVisibility(0);
        }
        View view2 = this.mUpdateProgressView;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        TextView textView6 = this.mUpdateBtnText;
        if (textView6 != null) {
            textView6.setEnabled(true);
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.12FI
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                UpdateDialogActionHandler updateDialogActionHandler = this.a.updateDialogActionHandler;
                updateDialogActionHandler.getClass();
                updateDialogActionHandler.LIZJ(new C12FP().LIZ(updateDialogActionHandler.LIZJ, updateDialogActionHandler.LJII));
                updateDialogActionHandler.LIZLLL(1);
                UpdateLogKt.LJFF("dialog onShow");
            }
        });
        TextView textView7 = this.mCancelBtn;
        if (textView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS41S0100000_3(this, 435));
        }
        TextView textView8 = this.mUpdateBtnText;
        if (textView8 != null) {
            textView8.setEnabled(true);
        }
        TextView textView9 = this.mUpdateBtnText;
        if (textView9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new ACListenerS7S0110000_3(this, z, 1));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(UpdateNotifyDialog updateNotifyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(updateNotifyDialog, false);
        }
        updateNotifyDialog.com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(UpdateNotifyDialog updateNotifyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(updateNotifyDialog, true);
        }
        updateNotifyDialog.com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(UpdateNotifyDialog updateNotifyDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(updateNotifyDialog, false);
        }
        updateNotifyDialog.com_ss_android_ugc_aweme_update_dialog_ui_UpdateNotifyDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.__res_0x7f0d4414);
        initWindowConfig();
        initView();
        initData();
        CrashlyticsWrapper.log(4, "UpdateDialog", "dialog shown");
    }

    public final void refreshProgress(long j, long j2) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        TextView textView = this.mUpdateBtnText;
        int width = 0;
        if (textView != null) {
            textView.setEnabled(false);
        }
        View view = this.mUpdateProgressView;
        if (view != null) {
            view.setVisibility(0);
        }
        if (j > 0) {
            i = 5;
        } else {
            i = 0;
        }
        if (j2 > 0 && (i = (int) ((j * 100) / j2)) > 99) {
            i = 99;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append('%');
        sb.append(this.mUpdatingText);
        String strRelease = StringBuilderCache.release(sb);
        TextView textView2 = this.mUpdateBtnText;
        if (textView2 != null) {
            textView2.setText(strRelease);
        }
        View view2 = this.mUpdateProgressView;
        if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
            float f = i;
            View view3 = this.mDividerView;
            if (view3 != null) {
                width = view3.getWidth();
            }
            layoutParams.width = (int) ((f * width) / 100);
        }
        View view4 = this.mUpdateProgressView;
        if (view4 != null) {
            view4.requestLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.12F2, X.12FB] */
    public UpdateNotifyDialog(Context context, boolean z, boolean z2, String enterFrom, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.mForceUpdate = z;
        this.mAutoUpdate = z2;
        this.enterFrom = enterFrom;
        this.mCallType = i;
        String string = context.getString(R.string.__res_0x7f114fd8);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.mUpdatingText = string;
        ?? r6 = new C12FB() { // from class: X.12F2
            @Override // X.C12FB
            public final void LIZ(DownloadInfo downloadInfo) {
            }

            @Override // X.C12FB
            public final void LIZIZ(DownloadInfo downloadInfo) {
            }

            @Override // X.C12FB
            public final void onSuccessed(DownloadInfo downloadInfo) {
                if (this.LIZ.isShowing()) {
                    this.LIZ.initData();
                }
            }

            @Override // X.C12FB
            public final void onProgress(DownloadInfo downloadInfo) {
                UpdateNotifyDialog updateNotifyDialog = this.LIZ;
                if (updateNotifyDialog.mForceUpdate && downloadInfo != null) {
                    updateNotifyDialog.refreshProgress(downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
                }
            }
        };
        this.downloaderListener = r6;
        this.updateDialogActionHandler = new UpdateDialogActionHandler(context, i, z, enterFrom, r6);
        this.overrideImageRes$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(898));
    }
}

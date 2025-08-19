package com.bytedance.ies.dmt.ui.dialog;

import X.C08GV;
import X.C840910Ws2;
import X.InterfaceC1178520gfH;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS531S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tool.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dux.DuxComponentServiceImpl;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class DmtDialog {
    public static float dimAmount = 0.5f;
    public int contentGravity;
    public AlertDialog dialog;
    public boolean isCancelable;
    public boolean isClose;
    public boolean isNegativeIntercept;
    public boolean isPositiveIntercept;
    public boolean isShowOldStyle;
    public LinearLayout mBelowTopLayout;
    public View mCloseView;
    public Context mContext;
    public View mCustomImageView;
    public View mCustumView;
    public View mDividerLine;
    public int mIcon;
    public boolean mLandscape;
    public String mMessage;
    public float mMessageTextSize;
    public DialogInterface.OnClickListener mNegativeListener;
    public String mNegativeText;
    public int mNegativeTextColor;
    public DialogInterface.OnCancelListener mOnCancelListener;
    public DialogInterface.OnClickListener mPositiveListener;
    public String mPositiveText;
    public int mPositiveTextColor;
    public RelativeLayout mRlCustomLayout;
    public RelativeLayout mRootView;
    public TextView mSecondContent;
    public String mSecondMessage;
    public int mThemeRes;
    public String mTitle;
    public int mTopColor;
    public FrameLayout mTopLayout;
    public TextView mTvContent;
    public ImageView mTvImage;
    public TextView mTvLeftButton;
    public TextView mTvLine;
    public TextView mTvRightButton;
    public TextView mTvTitle;
    public View mView;

    public Dialog showDmtDialog() {
        return com_bytedance_ies_dmt_ui_dialog_DmtDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_showDmtDialog(this);
    }

    public static class Builder {
        public boolean isClose;
        public boolean isNegativeIntercept;
        public boolean isPositiveIntercept;
        public boolean isShowOldStyle;
        public Context mContext;
        public View mCustomImageView;
        public View mCustomView;
        public int mIcon;
        public boolean mLandscape;
        public String mMessage;
        public DialogInterface.OnClickListener mNegativeListener;
        public String mNegativeText;
        public int mNegativeTextColor;
        public DialogInterface.OnCancelListener mOnCancelListener;
        public DialogInterface.OnClickListener mPositiveListener;
        public String mPositiveText;
        public int mPositiveTextColor;
        public String mSecondMessage;
        public int mThemeRes;
        public String mTitle;
        public int mTopColor;
        public boolean isCancelable = true;
        public int contentGravity = 17;
        public float mMessageTextSize = -1.0f;

        public Builder enablePositiveButton(boolean z) {
            return this;
        }

        public Builder setButtonBorder() {
            return this;
        }

        public Builder setButtonLayoutVertical() {
            return this;
        }

        public Builder setCustomImageView(View view, int i, int i2) {
            return this;
        }

        public Builder setEnableCloseDarkMode(boolean z) {
            return this;
        }

        public Builder setMentionTextView(DmtTextView dmtTextView) {
            return this;
        }

        public Builder setMessage(CharSequence charSequence) {
            return this;
        }

        public Builder setMessageView(View view) {
            return this;
        }

        public Builder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener) {
            return this;
        }

        public Builder setNeutralButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
            return this;
        }

        public Builder setNeutralButton(String str, DialogInterface.OnClickListener onClickListener) {
            return this;
        }

        public Builder setNeutralButton(String str, DialogInterface.OnClickListener onClickListener, boolean z) {
            return this;
        }

        public Builder setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
            return this;
        }

        public Builder setOnShowListener(DialogInterface.OnShowListener onShowListener) {
            return this;
        }

        public Builder setOnWindowFocusChangedListener(InterfaceC1178520gfH interfaceC1178520gfH) {
            return this;
        }

        public Builder setPositiveButtonHighLight() {
            return this;
        }

        public Builder setSecondMessage(String str, View.OnClickListener onClickListener) {
            return this;
        }

        public Builder setSecondMessageLeftIcon(int i) {
            return this;
        }

        public Builder setSecondMessageRightIcon(int i) {
            return this;
        }

        public DmtDialog create() {
            return new DmtDialog(this, null);
        }

        private void initializeDefaultTextColor() {
            this.mPositiveTextColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mContext, R.color.__res_0x7f06242d);
            this.mNegativeTextColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mContext, R.color.__res_0x7f06242d);
        }

        public Builder setCancelable(boolean z) {
            this.isCancelable = z;
            return this;
        }

        public Builder setContentGravity(int i) {
            this.contentGravity = i;
            return this;
        }

        public Builder setCustomImageView(View view) {
            this.mCustomImageView = view;
            return this;
        }

        public Builder setCustomView(View view) {
            this.mCustomView = view;
            return this;
        }

        public Builder setEnableClose(boolean z) {
            this.isClose = z;
            return this;
        }

        public Builder setIcon(int i) {
            this.mIcon = i;
            return this;
        }

        public Builder setLandscape(boolean z) {
            this.mLandscape = z;
            return this;
        }

        public Builder setMessage(String str) {
            this.mMessage = str;
            return this;
        }

        public Builder setMessageTextSize(float f) {
            this.mMessageTextSize = f;
            return this;
        }

        public Builder setNegativeTextColor(int i) {
            this.mNegativeTextColor = i;
            return this;
        }

        public Builder setOnCancelListener(DialogInterface.OnCancelListener onCancelListener) {
            this.mOnCancelListener = onCancelListener;
            return this;
        }

        public Builder setPositiveTextColor(int i) {
            this.mPositiveTextColor = i;
            return this;
        }

        public Builder setSecondMessage(String str) {
            this.mSecondMessage = str;
            return this;
        }

        public Builder setShowOldStyle(boolean z) {
            this.isShowOldStyle = z;
            return this;
        }

        public Builder setThemeRes(int i) {
            this.mThemeRes = i;
            return this;
        }

        public Builder setTitle(String str) {
            this.mTitle = str;
            return this;
        }

        public Builder setTopBackgroundColor(int i) {
            this.mTopColor = i;
            return this;
        }

        public Builder setMessage(int i) {
            this.mMessage = this.mContext.getString(i);
            return this;
        }

        public Builder setTitle(int i) {
            this.mTitle = this.mContext.getString(i);
            return this;
        }

        public Builder(Context context) {
            this.mContext = context;
            initializeDefaultTextColor();
        }

        public Builder setPositiveButton(String str, DialogInterface.OnClickListener onClickListener) {
            setPositiveButton(str, onClickListener, false);
            return this;
        }

        public Builder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
            setPositiveButton(i, onClickListener, false);
            return this;
        }

        public Builder(Context context, Boolean bool) {
            this.mContext = context;
            initializeDefaultTextColor();
        }

        public Builder setNegativeButton(String str, DialogInterface.OnClickListener onClickListener) {
            setNegativeButton(str, onClickListener, false);
            return this;
        }

        public Builder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
            setNegativeButton(i, onClickListener, false);
            return this;
        }

        public Builder setNegativeButton(String str, DialogInterface.OnClickListener onClickListener, boolean z) {
            this.mNegativeText = str;
            this.mNegativeListener = onClickListener;
            this.isNegativeIntercept = z;
            return this;
        }

        public Builder setPositiveButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
            setPositiveButton(this.mContext.getString(i), onClickListener, z);
            return this;
        }

        public Builder setPositiveButton(String str, DialogInterface.OnClickListener onClickListener, boolean z) {
            this.mPositiveText = str;
            this.mPositiveListener = onClickListener;
            this.isPositiveIntercept = z;
            return this;
        }

        public Builder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener, boolean z) {
            setNegativeButton(this.mContext.getString(i), onClickListener, z);
            return this;
        }

        public Builder setNegativeButton(String str, DialogInterface.OnClickListener onClickListener, boolean z, boolean z2) {
            this.mNegativeText = str;
            this.mNegativeListener = onClickListener;
            this.isNegativeIntercept = z;
            return this;
        }

        public Builder setNegativeButton(int i, DialogInterface.OnClickListener onClickListener, boolean z, boolean z2) {
            this.mNegativeText = this.mContext.getString(i);
            this.mNegativeListener = onClickListener;
            this.isNegativeIntercept = z;
            return this;
        }
    }

    public void dismiss() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public boolean isShowing() {
        AlertDialog alertDialog = this.dialog;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }

    private void initContentView() {
        View dialogView = getDialogView(this.mContext, this.isShowOldStyle);
        this.mView = dialogView;
        this.mTvTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dialogView, R.id.tv_title);
        this.mTvContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.tv_content);
        this.mSecondContent = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.x_n_res_0x7f0a9e3f);
        this.mTvImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.ic_img);
        this.mTvLeftButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.tv_left);
        this.mTvRightButton = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.tv_right);
        this.mTvLine = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.tv_line);
        this.mRootView = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.rootview);
        this.mRlCustomLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.rl_custom_view);
        this.mTopLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.r63);
        this.mBelowTopLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.lz2);
        this.mDividerLine = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.evc);
        this.mCloseView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mView, R.id.cjk);
        asButton(this.mTvLeftButton);
        asButton(this.mTvRightButton);
    }

    public Dialog showDefaultDialog() {
        AlertDialog.Builder builder;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        int i = this.mThemeRes;
        if (i == 0) {
            builder = new AlertDialog.Builder(this.mContext, R.style.__res_0x7f120747);
        } else {
            builder = new AlertDialog.Builder(this.mContext, i);
        }
        if (!TextUtils.isEmpty(this.mTitle)) {
            builder.setTitle(this.mTitle);
        }
        if (!TextUtils.isEmpty(this.mMessage)) {
            builder.setMessage(this.mMessage);
        }
        builder.setPositiveButton(this.mPositiveText, new ACListenerS531S0100000_2(this, 13));
        if (!TextUtils.isEmpty(this.mNegativeText)) {
            builder.setNegativeButton(this.mNegativeText, new ACListenerS531S0100000_2(this, 14));
        }
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.15j2
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                DialogInterface.OnCancelListener onCancelListener = this.a.mOnCancelListener;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(dialogInterface);
                }
            }
        });
        AlertDialog alertDialogCreate = builder.create();
        this.dialog = alertDialogCreate;
        showsWithTryCatch(alertDialogCreate);
        if (!TextUtils.isEmpty(this.mTitle) && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(this.mContext.getResources(), "alertTitle", "id", "android")) > 0) {
            C840910Ws2.LIZJ().LIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.dialog.getWindow(), iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier));
        }
        if (!TextUtils.isEmpty(this.mMessage)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(this.dialog.getWindow(), android.R.id.message);
            synchronized (C840910Ws2.LIZJ()) {
            }
        }
        Button button = this.dialog.getButton(-1);
        if (button != null) {
            C840910Ws2.LIZJ().LIZLLL();
            button.setTypeface(null);
        }
        Button button2 = this.dialog.getButton(-2);
        if (button2 != null) {
            C840910Ws2.LIZJ().LIZLLL();
            button2.setTypeface(null);
        }
        return this.dialog;
    }

    public Dialog com_bytedance_ies_dmt_ui_dialog_DmtDialog__showDmtDialog$___twin___() {
        AlertDialog.Builder builder;
        this.mRootView.setAlpha(0.0f);
        int i = this.mThemeRes;
        if (i == 0) {
            builder = new AlertDialog.Builder(this.mContext);
        } else {
            builder = new AlertDialog.Builder(this.mContext, i);
        }
        builder.setView(this.mView);
        this.mTvTitle.setText(this.mTitle);
        this.mTvContent.setText(this.mMessage);
        this.mTvContent.setGravity(this.contentGravity);
        float f = this.mMessageTextSize;
        if (f > 0.0f) {
            this.mTvContent.setTextSize(f);
        }
        if (TextUtils.isEmpty(this.mMessage)) {
            this.mTvContent.setVisibility(8);
        }
        if (this.mSecondMessage != null) {
            this.mSecondContent.setVisibility(0);
            this.mSecondContent.setText(this.mSecondMessage);
        }
        this.mTvRightButton.setText(this.mPositiveText);
        this.mTvRightButton.setTextColor(this.mPositiveTextColor);
        this.mTopLayout.setBackgroundColor(this.mTopColor);
        if (this.isClose) {
            this.mCloseView.setVisibility(0);
        }
        if (TextUtils.isEmpty(this.mNegativeText)) {
            this.mTvLeftButton.setVisibility(8);
            this.mTvLine.setVisibility(8);
            this.mTvRightButton.setBackgroundResource(R.drawable.__res_0x7f0873a4);
        } else {
            this.mTvLeftButton.setText(this.mNegativeText);
            this.mTvLeftButton.setTextColor(this.mNegativeTextColor);
        }
        if (this.mCustumView != null) {
            this.mTvContent.setVisibility(8);
            this.mTvTitle.setVisibility(8);
            ((ViewGroup.MarginLayoutParams) this.mDividerLine.getLayoutParams()).topMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mRlCustomLayout);
            this.mRlCustomLayout.addView(this.mCustumView);
        }
        titleGone(this.mTitle);
        if (this.mCustomImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.mTopLayout, this.mTvImage);
            this.mTopLayout.addView(this.mCustomImageView, 0, new FrameLayout.LayoutParams(-1, -1));
        } else {
            int i2 = this.mIcon;
            if (i2 > 0) {
                setImageView(this.mTvImage, i2);
            } else {
                this.mTopLayout.setVisibility(8);
                this.mBelowTopLayout.setBackgroundResource(R.drawable.__res_0x7f0873b2);
            }
        }
        builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.15j3
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                DialogInterface.OnCancelListener onCancelListener = this.a.mOnCancelListener;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(dialogInterface);
                }
            }
        });
        builder.setCancelable(this.isCancelable);
        this.dialog = builder.create();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTvLeftButton, new ACListenerS40S0100000_2(this, 1086));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mTvRightButton, new ACListenerS40S0100000_2(this, 1087));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCloseView, new ACListenerS40S0100000_2(this, 1088));
        setLayoutParams(this.dialog);
        return this.dialog;
    }

    private void asButton(View view) {
        ViewCompat.setAccessibilityDelegate(view, new AccessibilityDelegateCompat() { // from class: X.0Ly1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                if (accessibilityNodeInfoCompat != null) {
                    accessibilityNodeInfoCompat.setClassName(Button.class.getName());
                }
            }
        });
    }

    public static Dialog com_bytedance_ies_dmt_ui_dialog_DmtDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_showDmtDialog(DmtDialog dmtDialog) {
        Dialog dialogCom_bytedance_ies_dmt_ui_dialog_DmtDialog__showDmtDialog$___twin___ = dmtDialog.com_bytedance_ies_dmt_ui_dialog_DmtDialog__showDmtDialog$___twin___();
        DialogLancet.addEyeProtectionMaskView(dialogCom_bytedance_ies_dmt_ui_dialog_DmtDialog__showDmtDialog$___twin___, DialogType.DMT_DIALOG);
        return dialogCom_bytedance_ies_dmt_ui_dialog_DmtDialog__showDmtDialog$___twin___;
    }

    private void showsWithTryCatch(Dialog dialog) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.di.dmt3", "sho14wtrcat1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void dismissWithTryCatch(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.di.dmt3", "diswtrcat1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private void titleGone(String str) {
        if (TextUtils.isEmpty(str)) {
            this.mTvTitle.setVisibility(8);
            if (TextUtils.isEmpty(this.mSecondMessage)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mTvContent.getLayoutParams();
                layoutParams.topMargin = (int) DuxUnitExtensionKt.LIZ(this.mContext, 32.0f);
                layoutParams.bottomMargin = (int) DuxUnitExtensionKt.LIZ(this.mContext, 8.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mTvContent, layoutParams);
            }
        }
    }

    public DmtDialog(Builder builder) {
        this.mContext = builder.mContext;
        this.mIcon = builder.mIcon;
        this.mTitle = builder.mTitle;
        this.mMessage = builder.mMessage;
        this.mSecondMessage = builder.mSecondMessage;
        this.mNegativeText = builder.mNegativeText;
        this.mPositiveText = builder.mPositiveText;
        this.mPositiveListener = builder.mPositiveListener;
        this.mNegativeListener = builder.mNegativeListener;
        this.mCustumView = builder.mCustomView;
        this.mCustomImageView = builder.mCustomImageView;
        this.mTopColor = builder.mTopColor;
        this.mThemeRes = builder.mThemeRes;
        this.isShowOldStyle = builder.isShowOldStyle;
        this.isClose = builder.isClose;
        this.isNegativeIntercept = builder.isNegativeIntercept;
        this.isPositiveIntercept = builder.isPositiveIntercept;
        this.isCancelable = builder.isCancelable;
        this.contentGravity = builder.contentGravity;
        this.mNegativeTextColor = builder.mNegativeTextColor;
        this.mPositiveTextColor = builder.mPositiveTextColor;
        this.mMessageTextSize = builder.mMessageTextSize;
        this.mOnCancelListener = builder.mOnCancelListener;
        this.mLandscape = builder.mLandscape;
        initContentView();
    }

    private void setLayoutParams(Dialog dialog) {
        try {
            viewAnim(true, this.mRootView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
            Window window = dialog.getWindow();
            if (window == null) {
                return;
            }
            window.setBackgroundDrawableResource(R.color.SDQuaternary);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = dimAmount;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            attributes.gravity = 1;
            if (this.isShowOldStyle) {
                attributes.width = (int) (ScreenUtils.getScreenWidth(this.mContext) - (DuxUnitExtensionKt.LIZ(this.mContext, 40.0f) * 2.0f));
            } else {
                float f = 280.0f;
                if (!this.mLandscape) {
                    attributes.width = (int) DuxUnitExtensionKt.LIZ(dialog.getContext(), 280.0f);
                } else {
                    Context context = dialog.getContext();
                    if (!DuxComponentServiceImpl.LIZ().isPad()) {
                        f = 246.0f;
                    }
                    attributes.width = (int) DuxUnitExtensionKt.LIZ(context, f);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setAttributes(attributes);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.di.dmt3", "selayp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public /* synthetic */ DmtDialog(Builder builder, ACListenerS531S0100000_2 aCListenerS531S0100000_2) {
        this(builder);
    }

    private void setImageView(ImageView imageView, int i) {
        imageView.setImageResource(i);
    }

    public static void viewAnim(boolean z, View view) {
        if (view == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view, new C08GV(view, z));
    }

    private View getDialogView(Context context, boolean z) {
        boolean zIsPad = DuxComponentServiceImpl.LIZ().isPad();
        int i = R.layout.__res_0x7f0d1f48;
        if (zIsPad) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            if (!z) {
                i = R.layout.__res_0x7f0d1f49;
            }
            return layoutInflaterFrom.inflate(i, (ViewGroup) null);
        }
        LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
        if (!z) {
            i = R.layout.__res_0x7f0d1f46;
        }
        return layoutInflaterFrom2.inflate(i, (ViewGroup) null);
    }
}

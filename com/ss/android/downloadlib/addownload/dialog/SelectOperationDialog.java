package com.ss.android.downloadlib.addownload.dialog;

import X.C0XNL;
import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;

/* loaded from: classes23.dex */
public class SelectOperationDialog extends Dialog implements IReserveWifiView {
    public Activity mActivity;
    public TextView mCancelView;
    public TextView mConfirmView;
    public IDeleteBtnListener mDeleteBtnListener;
    public String mDeleteBtnText;
    public TextView mDeleteView;
    public boolean mIsFromConfirm;
    public boolean mIsFromDelete;
    public String mMessage;
    public TextView mMessageView;
    public String mNegativeBtnText;
    public String mPositiveBtnText;
    public ISelectOperationListener mSelectOperationListener;

    public void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // com.ss.android.downloadlib.addownload.dialog.IReserveWifiView
    public int getCancelViewId() {
        return R.id.bz6;
    }

    @Override // com.ss.android.downloadlib.addownload.dialog.IReserveWifiView
    public int getConfirmViewId() {
        return R.id.edp;
    }

    public int getDeleteViewId() {
        return R.id.fvk;
    }

    @Override // com.ss.android.downloadlib.addownload.dialog.IReserveWifiView
    public int getLayoutId() {
        return R.layout.__res_0x7f0d378e;
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void clickCancel() {
        dismiss();
    }

    public void confirm() {
        this.mIsFromConfirm = true;
        dismiss();
    }

    public void delete() {
        this.mIsFromDelete = true;
        dismiss();
    }

    /* loaded from: classes35.dex */
    public static class Builder {
        public Activity mActivity;
        public boolean mCancelableOnTouchOutside;
        public IDeleteBtnListener mDeleteBtnListener;
        public String mDeleteBtnText;
        public String mMessage;
        public String mNegativeBtnText;
        public String mPositiveBtnText;
        public ISelectOperationListener mSelectOperationListener;

        public SelectOperationDialog build() {
            return new SelectOperationDialog(this.mActivity, this.mMessage, this.mPositiveBtnText, this.mNegativeBtnText, this.mDeleteBtnText, this.mCancelableOnTouchOutside, this.mSelectOperationListener, this.mDeleteBtnListener);
        }

        public Builder setCancelableOnTouchOutside(boolean z) {
            this.mCancelableOnTouchOutside = z;
            return this;
        }

        public Builder setDeleteBtnListener(IDeleteBtnListener iDeleteBtnListener) {
            this.mDeleteBtnListener = iDeleteBtnListener;
            return this;
        }

        public Builder setDeleteBtnText(String str) {
            this.mDeleteBtnText = str;
            return this;
        }

        public Builder setMessage(String str) {
            this.mMessage = str;
            return this;
        }

        public Builder setNegativeBtnText(String str) {
            this.mNegativeBtnText = str;
            return this;
        }

        public Builder setPositiveBtnText(String str) {
            this.mPositiveBtnText = str;
            return this;
        }

        public Builder setSelectOperationListener(ISelectOperationListener iSelectOperationListener) {
            this.mSelectOperationListener = iSelectOperationListener;
            return this;
        }

        public Builder(Activity activity) {
            this.mActivity = activity;
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!this.mActivity.isFinishing()) {
            this.mActivity.finish();
        }
        if (this.mIsFromConfirm) {
            this.mSelectOperationListener.confirm();
        } else if (this.mIsFromDelete) {
            this.mDeleteBtnListener.delete();
        } else {
            this.mSelectOperationListener.cancel();
        }
    }

    private void init() {
        setContentView(LayoutInflater.from(this.mActivity.getApplicationContext()).inflate(getLayoutId(), (ViewGroup) null));
        this.mConfirmView = (TextView) findViewById(getConfirmViewId());
        this.mCancelView = (TextView) findViewById(getCancelViewId());
        this.mMessageView = (TextView) findViewById(R.id.qs_);
        this.mDeleteView = (TextView) findViewById(R.id.fvk);
        if (!TextUtils.isEmpty(this.mPositiveBtnText)) {
            this.mConfirmView.setText(this.mPositiveBtnText);
        }
        if (!TextUtils.isEmpty(this.mNegativeBtnText)) {
            this.mCancelView.setText(this.mNegativeBtnText);
        }
        if (!TextUtils.isEmpty(this.mDeleteBtnText)) {
            this.mDeleteView.setText(this.mDeleteBtnText);
        } else {
            this.mDeleteView.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.mMessage)) {
            this.mMessageView.setText(this.mMessage);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mConfirmView, new View.OnClickListener() { // from class: com.ss.android.downloadlib.addownload.dialog.SelectOperationDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$1__onClick$___twin___(View view) {
                SelectOperationDialog.this.confirm();
            }

            public static void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.di.SelectOperationDialog$1", "com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancelView, new View.OnClickListener() { // from class: com.ss.android.downloadlib.addownload.dialog.SelectOperationDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$2__onClick$___twin___(View view) {
                SelectOperationDialog.this.clickCancel();
            }

            public static void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.di.SelectOperationDialog$2", "com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDeleteView, new View.OnClickListener() { // from class: com.ss.android.downloadlib.addownload.dialog.SelectOperationDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$3__onClick$___twin___(View view) {
                SelectOperationDialog.this.delete();
            }

            public static void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.di.SelectOperationDialog$3", "com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void INVOKESPECIAL_com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(SelectOperationDialog selectOperationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(selectOperationDialog, false);
        }
        selectOperationDialog.com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog__hide$___twin___();
    }

    public static void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(SelectOperationDialog selectOperationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(selectOperationDialog, true);
        }
        selectOperationDialog.com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog__onStart$___twin___();
    }

    public static void com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(SelectOperationDialog selectOperationDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(selectOperationDialog, false);
        }
        selectOperationDialog.com_ss_android_downloadlib_addownload_dialog_SelectOperationDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public SelectOperationDialog(Activity activity, String str, String str2, String str3, String str4, boolean z, ISelectOperationListener iSelectOperationListener, IDeleteBtnListener iDeleteBtnListener) {
        super(activity, R.style.__res_0x7f120b73);
        this.mActivity = activity;
        this.mSelectOperationListener = iSelectOperationListener;
        this.mMessage = str;
        this.mPositiveBtnText = str2;
        this.mNegativeBtnText = str3;
        this.mDeleteBtnText = str4;
        this.mDeleteBtnListener = iDeleteBtnListener;
        setCanceledOnTouchOutside(z);
        init();
    }
}

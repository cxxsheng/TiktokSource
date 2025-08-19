package com.bytedance.minigame.merge.appbase.auth.ui.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.auth.ui.BaseView;
import com.bytedance.minigame.merge.appbase.auth.util.AuthDialogUtil;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener;
import com.bytedance.minigame.merge.cpapi.impl.handler.device.ScreenOrientationService;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AuthDialogImpl implements IAuthDialog {
    public Activity mActivity;
    public final BaseView mAuthView;
    public final BaseView mBaseView;
    public final BdpAppContext mBdpContext;
    public Dialog mDialog;
    public OnScreenOrientationChangedListener mOnScreenOrientationChangedListener = new OnScreenOrientationChangedListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.dialog.AuthDialogImpl.1
        @Override // com.bytedance.minigame.merge.cpapi.impl.handler.device.OnScreenOrientationChangedListener
        public void onScreenOrientationChanged(int i) {
            AuthDialogImpl.this.mBaseView.adjustMultiPermissionDialogStyle();
        }
    };
    public final View mRealView;

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public View getContentView() {
        return this.mRealView;
    }

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public void dismiss() {
        Dialog dialog = this.mDialog;
        if (dialog != null && dialog.isShowing()) {
            this.mDialog.dismiss();
        }
        ((ScreenOrientationService) this.mBdpContext.getService(ScreenOrientationService.class)).unregisterOnScreenOrientationChangedListener(this.mOnScreenOrientationChangedListener);
    }

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public void show() {
        Activity currentActivity = this.mActivity;
        if ((currentActivity != null || (currentActivity = this.mBdpContext.getCurrentActivity()) != null) && !currentActivity.isFinishing()) {
            this.mDialog = AuthDialogUtil.generatePermissionDialog(this.mBdpContext, currentActivity, this.mRealView, false);
        }
        Dialog dialog = this.mDialog;
        if (dialog != null && !dialog.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.mDialog);
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public void setResultListener(AppAuthResultListener appAuthResultListener) {
        BaseView baseView = this.mAuthView;
        if (baseView != null) {
            baseView.setResultListener(appAuthResultListener);
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public void setEventListener(final IAuthDialog.OnAuthEventListener onAuthEventListener) {
        BaseView baseView = this.mAuthView;
        if (baseView != null) {
            baseView.setEventListener(new BaseView.AuthViewEventListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.dialog.AuthDialogImpl.2
                @Override // com.bytedance.minigame.merge.appbase.auth.ui.BaseView.AuthViewEventListener
                public void onAuthEvent(AuthEvent authEvent, JSONObject jSONObject) {
                    onAuthEventListener.onAuthEvent(AuthDialogImpl.this, authEvent, jSONObject);
                }
            });
        }
    }

    public AuthDialogImpl(BdpAppContext bdpAppContext, Activity activity, BaseView baseView) {
        this.mAuthView = baseView;
        this.mBdpContext = bdpAppContext;
        this.mActivity = activity;
        this.mRealView = baseView.render();
        this.mBaseView = baseView;
        ((ScreenOrientationService) bdpAppContext.getService(ScreenOrientationService.class)).registerOnScreenOrientationChangedListener(this.mOnScreenOrientationChangedListener);
    }
}

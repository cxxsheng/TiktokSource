package com.tt.miniapp.permission.ui.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewEventListener;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.permission.AuthDialogUtil;
import com.tt.miniapp.permission.ui.BaseAuthView;
import com.tt.miniapp.permission.ui.BaseLynxAuthView;
import com.tt.miniapp.permission.ui.BaseNativeAuthView;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class AuthDialogImpl implements IAuthDialog {
    public final BaseAuthView mAuthView;
    public final BdpAppContext mBdpContext;
    public Dialog mDialog;
    public View mRealView;

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public View getContentView() {
        return this.mRealView;
    }

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public void dismiss() {
        BaseAuthView baseAuthView = this.mAuthView;
        if (baseAuthView instanceof BaseNativeAuthView) {
            Dialog dialog = this.mDialog;
            if (dialog != null && dialog.isShowing()) {
                this.mDialog.dismiss();
                return;
            }
            return;
        }
        if (!(baseAuthView instanceof BaseLynxAuthView)) {
            return;
        }
        ((BaseLynxAuthView) baseAuthView).close();
    }

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public void show() {
        View view;
        BaseAuthView baseAuthView = this.mAuthView;
        if (baseAuthView instanceof BaseNativeAuthView) {
            Activity injectActivity = ((AuthorizationService) this.mBdpContext.getService(AuthorizationService.class)).getAuthorizeManager().getInjectActivity();
            if ((injectActivity != null || (injectActivity = this.mBdpContext.getCurrentActivity()) != null) && !injectActivity.isFinishing() && this.mDialog == null && (view = this.mRealView) != null) {
                this.mDialog = AuthDialogUtil.generatePermissionDialog(this.mBdpContext, injectActivity, view, false);
            }
            Dialog dialog = this.mDialog;
            if (dialog != null && !dialog.isShowing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.mDialog);
                return;
            }
            return;
        }
        if (!(baseAuthView instanceof BaseLynxAuthView)) {
            return;
        }
        ((BaseLynxAuthView) baseAuthView).open();
    }

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public void setResultListener(AppAuthResultListener appAuthResultListener) {
        BaseAuthView baseAuthView = this.mAuthView;
        if (baseAuthView != null) {
            baseAuthView.setResultListener(appAuthResultListener);
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog
    public void setEventListener(final IAuthDialog.OnAuthEventListener onAuthEventListener) {
        BaseAuthView baseAuthView = this.mAuthView;
        if (baseAuthView != null) {
            baseAuthView.setEventListener(new AuthViewEventListener() { // from class: com.tt.miniapp.permission.ui.dialog.AuthDialogImpl.1
                @Override // com.bytedance.bdp.appbase.auth.ui.entity.AuthViewEventListener
                public void onAuthEvent(AuthEvent authEvent, JSONObject jSONObject) {
                    onAuthEventListener.onAuthEvent(AuthDialogImpl.this, authEvent, jSONObject);
                }
            });
        }
    }

    public AuthDialogImpl(BdpAppContext bdpAppContext, BaseAuthView baseAuthView) {
        this.mAuthView = baseAuthView;
        this.mBdpContext = bdpAppContext;
        if (baseAuthView instanceof BaseNativeAuthView) {
            this.mRealView = ((BaseNativeAuthView) baseAuthView).render();
        }
    }
}

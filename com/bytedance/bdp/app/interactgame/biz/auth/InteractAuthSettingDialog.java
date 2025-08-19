package com.bytedance.bdp.app.interactgame.biz.auth;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.tt.miniapp.view.AppbrandSwitch;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractAuthSettingDialog extends Dialog {
    public final BdpAppContext appContext;
    public final Function1<JSONObject, Unit> callback;
    public final ILifecycleObserver mAppLifeCycle;

    public void com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final Function1<JSONObject, Unit> getCallback() {
        return this.callback;
    }

    public final ILifecycleObserver getMAppLifeCycle() {
        return this.mAppLifeCycle;
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(InteractAuthSettingDialog interactAuthSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(interactAuthSettingDialog, false);
        }
        interactAuthSettingDialog.com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog__hide$___twin___();
    }

    public static void com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(InteractAuthSettingDialog interactAuthSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(interactAuthSettingDialog, true);
        }
        interactAuthSettingDialog.com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog__onStart$___twin___();
    }

    public static void com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(InteractAuthSettingDialog interactAuthSettingDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(interactAuthSettingDialog, false);
        }
        interactAuthSettingDialog.com_bytedance_bdp_app_interactgame_biz_auth_InteractAuthSettingDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        setContentView(R.layout.__res_0x7f0d24b8);
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.phw).getLayoutParams();
        layoutParams.height = (int) UIUtils.dip2Px(getContext(), 340.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.phw), layoutParams);
        BdpTitleBar.Companion companion = BdpTitleBar.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(this, 1);
        companion.getClass();
        BdpTitleBar bdpTitleBarLIZ = BdpTitleBar.Companion.LIZ(context, false, aLambdaS895S0100000_11);
        String string = ResUtils.getString(R.string.__res_0x7f115ab9);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.microapp_m_settings)");
        bdpTitleBarLIZ.setTitle(string, false);
        bdpTitleBarLIZ.getDrawableStyle().setBackIconDrawable(ResUtils.getDrawable(R.drawable.__res_0x7f0809b9));
        bdpTitleBarLIZ.setLeftViewState(BdpTitleBar.LeftViewState.BACK);
        bdpTitleBarLIZ.setCapsuleContainerVisibility(false);
        bdpTitleBarLIZ.setFeedbackIconVisibility(false);
        ((ViewGroup) findViewById(R.id.phw)).addView(bdpTitleBarLIZ, 0);
        findViewById(R.id.phw).setBackground(ResUtils.getDrawable(R.drawable.__res_0x7f084683));
        ((TextView) findViewById(R.id.no4)).setText(getContext().getString(R.string.__res_0x7f11595a, this.appContext.getAppInfo().getAppName()));
        final AuthorizeManager authorizeManager = ((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager();
        boolean z = false;
        for (final BdpPermission bdpPermission : authorizeManager.getUserDefinablePermissionList()) {
            if (authorizeManager.hasRequestedBefore(bdpPermission)) {
                View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d1d71, (ViewGroup) findViewById(R.id.nmt));
                TextView textView = (TextView) findViewById(R.id.l2t);
                Context context2 = viewInflate.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                textView.setText(bdpPermission.getPermissionName(context2));
                AppbrandSwitch appbrandSwitch = (AppbrandSwitch) findViewById(R.id.l2x);
                appbrandSwitch.setTag(Integer.valueOf(bdpPermission.getPermissionId()));
                appbrandSwitch.setChecked(authorizeManager.isGranted(bdpPermission));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(appbrandSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.0J8X
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                        String str;
                        Object tag = compoundButton.getTag();
                        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.Int");
                        authorizeManager.setGranted(((Integer) tag).intValue(), z2);
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("authScope", bdpPermission.getPermissionScope());
                            if (z2) {
                                str = "on";
                            } else {
                                str = "off";
                            }
                            jSONObject.put("status", str);
                            Result.m1866constructorimpl(jSONObject.put("authStatus", "onSettingClick"));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.biz.aut.InteractAuthSettingDialog$onCreate$2$1$1$1", "onCheckedChanged", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                        this.getCallback().invoke(jSONObject);
                    }
                });
                z = true;
            }
        }
        if (!z) {
            UIUtils.setViewVisibility(findViewById(R.id.nod), 0);
            UIUtils.setViewVisibility(findViewById(R.id.no2), 8);
            ((TextView) findViewById(R.id.nod)).setText(getContext().getString(R.string.__res_0x7f115957, this.appContext.getAppInfo().getAppName()));
        }
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setWindowAnimations(R.style.microapp_i_BottomDialogAnimation);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public InteractAuthSettingDialog(BdpAppContext appContext, Function1<? super JSONObject, Unit> callback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = appContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        super(currentActivity, R.style.__res_0x7f1204d1);
        this.appContext = appContext;
        this.callback = callback;
        ILifecycleObserver iLifecycleObserver = new ILifecycleObserver() { // from class: X.0J8a
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    this.a.dismiss();
                }
            }
        };
        this.mAppLifeCycle = iLifecycleObserver;
        appContext.addLifeObserver(iLifecycleObserver);
    }
}

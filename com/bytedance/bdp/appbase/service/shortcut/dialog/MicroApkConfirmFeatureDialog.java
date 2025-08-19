package com.bytedance.bdp.appbase.service.shortcut.dialog;

import X.C1356605Cn;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class MicroApkConfirmFeatureDialog extends WindowAdapterDialog {
    public static final C1356605Cn Companion = new Object() { // from class: X.05Cn
    };
    public final BdpAppContext appContext;
    public final int desireHeight;
    public final String developer;

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final int getDesireHeight() {
        return this.desireHeight;
    }

    public final String getDeveloper() {
        return this.developer;
    }

    private final void initContent() {
        ((TextView) findViewById(R.id.q5c)).setTypeface(Typeface.defaultFromStyle(1));
        String string = getContext().getString(R.string.__res_0x7f110cb0, this.appContext.getAppInfo().getAppName(), this.developer);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri….getAppName(), developer)");
        ((TextView) findViewById(R.id.q5b)).setText(string);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog, android.app.Dialog
    public void onStart() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        INVOKESPECIAL_com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmFeatureDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = null;
        if (window != null) {
            window.setBackgroundDrawable(null);
        }
        Window window2 = getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, MessageConstant.MessageType.MESSAGE_ALARM);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 512);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, 67108864);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window5, 1024);
        }
        Window window6 = getWindow();
        if (window6 != null) {
            window6.setWindowAnimations(R.style.__res_0x7f120979);
        }
        Window window7 = getWindow();
        if (window7 != null) {
            window7.setBackgroundDrawableResource(R.drawable.__res_0x7f0809e5);
        }
        Window window8 = getWindow();
        if (window8 != null && (attributes = window8.getAttributes()) != null) {
            attributes.gravity = 80;
            attributes.width = WindowAdapterUtil.getScreenAvailableWidth(getContext());
            attributes.height = this.desireHeight;
        }
        Window window9 = getWindow();
        if (window9 != null) {
            window9.setAttributes(attributes);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_bdp_appbase_service_shortcut_dialog_MicroApkConfirmFeatureDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(WindowAdapterDialog windowAdapterDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(windowAdapterDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0593);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q5a), new ACListenerS40S0100000_2(this, 1036));
        setCanceledOnTouchOutside(true);
        initContent();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MicroApkConfirmFeatureDialog(BdpAppContext appContext, int i, String developer) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(developer, "developer");
        Activity currentActivity = appContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        super(currentActivity, R.style.__res_0x7f12067e);
        this.appContext = appContext;
        this.desireHeight = i;
        this.developer = developer;
    }
}

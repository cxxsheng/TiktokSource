package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation;

import X.C840900Ws1;
import X.InterfaceC1016570cS4;
import Y.ADListenerS709S0100000_23;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyHalfAnimFullDialog extends AppCompatDialog {
    public View animContainer;
    public DuxImageView animImgView;
    public final InterfaceC1016570cS4 callback;
    public ConfigTouchableView container;
    public View maskView;

    public final View getAnimContainer() {
        return this.animContainer;
    }

    public final DuxImageView getAnimImgView() {
        return this.animImgView;
    }

    public final View getMaskView() {
        return this.maskView;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_dismissanimation_NearbyHalfAnimFullDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        this.callback.onStart();
    }

    public final void initView() {
        this.animImgView = (DuxImageView) findViewById(R.id.awl);
        this.animContainer = findViewById(R.id.awg);
        this.container = (ConfigTouchableView) findViewById(R.id.container);
        this.maskView = findViewById(R.id.awn);
    }

    private final void initWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        WindowInsetsControllerCompat windowInsetsController;
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            supportRequestWindowFeature(1);
        }
        setContentView(R.layout.__res_0x7f0d26bc);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawableResource(R.color.transparent);
            WindowCompat.setDecorFitsSystemWindows(window2, false);
            window2.setLayout(-1, C840900Ws1.LIZIZ());
            if (Build.VERSION.SDK_INT >= 28) {
                WindowManager.LayoutParams attributes = window2.getAttributes();
                attributes.layoutInDisplayCutoutMode = 1;
                window2.setAttributes(attributes);
            }
            window2.setWindowAnimations(R.style.__res_0x7f1209a1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
            window2.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), 9472);
        }
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null && (windowInsetsController = ViewCompat.getWindowInsetsController(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView)) != null) {
            windowInsetsController.setAppearanceLightStatusBars(false);
        }
    }

    public final void setDialogClickable(boolean z) {
        ConfigTouchableView configTouchableView = this.container;
        if (configTouchableView != null) {
            configTouchableView.setTouchable(z);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_locallife_aweme_groupon_bizmodule_halfdialog_dismissanimation_NearbyHalfAnimFullDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AppCompatDialog appCompatDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(appCompatDialog);
        }
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initWindow();
        setCancelable(false);
        initView();
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0cS3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.callback.onShow();
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS709S0100000_23(this, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyHalfAnimFullDialog(Context context, InterfaceC1016570cS4 callback) {
        super(context, R.style.__res_0x7f1209a0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }
}

package com.bytedance.android.shopping.mall.widget;

import X.C1261570ipE;
import X.C5643021u;
import X.C589310MxC;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MallToast extends Dialog {
    public static final C589310MxC Companion = new Object() { // from class: X.0MxC
    };
    public boolean attachedToWindow;
    public TextView contentText;
    public final Handler handler;
    public final Runnable hideToastTask;
    public final int initOffsetY;
    public int showOffsetX;
    public int showOffsetY;
    public View toastContainer;

    public void com_bytedance_android_shopping_mall_widget_MallToast__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_shopping_mall_widget_MallToast__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_shopping_mall_widget_MallToast_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_shopping_mall_widget_MallToast__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_shopping_mall_widget_MallToast_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        this.attachedToWindow = true;
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_shopping_mall_widget_MallToast_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_shopping_mall_widget_MallToast_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final void hidePopupToast() {
        C5643021u.LIZIZ(new ALambdaS850S0100000_19(this, 56));
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.attachedToWindow = false;
        QmiHandler.removeCallbacks2(this.handler, this.hideToastTask);
    }

    public static void INVOKESPECIAL_com_bytedance_android_shopping_mall_widget_MallToast_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_shopping_mall_widget_MallToast_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(MallToast mallToast) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(mallToast, false);
        }
        mallToast.com_bytedance_android_shopping_mall_widget_MallToast__hide$___twin___();
    }

    public static void com_bytedance_android_shopping_mall_widget_MallToast_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(MallToast mallToast) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(mallToast, true);
        }
        mallToast.com_bytedance_android_shopping_mall_widget_MallToast__onStart$___twin___();
    }

    public static void com_bytedance_android_shopping_mall_widget_MallToast_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(MallToast mallToast) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(mallToast, false);
        }
        mallToast.com_bytedance_android_shopping_mall_widget_MallToast__onStop$___twin___();
    }

    public final void setCornerRadius(float f) {
        Drawable background;
        View view = this.toastContainer;
        if (view != null && (background = view.getBackground()) != null && (background instanceof GradientDrawable)) {
            ((GradientDrawable) background).setCornerRadius(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MallToast(Context context) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super(context, R.style.__res_0x7f12075e);
        Intrinsics.checkNotNullParameter(context, "context");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MallToast_<init>_handler");
        this.handler = transmitHandler;
        this.hideToastTask = new Runnable() { // from class: X.0VcX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.hidePopupToast();
            }
        };
        this.initOffsetY = -UIUtils.getStatusBarHeight(context);
        try {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0e15, (ViewGroup) null);
            this.toastContainer = viewInflate != null ? (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g1h) : null;
            this.contentText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.g1i);
            setContentView(viewInflate);
            Window window = getWindow();
            if (window != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
            }
            Window window2 = getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 32);
            }
            Window window3 = getWindow();
            if (window3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window3, 16);
            }
            Window window4 = getWindow();
            if (window4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, 512);
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.setLayout(-2, -2);
            }
            Window window6 = getWindow();
            if (window6 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window6)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setTag("ignore_eye_protection");
            }
            Window window7 = getWindow();
            if (window7 != null) {
                window7.setGravity(17);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.w.MallToast", "<i", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void setShowOffset(int i, int i2) {
        this.showOffsetX = i;
        this.showOffsetY = i2;
    }

    public final void makeShow(final String message, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(message, "message");
        C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.shopping.mall.widget.MallToast.makeShow.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                MallToast.this.showToastInner(message, i, i2);
                return Unit.INSTANCE;
            }
        });
    }

    public final void showToastInner(String str, int i, int i2) {
        WindowManager.LayoutParams attributes;
        if (i > 0 && str.length() != 0) {
            QmiHandler.removeCallbacks2(this.handler, this.hideToastTask);
            hidePopupToast();
            try {
                TextView textView = this.contentText;
                if (textView != null) {
                    textView.setText(str);
                }
                Window window = getWindow();
                if (window != null) {
                    window.setGravity(i2);
                }
                Window window2 = getWindow();
                if (window2 != null && (attributes = window2.getAttributes()) != null) {
                    attributes.x = this.showOffsetX;
                    attributes.y = this.showOffsetY + this.initOffsetY;
                }
                Window window3 = getWindow();
                if (window3 != null) {
                    window3.setWindowAnimations(R.style.__res_0x7f12075e);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
                this.handler.postDelayed(this.hideToastTask, i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.w.MallToast", "showToastInner", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }
}

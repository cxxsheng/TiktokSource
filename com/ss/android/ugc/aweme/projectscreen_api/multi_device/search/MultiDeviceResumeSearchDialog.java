package com.ss.android.ugc.aweme.projectscreen_api.multi_device.search;

import X.C07GR;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MultiDeviceResumeSearchDialog extends AbsMultiDeviceResumeSearchDialog {
    public static final C07GR Companion = new C07GR();
    public static boolean isLive;
    public static WeakReference<AbsMultiDeviceResumeSearchDialog> searchDialogInst;
    public static MultiDeviceSearchView searchView;
    public FrameLayout contentContainer;
    public boolean mIsLive;
    public WeakReference<AbsMultiDeviceResumeSearchDialog> searchDialogInst$1;

    private final MultiDeviceSearchView getSearchView() {
        ScreenMode screenMode;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (getMIsVertical()) {
            screenMode = ScreenMode.PORTRAIT;
        } else {
            screenMode = ScreenMode.LANDSCAPE;
        }
        return new MultiDeviceSearchView(context, null, 0, screenMode, this.mIsLive);
    }

    @Override // com.ss.android.ugc.aweme.projectscreen_api.multi_device.search.AbsMultiDeviceResumeSearchDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_projectscreen_api_multi_device_search_MultiDeviceResumeSearchDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setDimAmount(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, Integer.MIN_VALUE, Integer.MIN_VALUE);
            window.setWindowAnimations(R.style.__res_0x7f1208fd);
            window.setGravity(5);
            window.setLayout(-2, -1);
        }
    }

    private final void hideSystemBar() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        WindowManager.LayoutParams attributes = null;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            Window window2 = getWindow();
            if (window2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 201327616);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) | 4 | 1024 | 2 | 512);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setGravity(5);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setLayout(-2, -1);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Window window5 = getWindow();
            if (window5 != null && (attributes = window5.getAttributes()) != null) {
                attributes.layoutInDisplayCutoutMode = 1;
            }
            Window window6 = getWindow();
            if (window6 != null) {
                window6.setAttributes(attributes);
            }
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_projectscreen_api_multi_device_search_MultiDeviceResumeSearchDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(AbsMultiDeviceResumeSearchDialog absMultiDeviceResumeSearchDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(absMultiDeviceResumeSearchDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!getMIsVertical()) {
            hideSystemBar();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        AbsMultiDeviceResumeSearchDialog absMultiDeviceResumeSearchDialog;
        requestWindowFeature(1);
        super.onCreate(bundle);
        WeakReference<AbsMultiDeviceResumeSearchDialog> weakReference = this.searchDialogInst$1;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<AbsMultiDeviceResumeSearchDialog> weakReference2 = this.searchDialogInst$1;
            if (weakReference2 != null && (absMultiDeviceResumeSearchDialog = weakReference2.get()) != null) {
                try {
                    if (absMultiDeviceResumeSearchDialog.isShowing()) {
                        absMultiDeviceResumeSearchDialog.dismiss();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.mul10.sea.mul69", "oc", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            WeakReference<AbsMultiDeviceResumeSearchDialog> weakReference3 = this.searchDialogInst$1;
            if (weakReference3 != null) {
                weakReference3.clear();
            }
        }
        this.searchDialogInst$1 = new WeakReference<>(this);
        setContentView(R.layout.__res_0x7f0d2631);
        this.contentContainer = (FrameLayout) findViewById(R.id.content_container);
        MultiDeviceSearchView searchView2 = getSearchView();
        searchView = searchView2;
        isLive = this.mIsLive;
        if (searchView2 != null) {
            FrameLayout frameLayout = this.contentContainer;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            }
            FrameLayout frameLayout2 = this.contentContainer;
            if (frameLayout2 != null) {
                frameLayout2.addView(searchView2);
            }
        }
        hideSystemBar();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiDeviceResumeSearchDialog(MultiDeviceSearchView view, Context context, boolean z, boolean z2) {
        super(context, z);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(context, "context");
        this.mIsLive = z2;
    }
}

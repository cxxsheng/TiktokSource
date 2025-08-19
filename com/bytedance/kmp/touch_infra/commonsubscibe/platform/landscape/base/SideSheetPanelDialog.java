package com.bytedance.kmp.touch_infra.commonsubscibe.platform.landscape.base;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class SideSheetPanelDialog extends SideSheetDialog {
    public static final int $stable = 8;
    public Function1<? super MotionEvent, Boolean> dispatchTouchEvent;
    public Function0<Boolean> interceptDialogCancelCallback;
    public Function0<Boolean> onDialogBackPressCallback;
    public View.OnClickListener outsideClickListener;

    public final Function1<MotionEvent, Boolean> getDispatchTouchEvent() {
        return this.dispatchTouchEvent;
    }

    public final Function0<Boolean> getInterceptDialogCancelCallback() {
        return this.interceptDialogCancelCallback;
    }

    public final Function0<Boolean> getOnDialogBackPressCallback() {
        return this.onDialogBackPressCallback;
    }

    public final View.OnClickListener getOutsideClickListener() {
        return this.outsideClickListener;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        Function0<Boolean> function0 = this.interceptDialogCancelCallback;
        if (function0 != null && function0.invoke().booleanValue()) {
            return;
        }
        super.cancel();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Function0<Boolean> function0 = this.onDialogBackPressCallback;
        if (function0 != null && function0.invoke().booleanValue()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        View viewFindViewById;
        INVOKESPECIAL_com_bytedance_kmp_touch_infra_commonsubscibe_platform_landscape_base_SideSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        if (this.outsideClickListener != null && (viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this.outsideClickListener);
        }
    }

    public final void setDispatchTouchEvent(Function1<? super MotionEvent, Boolean> function1) {
        this.dispatchTouchEvent = function1;
    }

    public final void setInterceptDialogCancelCallback(Function0<Boolean> function0) {
        this.interceptDialogCancelCallback = function0;
    }

    public final void setOnDialogBackPressCallback(Function0<Boolean> function0) {
        this.onDialogBackPressCallback = function0;
    }

    public final void setOutsideClickListener(View.OnClickListener onClickListener) {
        this.outsideClickListener = onClickListener;
    }

    public static void INVOKESPECIAL_com_bytedance_kmp_touch_infra_commonsubscibe_platform_landscape_base_SideSheetPanelDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(SideSheetDialog sideSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(sideSheetDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        Function1<? super MotionEvent, Boolean> function1 = this.dispatchTouchEvent;
        if (function1 != null && function1.invoke(ev).booleanValue()) {
            return true;
        }
        return super.dispatchTouchEvent(ev);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideSheetPanelDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 67108864);
            window.setBackgroundDrawable(new ColorDrawable(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5894);
            window.setWindowAnimations(R.style.__res_0x7f120b03);
        }
    }
}

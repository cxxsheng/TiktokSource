package com.ixigua.create.base.view.dialog;

import X.C0WQO;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ixigua.commonui.view.dialog.SSDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DialogWrapper extends SSDialog {
    public boolean asCancelable;
    public final View dialogContent;
    public Function0<Unit> dismissedListener;
    public C0WQO onTouchOutsideListener;
    public ViewGroup root;

    public final C0WQO getOnTouchOutsideListener() {
        return null;
    }

    public final void setOnTouchOutsideListener(C0WQO c0wqo) {
    }

    public final boolean getAsCancelable() {
        return this.asCancelable;
    }

    public final Function0<Unit> getDismissedListener() {
        return this.dismissedListener;
    }

    @Override // com.ixigua.commonui.view.dialog.SSDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        Function0<Unit> function0 = this.dismissedListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final ViewGroup getRootView() {
        ViewGroup viewGroup = this.root;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        }
        return viewGroup;
    }

    public final void setAsCancelable(boolean z) {
        this.asCancelable = z;
    }

    public final void setDismissedListener(Function0<Unit> function0) {
        this.dismissedListener = function0;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        isOutOfBounds(context, motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ixigua.commonui.view.dialog.SSDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d450b);
        setCanceledOnTouchOutside(false);
        setCancelable(this.asCancelable);
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.54f);
        }
        View viewFindViewById = findViewById(R.id._5bv_res_0x7f0acb45);
        Intrinsics.checkExpressionValueIsNotNull(viewFindViewById, "findViewById(R.id.xigua_publish_dialog_wrapper)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById;
        this.root = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
        }
        viewGroup.addView(this.dialogContent);
    }

    public DialogWrapper(Context context, View view) {
        super(context, R.style.__res_0x7f120b4c);
        this.dialogContent = view;
    }

    private final boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Intrinsics.checkExpressionValueIsNotNull(viewConfiguration, "ViewConfiguration.get(context)");
        int scaledWindowTouchSlop = viewConfiguration.getScaledWindowTouchSlop();
        Window window = getWindow();
        if (window == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            return false;
        }
        int i = -scaledWindowTouchSlop;
        if (x >= i && y >= i && x <= viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + scaledWindowTouchSlop && y <= viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() + scaledWindowTouchSlop) {
            return false;
        }
        return true;
    }
}

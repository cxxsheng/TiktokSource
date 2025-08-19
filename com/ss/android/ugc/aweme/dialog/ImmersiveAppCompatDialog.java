package com.ss.android.ugc.aweme.dialog;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public class ImmersiveAppCompatDialog extends AppCompatDialog {
    public ViewTreeObserver.OnPreDrawListener onPreDrawListener;

    public void onFinishConfigAsImmersive() {
    }

    private final void setStatusBarTransparent() {
        final Window window = getWindow();
        if (window != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            this.onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.05Mt
                /* JADX WARN: Type inference failed for: r0v16, types: [T, android.view.View] */
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    Drawable background;
                    View view;
                    Ref.ObjectRef<View> objectRef2 = objectRef;
                    if (objectRef2.element == null) {
                        objectRef2.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.statusBarBackground);
                    }
                    View view2 = objectRef.element;
                    Drawable background2 = null;
                    if (view2 != null) {
                        background = view2.getBackground();
                    } else {
                        background = null;
                    }
                    if (!(background instanceof ColorDrawable) && (view = objectRef.element) != null) {
                        view.setBackground(new ColorDrawable(0));
                    }
                    View view3 = objectRef.element;
                    if (view3 != null) {
                        background2 = view3.getBackground();
                    }
                    ColorDrawable colorDrawable = (ColorDrawable) background2;
                    if (colorDrawable != null) {
                        colorDrawable.setColor(0);
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
            };
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), this.onPreDrawListener);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        ViewTreeObserver viewTreeObserver;
        super.onDetachedFromWindow();
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewTreeObserver = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getViewTreeObserver()) != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this.onPreDrawListener);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImmersiveAppCompatDialog(Context context) {
        this(context, com.ss.android.ugc.aweme.R.style.__res_0x7f12014a);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        supportRequestWindowFeature(1);
        super.setContentView(i);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setStatusBarTransparent();
        onFinishConfigAsImmersive();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        supportRequestWindowFeature(1);
        super.setContentView(view);
        view.setFitsSystemWindows(false);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        setStatusBarTransparent();
        onFinishConfigAsImmersive();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImmersiveAppCompatDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

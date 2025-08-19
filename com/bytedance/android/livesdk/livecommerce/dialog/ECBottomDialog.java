package com.bytedance.android.livesdk.livecommerce.dialog;

import X.InterfaceC828310WUo;
import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.utils.ECDisplayUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes14.dex */
public class ECBottomDialog extends AppCompatDialog {
    public int mDialogHeight;
    public InterfaceC828310WUo mOnPreCancelListener;
    public ViewTreeObserver.OnPreDrawListener onPreDrawListener;

    public View getRootView() {
        return null;
    }

    public void cancelDialog() {
        super.cancel();
    }

    private void setStatusBarTransparent() {
        final Window window = getWindow();
        if (window == null) {
            return;
        }
        this.onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1L
            public View a;

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                try {
                    if (this.a == null) {
                        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.statusBarBackground);
                    }
                    View view = this.a;
                    if (view != null) {
                        if (view.getBackground() != null && (this.a.getBackground() instanceof ColorDrawable)) {
                            ((ColorDrawable) this.a.getBackground()).setColor(0);
                        } else {
                            this.a.setBackground(new ColorDrawable(0));
                        }
                    }
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.di.ECBottomDialog$1", "com_bytedance_android_livesdk_livecommerce_dialog_ECBottomDialog$1__onPreDraw$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076880e1L.class.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("predraw false ");
                    sb.append(strCheckClassName);
                    Trace.beginSection(StringBuilderCache.release(sb));
                    OnPreDrawLancet.cancelCount++;
                    C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("predraw false ");
                    sb2.append(strCheckClassName);
                    ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                    if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                        OnPreDrawLancet.cancelCount = 0;
                        int i = OnPreDrawLancet.reportCount;
                        OnPreDrawLancet.reportCount = i + 1;
                        if (i % ReportExperiment.MASK_REPORT == 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("OnPreDrawLancet ");
                            sb3.append(strCheckClassName);
                            Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                            FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                        }
                    }
                    Trace.endSection();
                    return false;
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver(), this.onPreDrawListener);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        InterfaceC828310WUo interfaceC828310WUo = this.mOnPreCancelListener;
        if (interfaceC828310WUo == null) {
            cancelDialog();
        } else {
            interfaceC828310WUo.onDialogKeyBackPressed(new Runnable() { // from class: X.0WUn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.cancelDialog();
                }
            });
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Window window = getWindow();
        if (window == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this.onPreDrawListener);
        }
    }

    public void setDialogFullWidth() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            int i = this.mDialogHeight;
            if (i > 0) {
                attributes.height = i;
            } else {
                attributes.height = -1;
            }
            window.setAttributes(attributes);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    public ECBottomDialog setMaxHeight(int i) {
        this.mDialogHeight = i;
        return this;
    }

    public void setOnPreCancelListener(InterfaceC828310WUo interfaceC828310WUo) {
        this.mOnPreCancelListener = interfaceC828310WUo;
    }

    public ECBottomDialog(Context context) {
        super(context);
        this.mDialogHeight = -1;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarTransparent();
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public static ECBottomDialog createDialog(Context context) {
        return new ECBottomDialog(context, com.ss.android.ugc.aweme.R.style.__res_0x7f12045a);
    }

    public static ECBottomDialog createTransparentDialog(Context context) {
        return new ECBottomDialog(context, com.ss.android.ugc.aweme.R.style.__res_0x7f12046d);
    }

    public View createErrorView(Context context) {
        return createStateView(context, context.getResources().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f11275c));
    }

    public View createLoadingView(Context context) {
        return createStateView(context, context.getResources().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f112867));
    }

    public ECBottomDialog setMaxHeightRatio(float f) {
        this.mDialogHeight = (int) (ECDisplayUtils.LIZIZ(getContext()) * f);
        return this;
    }

    public ECBottomDialog(Context context, int i) {
        super(context, i);
        this.mDialogHeight = -1;
        supportRequestWindowFeature(1);
    }

    public View createStateView(Context context, String str) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), com.ss.android.ugc.aweme.R.color.__res_0x7f060a79));
        return textView;
    }

    private boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(context).getScaledWindowTouchSlop();
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow());
        int i = -scaledWindowTouchSlop;
        if (x >= i && y >= i && x <= viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() + scaledWindowTouchSlop && y <= viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() + scaledWindowTouchSlop) {
            return false;
        }
        return true;
    }

    public ECBottomDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        this.mDialogHeight = -1;
    }
}

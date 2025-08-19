package com.ss.android.ugc.aweme.im.sdk.group.view;

import X.C01G3;
import X.C0BMO;
import X.C0FXG;
import X.C1839310xr4;
import X.InterfaceC398250Fci;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public abstract class BaseBottomShareDialog extends BottomSheetDialog implements InterfaceC398250Fci, ByteXGenericLifecycleObserver {
    public static final C1839310xr4 Companion = new Object() { // from class: X.0xr4
    };
    public View bottomSheetView;
    public final C0BMO factory;
    public final Context mContext;
    public boolean mHostIsPaused;
    public LifecycleOwner mLifecycleOwner;

    public abstract int getContentResId();

    public void initView() {
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onHostPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onHostResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestroy();
        }
    }

    public final View getBottomSheetView() {
        return this.bottomSheetView;
    }

    @Override // X.InterfaceC398250Fci
    public C0BMO getFactory() {
        return this.factory;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final LifecycleOwner getMLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onHostDestroy() {
        this.mLifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onHostPause() {
        this.mHostIsPaused = true;
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        this.mLifecycleOwner.getLifecycle().removeObserver(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onHostResume() {
        final Window window;
        if (this.mHostIsPaused && (window = getWindow()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHostResume#window:");
            sb.append(getWindow());
            sb.append(",decorView.isAttachedToWindow:");
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).isAttachedToWindow());
            CrashlyticsWrapper.log(4, "BaseBottomShareDialog", StringBuilderCache.release(sb));
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).isAttachedToWindow()) {
                TimonTransmit.android_view_View_postDelayed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new Runnable() { // from class: X.08GR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onHostResume#postDelayed# window:");
                        sb2.append(this.a.getWindow());
                        sb2.append(",decorView.isAttachedToWindow:");
                        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).isAttachedToWindow());
                        CrashlyticsWrapper.log(4, "BaseBottomShareDialog", StringBuilderCache.release(sb2));
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).isAttachedToWindow()) {
                            window.setWindowAnimations(R.style.__res_0x7f120011);
                        }
                    }
                }, 500L);
            }
        }
        this.mHostIsPaused = false;
    }

    public final void setBottomSheetView(View view) {
        this.bottomSheetView = view;
    }

    public final void setMLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<set-?>");
        this.mLifecycleOwner = lifecycleOwner;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        View view;
        LifecycleOwner lifecycleOwner;
        super.onCreate(bundle);
        setContentView(getContentResId());
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
            int screenHeight = UIUtils.getScreenHeight(window.getContext()) - UIUtils.getStatusBarHeight(window.getContext());
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            window.getAttributes().gravity = 80;
            window.setAttributes(attributes);
            this.bottomSheetView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            if (C01G3.LIZ(3) && (view = this.bottomSheetView) != null && (lifecycleOwner = ViewTreeLifecycleOwner.get(view)) != null) {
                this.mLifecycleOwner = lifecycleOwner;
            }
            View view2 = this.bottomSheetView;
            if (view2 != null) {
                view2.setBackgroundDrawable(new ColorDrawable(0));
            }
            setCanceledOnTouchOutside(true);
        }
        this.mLifecycleOwner.getLifecycle().addObserver(this);
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseBottomShareDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
        LifecycleOwner lifecycleOwnerLIZJ = C0FXG.LIZJ(context);
        Intrinsics.checkNotNull(lifecycleOwnerLIZJ, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        this.mLifecycleOwner = lifecycleOwnerLIZJ;
        this.factory = new C0BMO();
    }
}

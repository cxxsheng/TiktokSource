package com.example.ug.explore.api.widget.guide;

import X.C298320Bfv;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public abstract class UGBaseBottomShareDialog extends BottomSheetDialog implements ByteXGenericLifecycleObserver {
    public static final C298320Bfv Companion = new Object() { // from class: X.0Bfv
    };
    public final boolean isLandscape;
    public final Context mContext;
    public boolean mHostIsPaused;
    public final LifecycleOwner mLifecycleOwner;
    public int mWindowAnim;

    public abstract View getContentView();

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onHostPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onHostResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onHostDestroy();
        }
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final LifecycleOwner getMLifecycleOwner() {
        return this.mLifecycleOwner;
    }

    public final boolean isLandscape() {
        return this.isLandscape;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onHostDestroy() {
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

    public void initView() {
        ViewGroup.LayoutParams layoutParams;
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            layoutParams = viewFindViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            ((CoordinatorLayout.LayoutParams) layoutParams).setBehavior(null);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onHostResume() {
        final Window window;
        if (this.mHostIsPaused && (window = getWindow()) != null) {
            TimonTransmit.android_view_View_postDelayed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new Runnable() { // from class: X.0Bfu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    window.setWindowAnimations(this.mWindowAnim);
                }
            }, 500L);
        }
        this.mHostIsPaused = false;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setContentView(getContentView());
        Window window = getWindow();
        if (window != null) {
            int screenHeight = UIUtils.getScreenHeight(window.getContext());
            int statusBarHeight = UIUtils.getStatusBarHeight(window.getContext());
            if (!this.isLandscape) {
                screenHeight -= statusBarHeight;
            }
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            window.setLayout(-1, screenHeight);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            if (this.isLandscape) {
                i = 8388613;
            } else {
                i = 80;
            }
            attributes2.gravity = i;
            window.getAttributes().width = -1;
            window.getAttributes().height = -1;
            window.setAttributes(attributes);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundDrawable(new ColorDrawable(0));
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            ((CoordinatorLayout.LayoutParams) layoutParams).gravity = 80;
            if (this.isLandscape) {
                window.setWindowAnimations(this.mWindowAnim);
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams().height = -1;
                viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams().width = -2;
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                ((CoordinatorLayout.LayoutParams) layoutParams2).gravity = 8388613;
            }
            setCanceledOnTouchOutside(true);
        }
        this.mLifecycleOwner.getLifecycle().addObserver(this);
        initView();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UGBaseBottomShareDialog(Context context, boolean z, int i) {
        this(context, i, z);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UGBaseBottomShareDialog(Context context, int i, boolean z) {
        int i2;
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isLandscape = z;
        this.mContext = context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        this.mLifecycleOwner = (LifecycleOwner) context;
        if (z) {
            i2 = R.style.__res_0x7f120a87;
        } else {
            i2 = R.style.__res_0x7f120011;
        }
        this.mWindowAnim = i2;
    }
}

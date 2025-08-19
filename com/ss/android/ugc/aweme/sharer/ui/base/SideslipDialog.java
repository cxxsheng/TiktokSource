package com.ss.android.ugc.aweme.sharer.ui.base;

import Y.ACListenerS40S0100000_2;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class SideslipDialog extends AppCompatDialog {
    public boolean mCancelable;
    public boolean mCanceledOnTouchOutside;

    public final boolean shouldWindowCloseOnTouchOutside() {
        if (!this.mCanceledOnTouchOutside) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(ArraysKt___ArraysKt.toIntArray(new Integer[]{Integer.valueOf(R.attr.windowCloseOnTouchOutside)}));
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.mCanceledOnTouchOutside = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        return this.mCanceledOnTouchOutside;
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        if (this.mCancelable != z) {
            this.mCancelable = z;
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.mCancelable) {
            this.mCancelable = true;
        }
        this.mCanceledOnTouchOutside = z;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(wrapSlideslipLayout$default(this, i, null, null, 6, null));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setLayout(-1, -1);
            window.setWindowAnimations(com.ss.android.ugc.aweme.R.style.__res_0x7f120a87);
            window.requestFeature(1);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapSlideslipLayout$default(this, 0, view, null, 5, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SideslipDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setContentView(wrapSlideslipLayout$default(this, 0, view, layoutParams, 1, null));
    }

    private final View wrapSlideslipLayout(int i, View view, ViewGroup.LayoutParams layoutParams) throws Throwable {
        View viewInflate = LayoutInflater.from(getContext()).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d20f6, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.jjy);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (i != 0) {
            if (view == null) {
                view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(getLayoutInflater(), i, viewGroup, false);
            }
        } else if (view == null) {
            view = null;
        }
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.container);
        if (layoutParams != null) {
            viewGroup2.addView(view, layoutParams);
        } else {
            viewGroup2.addView(view);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id.v9__res_0x7f0a9185), new ACListenerS40S0100000_2(this, 3877));
        ViewCompat.setAccessibilityDelegate(viewGroup2, new AccessibilityDelegateCompat() { // from class: X.059j
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                if (this.a.mCancelable) {
                    info.addAction(1048576);
                    info.setDismissable(true);
                } else {
                    info.setDismissable(false);
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i2, Bundle bundle) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (i2 == 1048576 && this.a.mCancelable) {
                    return true;
                }
                return super.performAccessibilityAction(host, i2, bundle);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, new View.OnTouchListener() { // from class: X.059c
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return true;
            }
        });
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public static /* synthetic */ View wrapSlideslipLayout$default(SideslipDialog sideslipDialog, int i, View view, ViewGroup.LayoutParams layoutParams, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                i = 0;
            }
            if ((i2 & 2) != 0) {
                view = null;
            }
            if ((i2 & 4) != 0) {
                layoutParams = null;
            }
            return sideslipDialog.wrapSlideslipLayout(i, view, layoutParams);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: wrapSlideslipLayout");
    }
}

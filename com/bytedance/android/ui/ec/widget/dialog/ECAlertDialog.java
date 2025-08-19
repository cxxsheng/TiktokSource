package com.bytedance.android.ui.ec.widget.dialog;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.text.method.LinkMovementMethod;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class ECAlertDialog extends AppCompatDialog {
    public LinearLayout buttonLL;
    public TextView cancelTextView;
    public TextView confirmTextView;
    public FrameLayout contentFL;
    public TextView contentTextView;
    public View divider;
    public View divider1;
    public TextView titleTextView;
    public View titleViewTopPlaceHolder;
    public FrameLayout topContainer;

    public final void openContentClick() {
        TextView textView = this.contentTextView;
        if (textView != null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public final void setMessageGravityCenter() {
        TextView textView = this.contentTextView;
        if (textView != null) {
            textView.setGravity(17);
        }
    }

    public final void setMessageGravityStart() {
        TextView textView = this.contentTextView;
        if (textView != null) {
            textView.setGravity(8388611);
        }
    }

    public final void hideNegativeButton() {
        TextView textView = this.cancelTextView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.divider;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    private final void setDialogWidth() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }

    private final void adjustMargin() {
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FrameLayout frameLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        View view = this.divider1;
        if (view != null && view.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || ((frameLayout = this.contentFL) != null && frameLayout.getVisibility() == 0)) {
            View view2 = this.divider1;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if ((layoutParams instanceof LinearLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                    return;
                }
                return;
            }
            return;
        }
        View view3 = this.divider1;
        if (view3 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        if (!(layoutParams2 instanceof LinearLayout.LayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
            return;
        }
        marginLayoutParams2.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams2);
    }

    private final void init() {
        ViewTreeObserver viewTreeObserver;
        setContentView(R.layout.__res_0x7f0d0d9d);
        this.contentFL = (FrameLayout) findViewById(R.id.jp4);
        this.contentTextView = (TextView) findViewById(R.id.xpe);
        this.titleTextView = (TextView) findViewById(R.id.tv_title);
        this.titleViewTopPlaceHolder = findViewById(R.id._4s6_res_0x7f0ac7ac);
        this.buttonLL = (LinearLayout) findViewById(R.id.pea);
        this.cancelTextView = (TextView) findViewById(R.id.tv_cancel);
        this.confirmTextView = (TextView) findViewById(R.id.tv_confirm);
        this.divider = findViewById(R.id._31__res_0x7f0ac2d0);
        this.divider1 = findViewById(R.id._4nq_res_0x7f0ac6d1);
        this.topContainer = (FrameLayout) findViewById(R.id.v4__res_0x7f0a90bb);
        View viewFindViewById = findViewById(R.id.sr_);
        if (viewFindViewById != null && (viewTreeObserver = viewFindViewById.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.05LG
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    int height;
                    View viewFindViewById2 = this.a.findViewById(R.id.sr_);
                    if (viewFindViewById2 != null) {
                        height = viewFindViewById2.getHeight();
                    } else {
                        height = 0;
                    }
                    if (height > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 284, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - 1) {
                        View viewFindViewById3 = this.a.findViewById(R.id._4n__res_0x7f0ac6e6);
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setVisibility(0);
                        }
                        View viewFindViewById4 = this.a.findViewById(R.id.sr_);
                        if (viewFindViewById4 != null) {
                            viewFindViewById4.setPadding(viewFindViewById4.getPaddingLeft(), viewFindViewById4.getPaddingTop(), viewFindViewById4.getPaddingRight(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            return;
                        }
                        return;
                    }
                    View viewFindViewById5 = this.a.findViewById(R.id._4n__res_0x7f0ac6e6);
                    if (viewFindViewById5 != null) {
                        viewFindViewById5.setVisibility(8);
                    }
                    View viewFindViewById6 = this.a.findViewById(R.id.sr_);
                    if (viewFindViewById6 == null) {
                        return;
                    }
                    viewFindViewById6.setPadding(viewFindViewById6.getPaddingLeft(), viewFindViewById6.getPaddingTop(), viewFindViewById6.getPaddingRight(), 0);
                }
            });
        }
        setDialogWidth();
        setDialogCancelable(false);
    }

    public final void setDialogCancelable(boolean z) {
        setCancelable(z);
        setCanceledOnTouchOutside(z);
    }

    public final void setTopCustomView(View topView) {
        Intrinsics.checkNotNullParameter(topView, "topView");
        FrameLayout frameLayout = this.topContainer;
        if (frameLayout != null) {
            frameLayout.addView(topView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAlertDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    public final void setMessage(CharSequence charSequence) {
        FrameLayout frameLayout = this.contentFL;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        TextView textView = this.contentTextView;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.contentTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        adjustMargin();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        TextView textView = this.titleTextView;
        if (textView != null) {
            textView.setVisibility(0);
        }
        View view = this.titleViewTopPlaceHolder;
        if (view != null) {
            view.setVisibility(0);
        }
        TextView textView2 = this.titleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
    }

    public final void enableLargeFont(boolean z) {
        int i;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        TextView textView = this.titleTextView;
        if (textView != null) {
            textView.setTextSize(i, 17.0f);
        }
        TextView textView2 = this.contentTextView;
        if (textView2 != null) {
            textView2.setTextSize(i, 14.0f);
        }
        TextView textView3 = this.cancelTextView;
        if (textView3 != null) {
            textView3.setTextSize(i, 15.0f);
        }
        TextView textView4 = this.confirmTextView;
        if (textView4 != null) {
            textView4.setTextSize(i, 15.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAlertDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init();
    }

    public final void setNegativeButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        LinearLayout linearLayout = this.buttonLL;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        View view = this.divider;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.divider1;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        TextView textView = this.cancelTextView;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.cancelTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        TextView textView3 = this.cancelTextView;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS16S0200000_2(onClickListener, this, 171));
        }
        adjustMargin();
    }

    public final void setPositiveButton(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        LinearLayout linearLayout = this.buttonLL;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        View view = this.divider1;
        if (view != null) {
            view.setVisibility(0);
        }
        TextView textView = this.confirmTextView;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.confirmTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        TextView textView3 = this.confirmTextView;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS16S0200000_2(onClickListener, this, 172));
        }
        adjustMargin();
    }

    public final void setTitleTopPlaceHolderVisibility(boolean z, int i) {
        if (z) {
            View view = this.titleViewTopPlaceHolder;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.titleViewTopPlaceHolder;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = i;
                } else {
                    layoutParams = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                return;
            }
            return;
        }
        View view3 = this.titleViewTopPlaceHolder;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }
}

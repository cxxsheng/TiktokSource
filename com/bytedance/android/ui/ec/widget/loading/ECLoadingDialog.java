package com.bytedance.android.ui.ec.widget.loading;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class ECLoadingDialog extends AppCompatDialog implements DialogInterface.OnKeyListener {
    public Function0<Unit> onCloseClickListener;

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return false;
    }

    private final void initViews() {
        ECDuxLoadingAnimationView eCDuxLoadingAnimationView = (ECDuxLoadingAnimationView) findViewById(R.id.loading_view);
        if (eCDuxLoadingAnimationView != null) {
            eCDuxLoadingAnimationView.startAnimate();
        }
        View viewFindViewById = findViewById(R.id.c_x_res_0x7f0a19ab);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 961));
        }
    }

    public final void addCloseClickListener(Function0<Unit> function0) {
        this.onCloseClickListener = function0;
    }

    public final void setDialogCancelable(boolean z) {
        setCancelable(z);
        setCanceledOnTouchOutside(z);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECLoadingDialog(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setMessage(CharSequence text) {
        TextView textView;
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() > 0 && (textView = (TextView) findViewById(R.id.text_view)) != null) {
            textView.setText(text);
        }
    }

    private final void setDialogWidth(Context context) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -2;
            attributes.height = -2;
            window.setAttributes(attributes);
            float f = 10;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            window.setGravity(17);
            window.setDimAmount(0.0f);
            window.setBackgroundDrawableResource(android.R.color.transparent);
        }
    }

    public final void setShowCloseBtn(boolean z) {
        final View viewFindViewById = findViewById(R.id.c_x_res_0x7f0a19ab);
        if (viewFindViewById != null) {
            if (z) {
                viewFindViewById.setVisibility(0);
                float f = 60;
                final int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                final int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (viewFindViewById.getParent() != null) {
                    ViewParent parent = viewFindViewById.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    final ViewGroup viewGroup = (ViewGroup) parent;
                    if (viewGroup != null) {
                        TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.045I
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Rect rect = new Rect();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(viewFindViewById, rect);
                                int iWidth = (iRoundToInt - rect.width()) / 2;
                                int iHeight = (iRoundToInt2 - rect.height()) / 2;
                                int i = 0;
                                if (iWidth < 0) {
                                    iWidth = 0;
                                }
                                if (iHeight < 0) {
                                    iHeight = 0;
                                }
                                int width = rect.right + iWidth;
                                int width2 = rect.left - iWidth;
                                int i2 = rect.top - iHeight;
                                int i3 = rect.bottom + iHeight;
                                if (width > viewGroup.getWidth()) {
                                    width2 -= width - viewGroup.getWidth();
                                    width = viewGroup.getWidth();
                                }
                                if (i2 < 0) {
                                    i3 += -i2;
                                } else {
                                    i = i2;
                                }
                                rect.left = width2;
                                rect.top = i;
                                rect.right = width;
                                rect.bottom = i3;
                                viewGroup.setTouchDelegate(new TouchDelegate(rect, viewFindViewById));
                            }
                        });
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 962));
                return;
            }
            viewFindViewById.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLoadingDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        requestWindowFeature(1);
        setContentView(R.layout.__res_0x7f0d0d9e);
        setDialogCancelable(true);
        setDialogWidth(context);
        initViews();
    }
}

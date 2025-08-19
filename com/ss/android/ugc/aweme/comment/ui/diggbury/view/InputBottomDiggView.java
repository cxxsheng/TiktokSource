package com.ss.android.ugc.aweme.comment.ui.diggbury.view;

import X.C0XNL;
import X.C1037620d01;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class InputBottomDiggView extends BaseDiggBuryView {
    public TextView g;
    public ImageView h;
    public LinearLayout i;

    public InputBottomDiggView() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryView
    public int getRootViewId() {
        return R.layout.__res_0x7f0d0407;
    }

    public final TextView getMCountView() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryView
    public final void D1() {
        super.D1();
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b69);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b68);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b67);
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setImageDrawable(L1(true));
        }
        TextView textView = this.g;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        }
    }

    public final Drawable L1(boolean z) {
        if (z) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return C1037620d01.LIZJ(R.drawable.__res_0x7f082cfb, R.color.__res_0x7f06001c, context);
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        return C1037620d01.LIZJ(R.drawable.__res_0x7f082cff, R.color.ConstTextInverse, context2);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.dig18.v.InputBottomDiggView", "com_ss_android_ugc_aweme_comment_ui_diggbury_view_InputBottomDiggView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public InputBottomDiggView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryView
    public final void E1(long j, boolean z, boolean z2) {
        TextView textView;
        CharSequence charSequenceLIZIZ;
        String string;
        final ImageView imageView;
        if (this.h != null && (textView = this.g) != null) {
            if (j == 0) {
                charSequenceLIZIZ = "赞";
            } else {
                charSequenceLIZIZ = CommentHelper.LIZIZ(j);
            }
            textView.setText(charSequenceLIZIZ);
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                imageView2.setSelected(z);
            }
            ImageView imageView3 = this.h;
            if (imageView3 != null) {
                imageView3.setImageDrawable(L1(z));
            }
            ImageView imageView4 = this.h;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            if (z2 && (imageView = this.h) != null) {
                imageView.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.03pg
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                    }
                }).start();
            }
            setActive(z);
            LinearLayout linearLayout = this.i;
            if (linearLayout != null) {
                if (z) {
                    string = getContext().getString(R.string.__res_0x7f110955, Long.valueOf(j));
                } else {
                    string = getContext().getString(R.string.__res_0x7f110aa2, Long.valueOf(j));
                }
                linearLayout.setContentDescription(string);
            }
        }
    }
}

package com.ss.android.ugc.aweme.comment.ui.diggbury.view;

import X.C0XNL;
import X.C1037620d01;
import X.C1038500d1R;
import X.C1038510d1S;
import X.C1041280d5v;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DiggNewView2 extends BaseDiggBuryFrameLayout {
    public boolean g;
    public TextView h;
    public ImageView i;
    public LinearLayout j;

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryFrameLayout
    public int getRootViewId() {
        return R.layout.__res_0x7f0d0420;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryFrameLayout
    public View getIconView() {
        return this.i;
    }

    public final TextView getMCountView() {
        return this.h;
    }

    public final ImageView getMDiggView() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryFrameLayout
    public final void LIZ() {
        int iDp2px;
        TextView textView;
        int i;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        super.LIZ();
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f6k);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f6g);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f6f);
        if (C1038510d1S.LIZJ()) {
            iDp2px = (int) DuxUnitExtensionKt.dp2px(C1038510d1S.LIZIZ(18, 1.15f));
        } else {
            iDp2px = DuxUnitExtensionKt.dp2px(18);
        }
        ImageView imageView = this.i;
        if (imageView != null && (layoutParams2 = imageView.getLayoutParams()) != null) {
            layoutParams2.width = iDp2px;
        }
        ImageView imageView2 = this.i;
        if (imageView2 != null && (layoutParams = imageView2.getLayoutParams()) != null) {
            layoutParams.height = iDp2px;
        }
        if (C1038510d1S.LIZJ()) {
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setTextSize(1, C1038510d1S.LIZIZ(13.0f, 1.15f));
            }
        } else if (C1038500d1R.LIZ() && (textView = this.h) != null) {
            textView.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
        }
        ImageView imageView3 = this.i;
        if (imageView3 != null) {
            CommentColorMode colorMode = getColorMode();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView3.setImageDrawable(C1037620d01.LIZIZ(false, colorMode, context));
        }
        TextView textView3 = this.h;
        if (textView3 != null) {
            Context context2 = getContext();
            if (C1041280d5v.LJFF(getColorMode())) {
                i = R.color.__res_0x7f060198;
            } else if (C1041280d5v.LIZLLL(getColorMode())) {
                i = R.color.__res_0x7f060097;
            } else {
                i = R.color.TextReverse3;
            }
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, i));
        }
    }

    public final void setAnimating(boolean z) {
        this.g = z;
    }

    public final void setMDiggView(ImageView imageView) {
        this.i = imageView;
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.dig18.v.DiggNewView2", "com_ss_android_ugc_aweme_comment_ui_diggbury_view_DiggNewView2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiggNewView2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.comment.ui.diggbury.view.BaseDiggBuryFrameLayout
    public final void LIZIZ(long j, boolean z, boolean z2) {
        TextView textView;
        String string;
        final ImageView imageView;
        int i;
        int i2;
        if (this.i != null && (textView = this.h) != null) {
            if (!this.g) {
                textView.setText(CommentHelper.LIZIZ(j));
                TextView textView2 = this.h;
                if (textView2 != null) {
                    if (j <= 0 || (this.c && !getShouldShowDiggCountInFakeAction())) {
                        i2 = 8;
                    } else {
                        i2 = 0;
                    }
                    textView2.setVisibility(i2);
                }
            }
            Context context = getContext();
            ImageView imageView2 = this.i;
            if (imageView2 != null) {
                imageView2.setSelected(z);
            }
            if (this.d != z) {
                ImageView imageView3 = this.i;
                if (imageView3 != null) {
                    CommentColorMode colorMode = getColorMode();
                    Intrinsics.checkNotNull(context);
                    imageView3.setImageDrawable(C1037620d01.LIZIZ(z, colorMode, context));
                }
                if (z) {
                    TextView textView3 = this.h;
                    if (textView3 != null) {
                        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06001c));
                    }
                } else {
                    TextView textView4 = this.h;
                    if (textView4 != null) {
                        if (C1041280d5v.LJFF(getColorMode())) {
                            i = R.color.__res_0x7f060198;
                        } else if (C1041280d5v.LIZLLL(getColorMode())) {
                            i = R.color.__res_0x7f060097;
                        } else {
                            i = R.color.TextReverse3;
                        }
                        textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
                    }
                }
            }
            ImageView imageView4 = this.i;
            if (imageView4 != null) {
                imageView4.setVisibility(0);
            }
            if (z2 && (imageView = this.i) != null) {
                imageView.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.03pe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                    }
                }).start();
            }
            setActive(z);
            LinearLayout linearLayout = this.j;
            if (linearLayout != null) {
                if (z) {
                    string = context.getString(R.string.__res_0x7f110955, Long.valueOf(j));
                } else {
                    string = context.getString(R.string.__res_0x7f110aa2, Long.valueOf(j));
                }
                linearLayout.setContentDescription(string);
            }
        }
    }
}

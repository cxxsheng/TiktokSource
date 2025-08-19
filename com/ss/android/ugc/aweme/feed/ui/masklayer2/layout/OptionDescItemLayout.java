package com.ss.android.ugc.aweme.feed.ui.masklayer2.layout;

import X.C0XNL;
import X.C1092220eQ5;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.RotateDrawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public class OptionDescItemLayout extends LinearLayout {
    public TextView a;
    public ImageView b;
    public final CircleProgressView c;
    public ValueAnimator d;
    public int e;
    public int f;
    public int g;
    public int h;
    public ObjectAnimator i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OptionDescItemLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getLayoutId() {
        return R.layout.__res_0x7f0d08a5;
    }

    public int getNewLayoutId() {
        return R.layout.__res_0x7f0d08a8;
    }

    public final TextView getMDescView() {
        return this.a;
    }

    public final ImageView getMIconView() {
        return this.b;
    }

    public final void LIZIZ() {
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        CircleProgressView circleProgressView = this.c;
        if (circleProgressView != null) {
            circleProgressView.setVisibility(8);
        }
    }

    public final void setMDescView(TextView textView) {
        this.a = textView;
    }

    public final void setMIconView(ImageView imageView) {
        this.b = imageView;
    }

    public final void LIZ(String str) {
        if (str == null) {
            return;
        }
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(str);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) textView2.getText());
            sb.append(" 按钮");
            textView2.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.opt17", "com_ss_android_ugc_aweme_feed_ui_masklayer2_layout_OptionDescItemLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(int i) {
        Drawable drawable = getContext().getResources().getDrawable(i);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        TextView textView = this.a;
        if (textView != null) {
            textView.setCompoundDrawables(null, null, drawable, null);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setCompoundDrawablePadding(DimensUtilKt.getDp(3));
        }
        if (drawable instanceof RotateDrawable) {
            ((DrawableWrapper) drawable).mutate();
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(drawable, "level", 0, 10000);
            this.i = objectAnimatorOfInt;
            if (objectAnimatorOfInt != null) {
                objectAnimatorOfInt.setDuration(200L);
            }
            ObjectAnimator objectAnimator = this.i;
            if (objectAnimator != null) {
                objectAnimator.setInterpolator(new LinearInterpolator());
            }
        }
    }

    public final void LIZJ(C1092220eQ5 vo) {
        TextView textView;
        Intrinsics.checkNotNullParameter(vo, "vo");
        LIZIZ();
        try {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setImageResource(vo.LIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.lay.opt17", "u", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("OptionDescItemLayout", "error_msg = " + e);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            CharSequence text = vo.LJ;
            if (StringsKt__StringsKt.isBlank(text)) {
                text = getContext().getResources().getText(vo.LIZIZ);
            }
            textView2.setText(text);
        }
        int i = vo.LIZLLL;
        if (i != -1 && i != 0 && (textView = this.a) != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), vo.LIZLLL));
        }
        int i2 = vo.LIZJ;
        if (i2 != 0) {
            LIZLLL(i2);
        }
        TextView textView3 = this.a;
        if (textView3 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) textView3.getText());
            sb.append(" 按钮");
            textView3.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (getPaddingLeft() != this.e || getPaddingLeft() != this.f || getPaddingTop() != this.g) {
            setPadding(this.e, this.g, this.f, this.h);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OptionDescItemLayout(Context context, AttributeSet attributeSet, int i) {
        boolean z;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        if ((i & 8) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(context, attributeSet, 0, z);
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(i, i2, i3, i4);
        this.e = i;
        this.f = i3;
        this.g = i2;
        this.h = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionDescItemLayout(Context context, AttributeSet attributeSet, int i, boolean z) {
        int layoutId;
        TextPaint paint;
        TextPaint paint2;
        TextView textView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (!z) {
            layoutId = getNewLayoutId();
            setOrientation(1);
            setGravity(17);
        } else {
            layoutId = getLayoutId();
            setGravity(16);
        }
        View.inflate(context, layoutId, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.desc);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        this.c = (CircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dl5);
        int iDip2Px = (int) UIUtils.dip2Px(context, 16.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(context, 10.0f);
        if (!z) {
            if (LargeFontModeService.LIZ().isLargeFontMode() && (textView = this.a) != null) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = DimensUtilKt.getDp(-2);
                    marginLayoutParams2 = marginLayoutParams;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams2);
                textView.setTextSize(1, 13.799999f);
            }
            TextView textView2 = this.a;
            if (textView2 != null && (paint2 = textView2.getPaint()) != null) {
                paint2.setFakeBoldText(true);
                return;
            }
            return;
        }
        setPadding(iDip2Px, iDip2Px2, iDip2Px, iDip2Px2);
        TextView textView3 = this.a;
        if (textView3 == null || (paint = textView3.getPaint()) == null) {
            return;
        }
        paint.setFakeBoldText(false);
    }
}

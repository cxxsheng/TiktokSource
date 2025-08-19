package com.ss.android.ugc.aweme.share.improve.ui.download;

import X.C0XNL;
import X.C1312280k91;
import X.InterfaceC1094210eTI;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class ShareDownloadProgressLayout extends FrameLayout {
    public static final /* synthetic */ int g = 0;
    public Map<Integer, View> a;
    public final ShareDownloadProgressBar b;
    public final DmtTextView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public boolean f;

    public final void LIZIZ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, (Property<DmtTextView, Float>) View.ALPHA, 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.b, (Property<ShareDownloadProgressBar, Float>) View.ALPHA, 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.c, (Property<DmtTextView, Float>) View.ALPHA, 1.0f, 0.0f);
        this.e.setAlpha(0.0f);
        this.e.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(150L);
        animatorSet.setInterpolator(new AccelerateInterpolator());
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.start();
    }

    public final void setSuccessText(String str) {
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            this.d.setText(str);
        }
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.ui.do.ShareDownloadProgressLayout", "com_ss_android_ugc_aweme_share_improve_ui_download_ShareDownloadProgressLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareDownloadProgressLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3386, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x2s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ShareDownloadProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x2r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x2t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x2o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        setClickable(false);
        setEnabled(false);
    }

    public final void LJ(int i, long j) {
        if (j < 0) {
            return;
        }
        this.b.setProgress(i);
        if (!this.f) {
            this.c.setVisibility(4);
            this.c.setText(LIZJ(100, j));
            this.c.measure(0, 0);
            this.c.getLayoutParams().width = this.c.getMeasuredWidth();
            this.c.setText(LIZJ(i, j));
            this.c.setVisibility(0);
            this.c.requestLayout();
            this.f = true;
        }
        this.c.setText(LIZJ(i, j));
    }

    public final void LJFF(InterfaceC1094210eTI channel, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(channel, "channel");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.b.getCornerRadius());
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGInputReverse));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setCornerRadius(this.b.getCornerRadius());
        gradientDrawable2.setColor(ShareDownloadExtensionsKt.LIZIZ(channel, context));
        this.b.setBackgroundDrawable(new TransitionDrawable(new GradientDrawable[]{gradientDrawable, gradientDrawable2}));
    }

    public final String LIZJ(int i, long j) throws Resources.NotFoundException {
        BigInteger bigInteger = BigInteger.ZERO;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(j);
        Intrinsics.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        if (Intrinsics.areEqual(bigInteger, bigIntegerValueOf)) {
            StringBuilder sb = StringBuilderCache.get();
            String string = getContext().getResources().getString(R.string.__res_0x7f118077);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append('%');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        String string2 = getContext().getResources().getString(R.string.__res_0x7f118075);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        BigInteger bigInteger2 = C1312280k91.LIZ;
        String str2 = String.format("%.1fMB", Arrays.copyOf(new Object[]{Double.valueOf(j / C1312280k91.LIZ.doubleValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        String str3 = String.format(string2, Arrays.copyOf(new Object[]{str2, Integer.valueOf(i)}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        sb2.append(str3);
        sb2.append('%');
        return StringBuilderCache.release(sb2);
    }

    public final void LIZLLL(InterfaceC1094210eTI channel, boolean z, boolean z2, boolean z3) throws Resources.NotFoundException {
        String strLabel;
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.b.setProgress(100);
        Drawable drawable = getContext().getResources().getDrawable(ShareDownloadExtensionsKt.LIZ(channel, z3));
        if (Intrinsics.areEqual(channel.key(), "album")) {
            this.d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else {
            this.d.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            this.d.setCompoundDrawablePadding((int) UIUtils.dip2Px(getContext(), 8.0f));
        }
        this.d.setAlpha(0.0f);
        this.d.setVisibility(0);
        if (!z3) {
            Object parent = this.b.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            ((View) parent).setBackgroundResource(R.drawable.__res_0x7f08598a);
            this.b.setVisibility(4);
        }
        if (z) {
            DmtTextView dmtTextView = this.d;
            Resources resources = getContext().getResources();
            Object[] objArr = new Object[1];
            String strKey = channel.key();
            if (Intrinsics.areEqual(strKey, "weixin")) {
                strLabel = getContext().getResources().getString(R.string.__res_0x7f118080);
            } else if (Intrinsics.areEqual(strKey, "qq")) {
                strLabel = getContext().getResources().getString(R.string.__res_0x7f118078);
            } else {
                strLabel = channel.label();
            }
            objArr[0] = strLabel;
            String string = resources.getString(R.string.__res_0x7f118081, objArr);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            dmtTextView.setText(string);
        }
        if (z2) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<ShareDownloadProgressLayout, Float>) View.SCALE_X, 1.0f, 1.04f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, (Property<ShareDownloadProgressLayout, Float>) View.SCALE_Y, 1.0f, 1.04f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.d, (Property<DmtTextView, Float>) View.ALPHA, 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.c, (Property<DmtTextView, Float>) View.ALPHA, 1.0f, 0.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this, (Property<ShareDownloadProgressLayout, Float>) View.SCALE_X, 1.04f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this, (Property<ShareDownloadProgressLayout, Float>) View.SCALE_Y, 1.04f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(150L);
            animatorSet.setInterpolator(new AccelerateInterpolator());
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0k8z
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    Drawable background = this.a.b.getBackground();
                    Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
                    ((TransitionDrawable) background).startTransition(150);
                }
            });
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(150L);
            animatorSet2.setInterpolator(new AccelerateInterpolator());
            animatorSet2.playTogether(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0k90
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    this.a.setClickable(true);
                    this.a.setEnabled(true);
                }
            });
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playSequentially(animatorSet, animatorSet2);
            animatorSet3.start();
            return;
        }
        Drawable background = this.b.getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.TransitionDrawable");
        ((TransitionDrawable) background).startTransition(150);
        this.d.setAlpha(1.0f);
        this.c.setAlpha(0.0f);
        setClickable(true);
        setEnabled(true);
    }
}

package com.bytedance.android.shopping.anchorv3.commentv2.view;

import X.C0XNL;
import X.C357840Dtj;
import Y.ATListenerS253S0000000_26;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public final class CommentExpandableTextView extends AppCompatTextView {
    public SpannableString a;
    public String b;
    public String c;
    public float d;
    public float e;
    public int f;
    public int g;
    public final int h;
    public ATListenerS253S0000000_26 i;
    public Function1<? super Integer, Unit> j;

    public final View.OnTouchListener getLinkClickListener() {
        ATListenerS253S0000000_26 aTListenerS253S0000000_26 = this.i;
        if (aTListenerS253S0000000_26 != null) {
            return aTListenerS253S0000000_26;
        }
        ATListenerS253S0000000_26 aTListenerS253S0000000_262 = new ATListenerS253S0000000_26(0);
        this.i = aTListenerS253S0000000_262;
        return aTListenerS253S0000000_262;
    }

    public final void setRvScrollListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j = listener;
    }

    public final void setOriginText(SpannableString text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (!Intrinsics.areEqual(text.toString(), this.a.toString())) {
            this.a = text;
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.15Op
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIJJLI(false);
                }
            });
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.v.CommentExpandableTextView", "com_bytedance_android_shopping_anchorv3_commentv2_view_CommentExpandableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, android.text.SpannableStringBuilder, java.lang.CharSequence] */
    public final void LJIJJLI(boolean z) {
        Layout layoutLJIL = LJIL(this.a);
        if (this.h > 0) {
            int lineCount = layoutLJIL.getLineCount();
            int i = this.h;
            if (lineCount > i) {
                int lineStart = layoutLJIL.getLineStart(i) - 1;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? Append = new SpannableStringBuilder(this.a.subSequence(0, lineStart)).append((CharSequence) "... ").append((CharSequence) this.b);
                objectRef.element = Append;
                SpannableString spannableStringValueOf = SpannableString.valueOf(Append);
                Intrinsics.checkNotNullExpressionValue(spannableStringValueOf, "valueOf(...)");
                Layout layoutLJIL2 = LJIL(spannableStringValueOf);
                while (layoutLJIL2.getLineCount() > this.h && lineStart - 1 > 0) {
                    ?? Append2 = new SpannableStringBuilder(this.a.subSequence(0, lineStart)).append((CharSequence) "... ").append((CharSequence) this.b);
                    objectRef.element = Append2;
                    SpannableString spannableStringValueOf2 = SpannableString.valueOf(Append2);
                    Intrinsics.checkNotNullExpressionValue(spannableStringValueOf2, "valueOf(...)");
                    layoutLJIL2 = LJIL(spannableStringValueOf2);
                }
                LJIJJ(layoutLJIL2.getHeight(), new ALambdaS567S0200000_42(this, (CommentExpandableTextView) objectRef, (Ref.ObjectRef<SpannableStringBuilder>) 5), z);
                return;
            }
        }
        setText(this.a);
        LJIJJ(LJIL(this.a).getHeight(), null, false);
    }

    public final Layout LJIL(SpannableString spannableString) {
        int i = Build.VERSION.SDK_INT;
        if (i > 23) {
            StaticLayout.Builder ellipsizedWidth = StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), getPaint(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()).setAlignment(Layout.Alignment.ALIGN_NORMAL).setTextDirection(TextDirectionHeuristics.FIRSTSTRONG_LTR).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(getIncludeFontPadding()).setBreakStrategy(getBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency()).setEllipsize(getEllipsize()).setEllipsizedWidth((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
            Intrinsics.checkNotNullExpressionValue(ellipsizedWidth, "setEllipsizedWidth(...)");
            if (i > 28) {
                ellipsizedWidth.setUseLineSpacingFromFallbacks(isFallbackLineSpacing());
            } else {
                if (i > 26) {
                }
                StaticLayout staticLayoutBuild = ellipsizedWidth.build();
                Intrinsics.checkNotNull(staticLayoutBuild);
                return staticLayoutBuild;
            }
            ellipsizedWidth.setJustificationMode(getJustificationMode());
            StaticLayout staticLayoutBuild2 = ellipsizedWidth.build();
            Intrinsics.checkNotNull(staticLayoutBuild2);
            return staticLayoutBuild2;
        }
        return new StaticLayout(spannableString, getPaint(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CommentExpandableTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIJJ(int i, final Function0 function0, boolean z) {
        if (!z) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getHeight(), i);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) this, 53));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.04YM
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentExpandableTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new SpannableString("");
        String string = context.getString(R.string.__res_0x7f112c77);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.b = string;
        String string2 = context.getString(R.string.__res_0x7f111576);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.c = string2;
        this.d = C357840Dtj.LIZJ(14);
        this.e = C357840Dtj.LIZJ(14);
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        this.f = companion.getColor(context, R.color.__res_0x7f0608a3);
        this.g = companion.getColor(context, R.color.__res_0x7f0608a3);
        this.h = 4;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0403ba, R.attr.__res_0x7f0403bb, R.attr.__res_0x7f0403bc, R.attr.__res_0x7f0405a7, R.attr.__res_0x7f0405a8, R.attr.__res_0x7f0405a9, R.attr.__res_0x7f0408e6});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        String string3 = typedArrayObtainStyledAttributes.getString(3);
        if (string3 == null) {
            string3 = getContext().getString(R.string.__res_0x7f112c77);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        }
        this.b = string3;
        String string4 = typedArrayObtainStyledAttributes.getString(0);
        if (string4 == null) {
            string4 = getContext().getString(R.string.__res_0x7f111576);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        }
        this.c = string4;
        this.d = typedArrayObtainStyledAttributes.getDimension(5, this.d);
        this.e = typedArrayObtainStyledAttributes.getDimension(2, this.e);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.f = typedArrayObtainStyledAttributes.getColor(4, companion.getColor(context2, R.color.__res_0x7f0608a3));
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.g = typedArrayObtainStyledAttributes.getColor(1, companion.getColor(context3, R.color.__res_0x7f0608a3));
        typedArrayObtainStyledAttributes.recycle();
    }
}

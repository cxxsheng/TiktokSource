package com.ss.android.ugc.aweme.im.sdk.view.growth;

import X.C0XNL;
import android.animation.Animator;
import android.animation.FloatEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.ugc.aweme.im.sdk.view.growth.NumberSlipTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class NumberSlipTextView extends DmtTextView {
    public List<String> a;
    public List<String> b;
    public List<Float> c;
    public List<Float> d;
    public Set<Integer> e;
    public float f;
    public ValueAnimator g;
    public boolean h;
    public long i;
    public long j;
    public Function0<Unit> k;
    public Interpolator l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10874m;
    public int n;

    public final Interpolator getNumberInterceptor() {
        return this.l;
    }

    public final Function0<Unit> getOnAnimationEndListener() {
        return this.k;
    }

    private final int getAvailableWidth() {
        return (getWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private final float getBeginX() {
        if (getLayout() != null) {
            return r1.getLineBaseline(0);
        }
        return (-getPaint().getFontMetrics().top) + getPaddingTop();
    }

    private final Long getValidTextNumber() {
        if (this.h) {
            return Long.valueOf(this.j);
        }
        return StringsKt__StringNumberConversionsKt.toLongOrNull(StringsKt__StringsKt.trim((CharSequence) getText().toString()).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashSet, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.Set<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Set] */
    private final float getWidthOffset() {
        ?? linkedHashSet;
        this.a.size();
        ((ArrayList) this.b).size();
        int i = 0;
        if (this.a.size() != ((ArrayList) this.b).size()) {
            if (this.a.size() > ((ArrayList) this.b).size()) {
                List<String> list = this.b;
                int size = this.a.size() - ((ArrayList) this.b).size();
                ArrayList arrayList = new ArrayList(size);
                while (i < size) {
                    arrayList.add(" ");
                    i++;
                }
                ((ArrayList) list).addAll(arrayList);
            }
            linkedHashSet = CollectionsKt___CollectionsKt.toSet(CollectionsKt__CollectionsKt.getIndices(this.a));
        } else {
            linkedHashSet = new LinkedHashSet();
            int size2 = this.b.size();
            while (i < size2) {
                if (!Intrinsics.areEqual(((ArrayList) this.b).get(i), this.a.get(i))) {
                    linkedHashSet.add(Integer.valueOf(i));
                }
                i++;
            }
        }
        this.e = linkedHashSet;
        return (getPaint().measureText(String.valueOf(this.j)) - getPaint().measureText(getText().toString())) + getPaint().measureText(" ");
    }

    public final void setOnAnimationEndListener(Function0<Unit> function0) {
        this.k = function0;
    }

    public final void setNumberInterceptor(Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        this.l = interpolator;
    }

    public final boolean LJJ(String str) {
        TextPaint paint = getPaint();
        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
        if (paint.measureText(str) > getAvailableWidth()) {
            return true;
        }
        return false;
    }

    public final List<Float> LJJIFFI(List<String> list) {
        float fMeasureText;
        String str;
        Layout layout = getLayout();
        if (layout != null) {
            fMeasureText = layout.getLineLeft(0);
        } else {
            fMeasureText = 0.0f;
        }
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Float.valueOf(fMeasureText));
            TextPaint paint = getPaint();
            if (i >= 0 && i < list.size()) {
                str = list.get(i);
            } else {
                str = "0";
            }
            fMeasureText += paint.measureText(str);
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.v.gro3.NumberSlipTextView", "com_ss_android_ugc_aweme_im_sdk_view_growth_NumberSlipTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float height;
        float f;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!this.h) {
            super.onDraw(canvas);
            return;
        }
        float beginX = getBeginX();
        float f2 = this.f + beginX;
        if (this.n == 1) {
            height = -getPaint().getFontMetrics().bottom;
            f = this.f;
        } else {
            height = getLayout().getHeight() - getPaint().getFontMetrics().top;
            f = this.f;
        }
        float f3 = height + f;
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (this.e.contains(Integer.valueOf(i))) {
                canvas.drawText((String) ((ArrayList) this.b).get(i), getPaddingLeft() + LJIL(i, this.d), f2, getPaint());
                canvas.drawText(this.a.get(i), getPaddingLeft() + LJIL(i, this.c), f3, getPaint());
            } else {
                canvas.drawText((String) ((ArrayList) this.b).get(i), getPaddingLeft() + LJIL(i, this.c), beginX, getPaint());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumberSlipTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = CollectionsKt__CollectionsKt.emptyList();
        this.b = new ArrayList();
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.d = CollectionsKt__CollectionsKt.emptyList();
        this.e = SetsKt__SetsKt.emptySet();
        this.i = 1000L;
        this.l = new LinearInterpolator();
        this.f10874m = " ";
        setGravity(8388611);
    }

    public final float LJIL(int i, List<Float> list) {
        Float fValueOf;
        if (i >= 0 && i < list.size()) {
            fValueOf = list.get(i);
        } else {
            fValueOf = Float.valueOf(i * getPaint().measureText("0"));
        }
        return fValueOf.floatValue();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) charSequence);
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        this.h = false;
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        IMExtKt.LJIJJLI(new ALambdaS545S0200000_20(charSequence, this, 74), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                Exception e = exc;
                Intrinsics.checkNotNullParameter(e, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return Unit.INSTANCE;
            }
        });
        super.setText(strRelease, bufferType);
    }

    public final boolean LJJI(long j, long j2) {
        Long validTextNumber;
        if (getHeight() == 0 || j <= 0 || ((validTextNumber = getValidTextNumber()) != null && j == validTextNumber.longValue())) {
            return false;
        }
        if (this.h) {
            this.h = false;
            ValueAnimator valueAnimator = this.g;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            setText(String.valueOf(this.j));
        }
        ValueAnimator valueAnimator2 = this.g;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.i = j2;
        this.h = true;
        this.j = j;
        List list = CollectionsKt___CollectionsKt.toList(StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) String.valueOf(j)).toString(), new String[]{""}, false, 0, 6, (Object) null));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(obj, "")) {
                arrayList.add(obj);
            }
        }
        this.a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f10874m);
        arrayList2.addAll(this.a);
        this.a = arrayList2;
        this.n = 1;
        int height = getHeight();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(this.f10874m);
        List list2 = CollectionsKt___CollectionsKt.toList(StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) getText().toString()).toString(), new String[]{""}, false, 0, 6, (Object) null));
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : list2) {
            if (!Intrinsics.areEqual(obj2, "")) {
                arrayList4.add(obj2);
            }
        }
        arrayList3.addAll(arrayList4);
        this.b = arrayList3;
        final float widthOffset = getWidthOffset();
        this.c = LJJIFFI(this.a);
        this.d = LJJIFFI(this.b);
        final float f = height;
        final int width = getWidth();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 100.0f);
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setInterpolator(this.l);
            final FloatEvaluator floatEvaluator = new FloatEvaluator();
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0Wt4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.getAnimatedValue();
                    float animatedFraction = it.getAnimatedFraction();
                    if (widthOffset != 0.0f) {
                        this.getLayoutParams().width = (int) (width + (widthOffset * animatedFraction));
                    }
                    NumberSlipTextView numberSlipTextView = this;
                    Float fEvaluate = floatEvaluator.evaluate(animatedFraction, (Number) Float.valueOf(0.0f), (Number) Float.valueOf(f));
                    Intrinsics.checkNotNullExpressionValue(fEvaluate, "evaluate(...)");
                    numberSlipTextView.f = fEvaluate.floatValue();
                    if (widthOffset == 0.0f) {
                        this.invalidate();
                    } else {
                        this.requestLayout();
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Wt3
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    Function0<Unit> onAnimationEndListener = this.a.getOnAnimationEndListener();
                    if (onAnimationEndListener != null) {
                        onAnimationEndListener.invoke();
                    }
                    NumberSlipTextView numberSlipTextView = this.a;
                    numberSlipTextView.h = false;
                    ValueAnimator valueAnimator3 = numberSlipTextView.g;
                    if (valueAnimator3 != null) {
                        valueAnimator3.cancel();
                    }
                    NumberSlipTextView numberSlipTextView2 = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.a.f10874m);
                    sb.append(this.a.j);
                    numberSlipTextView2.setText(StringBuilderCache.release(sb));
                    if (widthOffset != 0.0f) {
                        this.a.getLayoutParams().width = (int) (width + widthOffset);
                    }
                }
            });
            valueAnimatorOfFloat.setDuration(this.i);
        } else {
            valueAnimatorOfFloat = null;
        }
        this.g = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.start();
        }
        return true;
    }
}

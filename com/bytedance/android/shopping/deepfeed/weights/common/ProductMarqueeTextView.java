package com.bytedance.android.shopping.deepfeed.weights.common;

import X.C0N46;
import X.C0N47;
import X.C0O2M;
import X.C0XNL;
import X.C1108004Ex;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Scroller;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ProductMarqueeTextView extends C0O2M {

    /* renamed from: t, reason: collision with root package name */
    public final C1108004Ex f7109t;

    public final void setWeight(Integer num) {
        if (num != null) {
            num.intValue();
            ConcurrentHashMap<String, C0N47> concurrentHashMap = C0N46.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Typeface typefaceLIZLLL = C0N46.LIZLLL("DouyinNumberABC-Medium", num, context);
            if (typefaceLIZLLL != null) {
                setTypeface(typefaceLIZLLL);
            }
        }
    }

    @Override // X.C0O2M, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.deepfeed.wei.com.ProductMarqueeTextView", "com_bytedance_android_shopping_deepfeed_weights_common_ProductMarqueeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProductMarqueeTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        Pair<Integer, Integer> pairLIZJ;
        C1108004Ex c1108004Ex = this.f7109t;
        if (c1108004Ex != null && (pairLIZJ = c1108004Ex.LIZJ(i, i2)) != null) {
            super.onMeasure(pairLIZJ.getFirst().intValue(), pairLIZJ.getSecond().intValue());
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // X.C0O2M, android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        Scroller scroller = this.c;
        if (scroller != null) {
            scroller.startScroll(0, 0, 0, 0, 0);
        }
        setCurrentLoop(0);
        setScrollEnd(false);
        setHasAdjusted(false);
        setMFirst(true);
        scrollTo(0, 0);
        Scroller mScroller = getMScroller();
        if (mScroller != null) {
            mScroller.forceFinished(true);
        }
        super.onVisibilityChanged(changedView, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductMarqueeTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f7109t = C1108004Ex.LIZJ;
        setWeight(400);
    }
}

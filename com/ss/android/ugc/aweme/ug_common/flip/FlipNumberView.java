package com.ss.android.ugc.aweme.ug_common.flip;

import X.C0XNL;
import X.C10882047h;
import X.C537801wT;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.ALambdaS26S0102000_1;
import kotlin.jvm.internal.ALambdaS2S0103000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;

/* loaded from: classes12.dex */
public final class FlipNumberView extends LinearLayout {
    public static final List<String> j = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", ProfileManager.VERSION, "2", "3", "4", "5", "6", "7", "8", GeckoXAdapter.DEFAULT_BUCKET_ID, "0", ProfileManager.VERSION, "2", "3", "4", "5", "6", "7", "8", GeckoXAdapter.DEFAULT_BUCKET_ID});
    public boolean a;
    public final List<FlipTextView> b;
    public final FlipDotView c;
    public final List<FlipTextView> d;
    public C10882047h e;
    public long f;
    public long g;
    public long h;
    public TimeInterpolator i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlipNumberView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getHasInit() {
        return this.a;
    }

    public final long getMaxNumberDuration() {
        return this.g;
    }

    public final long getNumberDuration() {
        return this.f;
    }

    public final TimeInterpolator getNumberInterpolator() {
        return this.i;
    }

    public final long getNumberInterval() {
        return this.h;
    }

    public final void LJI() {
        if (!this.a) {
            this.a = true;
            setOrientation(0);
            setGravity(17);
            this.c.setVisibility(8);
            addView(this.c);
        }
    }

    public final void setHasInit(boolean z) {
        this.a = z;
    }

    public final void setMaxNumberDuration(long j2) {
        this.g = j2;
    }

    public final void setNumberDuration(long j2) {
        this.f = j2;
    }

    public final void setNumberInterval(long j2) {
        this.h = j2;
    }

    public final void setNumberInterpolator(TimeInterpolator timeInterpolator) {
        Intrinsics.checkNotNullParameter(timeInterpolator, "<set-?>");
        this.i = timeInterpolator;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug_.flip.FlipNumberView", "com_ss_android_ugc_aweme_ug_common_flip_FlipNumberView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextAttr(C10882047h attr) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.e = attr;
        Iterator<FlipTextView> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().setTextAttr(attr);
        }
        this.c.setTextAttr(attr);
        Iterator<FlipTextView> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().setTextAttr(attr);
        }
    }

    public final void LJFF(final float f, final int i) {
        C537801wT.LIZIZ(new Runnable() { // from class: X.0491
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
                this.a.LIZJ(i, 0.0f, f, false);
                this.a.LIZLLL(i, 0.0f, f, false);
            }
        });
    }

    public static int LIZIZ(int i, int i2) {
        if (i2 <= 1) {
            return i % 10;
        }
        double d = 10.0f;
        return (i % ((int) Math.pow(d, i2))) / ((int) Math.pow(d, i2 - 1));
    }

    public final void LIZ(int i, boolean z) {
        if (i > 0) {
            C10882047h c10882047h = this.e;
            Iterator<Integer> it = new IntRange(1, i).iterator();
            while (it.hasNext()) {
                ((IntIterator) it).nextInt();
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FlipTextView flipTextView = new FlipTextView(context, null, 14);
                flipTextView.setVisibility(8);
                if (c10882047h != null) {
                    flipTextView.setTextAttr(c10882047h);
                }
                if (z) {
                    addView(flipTextView, 0);
                    ((ArrayList) this.b).add(0, flipTextView);
                } else {
                    addView(flipTextView);
                    ((ArrayList) this.d).add(flipTextView);
                }
            }
        }
    }

    public final void LJ(final float f, final float f2, final int i) {
        C537801wT.LIZIZ(new Runnable() { // from class: X.0490
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJI();
                this.a.LIZJ(i, f, f2, true);
                this.a.LIZLLL(i, f, f2, true);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FlipNumberView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0, 0);
        this.b = new ArrayList();
        this.c = new FlipDotView(context, null, 14);
        this.d = new ArrayList();
        this.f = 800L;
        this.g = 1500L;
        this.h = 200L;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.6f, 0.0f, 0.4f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.i = interpolatorCreate;
    }

    public final void LIZLLL(int i, float f, float f2, boolean z) {
        int i2 = (int) f;
        int i3 = (int) f2;
        int length = String.valueOf(i3).length();
        LIZ(length - ((ArrayList) this.b).size(), true);
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(this.b).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            ArrayList arrayList = (ArrayList) this.b;
            FlipTextView flipTextView = (FlipTextView) arrayList.get((arrayList.size() - 1) - iNextInt);
            if (iNextInt >= length) {
                flipTextView.setVisibility(8);
            } else {
                flipTextView.setVisibility(0);
                int i4 = iNextInt + 1;
                int iLIZIZ = LIZIZ(i2, i4);
                int iLIZIZ2 = LIZIZ(i3, i4);
                if (z) {
                    List<String> list = j;
                    if (iLIZIZ2 < iLIZIZ) {
                        iLIZIZ2 += 10;
                    }
                    flipTextView.LIZ(list, iLIZIZ, iLIZIZ2, new ALambdaS2S0103000_1(iNextInt, length, this, i, 1));
                } else {
                    flipTextView.setText(String.valueOf(iLIZIZ2));
                }
            }
        }
    }

    public final void LIZJ(int i, float f, float f2, boolean z) {
        if (i <= 0) {
            this.c.setVisibility(8);
            Iterator it = ((ArrayList) this.d).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
            return;
        }
        this.c.setVisibility(0);
        int iPow = (int) Math.pow(10.0f, i);
        float f3 = iPow;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(f * f3) % iPow;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(f2 * f3) % iPow;
        LIZ(i - ((ArrayList) this.d).size(), false);
        Iterator<Integer> it2 = CollectionsKt__CollectionsKt.getIndices(this.d).iterator();
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            FlipTextView flipTextView = (FlipTextView) ((ArrayList) this.d).get(iNextInt);
            if (iNextInt >= i) {
                flipTextView.setVisibility(8);
            } else {
                flipTextView.setVisibility(0);
                int i2 = i - iNextInt;
                int iLIZIZ = LIZIZ(iRoundToInt, i2);
                int iLIZIZ2 = LIZIZ(iRoundToInt2, i2);
                if (z) {
                    List<String> list = j;
                    if (iLIZIZ2 < iLIZIZ) {
                        iLIZIZ2 += 10;
                    }
                    flipTextView.LIZ(list, iLIZIZ, iLIZIZ2, new ALambdaS26S0102000_1(i, iNextInt, this, 3));
                } else {
                    flipTextView.setText(String.valueOf(iLIZIZ2));
                }
            }
        }
    }
}

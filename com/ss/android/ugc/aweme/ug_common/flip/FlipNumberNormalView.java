package com.ss.android.ugc.aweme.ug_common.flip;

import X.C0XNL;
import X.C10882047h;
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
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.ALambdaS26S0102000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;

/* loaded from: classes12.dex */
public final class FlipNumberNormalView extends LinearLayout {
    public static final List<String> i = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", ProfileManager.VERSION, "2", "3", "4", "5", "6", "7", "8", GeckoXAdapter.DEFAULT_BUCKET_ID, "0", ProfileManager.VERSION, "2", "3", "4", "5", "6", "7", "8", GeckoXAdapter.DEFAULT_BUCKET_ID});
    public boolean a;
    public final List<FlipTextView> b;
    public final FlipDotView c;
    public final List<FlipTextView> d;
    public C10882047h e;
    public long f;
    public long g;
    public TimeInterpolator h;

    public final long getNumberDuration() {
        return this.f;
    }

    public final TimeInterpolator getNumberInterpolator() {
        return this.h;
    }

    public final long getNumberInterval() {
        return this.g;
    }

    public final void LJ() {
        if (!this.a) {
            this.a = true;
            setOrientation(0);
            setGravity(17);
            this.c.setVisibility(8);
            addView(this.c);
        }
    }

    public final void setNumberDuration(long j) {
        this.f = j;
    }

    public final void setNumberInterval(long j) {
        this.g = j;
    }

    public final void setNumberInterpolator(TimeInterpolator timeInterpolator) {
        Intrinsics.checkNotNullParameter(timeInterpolator, "<set-?>");
        this.h = timeInterpolator;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug_.flip.FlipNumberNormalView", "com_ss_android_ugc_aweme_ug_common_flip_FlipNumberNormalView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    public static int LIZIZ(int i2, int i3) {
        if (i3 <= 1) {
            return i2 % 10;
        }
        double d = 10.0f;
        return (i2 % ((int) Math.pow(d, i3))) / ((int) Math.pow(d, i3 - 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlipNumberNormalView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList();
        this.c = new FlipDotView(context, null, 14);
        this.d = new ArrayList();
        this.f = 800L;
        this.g = 200L;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.6f, 0.0f, 0.4f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.h = interpolatorCreate;
    }

    public final void LIZ(int i2, boolean z) {
        if (i2 > 0) {
            C10882047h c10882047h = this.e;
            Iterator<Integer> it = new IntRange(1, i2).iterator();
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

    public final void LIZLLL(int i2, float f, float f2, boolean z) {
        int i3 = (int) f;
        int i4 = (int) f2;
        int length = String.valueOf(i4).length();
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
                int i5 = iNextInt + 1;
                int iLIZIZ = LIZIZ(i3, i5);
                int iLIZIZ2 = LIZIZ(i4, i5);
                if (z) {
                    List<String> list = i;
                    if (iLIZIZ2 < iLIZIZ) {
                        iLIZIZ2 += 10;
                    }
                    flipTextView.LIZ(list, iLIZIZ, iLIZIZ2, new ALambdaS26S0102000_1(i2, iNextInt, this, 2));
                } else {
                    flipTextView.setText(String.valueOf(iLIZIZ2));
                }
            }
        }
    }

    public final void LIZJ(int i2, float f, float f2, boolean z) {
        if (i2 <= 0) {
            this.c.setVisibility(8);
            Iterator it = ((ArrayList) this.d).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
            return;
        }
        this.c.setVisibility(0);
        int iPow = (int) Math.pow(10.0f, i2);
        float f3 = iPow;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(f * f3) % iPow;
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(f2 * f3) % iPow;
        LIZ(i2 - ((ArrayList) this.d).size(), false);
        Iterator<Integer> it2 = CollectionsKt__CollectionsKt.getIndices(this.d).iterator();
        while (it2.hasNext()) {
            int iNextInt = ((IntIterator) it2).nextInt();
            FlipTextView flipTextView = (FlipTextView) ((ArrayList) this.d).get(iNextInt);
            if (iNextInt >= i2) {
                flipTextView.setVisibility(8);
            } else {
                flipTextView.setVisibility(0);
                int i3 = i2 - iNextInt;
                int iLIZIZ = LIZIZ(iRoundToInt, i3);
                int iLIZIZ2 = LIZIZ(iRoundToInt2, i3);
                if (z) {
                    List<String> list = i;
                    if (iLIZIZ2 < iLIZIZ) {
                        iLIZIZ2 += 10;
                    }
                    flipTextView.LIZ(list, iLIZIZ, iLIZIZ2, new ALambdaS26S0102000_1(i2, iNextInt, this, 1));
                } else {
                    flipTextView.setText(String.valueOf(iLIZIZ2));
                }
            }
        }
    }
}

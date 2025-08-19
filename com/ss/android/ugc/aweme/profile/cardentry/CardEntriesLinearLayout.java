package com.ss.android.ugc.aweme.profile.cardentry;

import X.C0XNL;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes12.dex */
public final class CardEntriesLinearLayout extends ViewGroup {
    public static final int b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 67, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public float a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardEntriesLinearLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.car1.CardEntriesLinearLayout", "com_ss_android_ugc_aweme_profile_cardentry_CardEntriesLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int size = View.MeasureSpec.getSize(i);
        Pair<Integer, Integer> pairLIZ = LIZ(childCount, i, i2, null);
        int iIntValue = pairLIZ.getFirst().intValue();
        int iIntValue2 = pairLIZ.getSecond().intValue();
        int i3 = childCount - 1;
        int i4 = c;
        int i5 = (i3 * i4) + iIntValue;
        int i6 = b;
        int i7 = (i3 * i6) + iIntValue;
        if (size >= i5 || (getChildCount() == 3 && UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 390, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) {
            int childCount2 = getChildCount() - 1;
            int i8 = e;
            setMeasuredDimension(iIntValue + (childCount2 * i8), iIntValue2);
            this.a = i8;
            return;
        }
        if (size >= i7) {
            setMeasuredDimension(size, iIntValue2);
            this.a = (size - iIntValue) / (getChildCount() - 1);
            return;
        }
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            if (childCount > 4) {
                int iIntValue3 = LIZ(4, i, i2, null).getFirst().intValue();
                int i9 = (i6 * 3) + iIntValue3;
                if (size >= (i4 * 3) + iIntValue3) {
                    this.a = e;
                    setMeasuredDimension((int) (iIntValue + ((getChildCount() - 1) * this.a)), iIntValue2);
                    return;
                } else if (size > i9) {
                    this.a = (size - iIntValue3) / 3;
                    setMeasuredDimension((int) (iIntValue + ((getChildCount() - 1) * this.a)), iIntValue2);
                    return;
                } else {
                    this.a = d;
                    setMeasuredDimension((int) (iIntValue + ((getChildCount() - 1) * this.a)), iIntValue2);
                    return;
                }
            }
            this.a = d;
            setMeasuredDimension((int) (iIntValue + ((getChildCount() - 1) * this.a)), iIntValue2);
            return;
        }
        LIZIZ(i, i2, childCount, size, iIntValue, iIntValue2);
    }

    public final Pair<Integer, Integer> LIZ(int i, int i2, int i3, Function1<? super View, Unit> function1) {
        int measuredWidth = 0;
        int iCoerceAtLeast = 0;
        for (int i4 = 0; i4 < i; i4++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i4);
            if (function1 != null) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                function1.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
            measureChild(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i2, i3);
            measuredWidth += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
        }
        return new Pair<>(Integer.valueOf(measuredWidth), Integer.valueOf(iCoerceAtLeast));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        float f = 0.0f;
        for (int i5 = 0; i5 < childCount; i5++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            float measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + f;
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout((int) f, marginLayoutParams.topMargin, (int) measuredWidth, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + marginLayoutParams.topMargin);
            f = this.a + measuredWidth;
        }
    }

    public final void LIZIZ(int i, int i2, int i3, int i4, int i5, int i6) {
        int iIntValue = LIZ(i3, i, i2, AFLambdaS353S0000000_1.get$arr$(356)).getFirst().intValue();
        int i7 = i3 - 1;
        int i8 = (c * i7) + iIntValue;
        int i9 = (i7 * b) + iIntValue;
        if (i4 >= i8) {
            int i10 = e;
            this.a = i10;
            setMeasuredDimension(i5 + ((getChildCount() - 1) * i10), i6);
        } else if (i4 > i9) {
            this.a = (i4 - iIntValue) / (getChildCount() - 1);
            setMeasuredDimension(i4, i6);
        } else {
            LIZ(i3, i, i2, AFLambdaS353S0000000_1.get$arr$(355));
            int i11 = d;
            this.a = i11;
            setMeasuredDimension(i5 + ((getChildCount() - 1) * i11), i6);
        }
    }
}

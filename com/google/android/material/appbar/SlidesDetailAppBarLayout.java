package com.google.android.material.appbar;

import X.C0XNL;
import X.C550890LcK;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class SlidesDetailAppBarLayout extends AppBarLayout {
    public boolean needAdjustNestedPreScrollRange;
    public final Lazy sizeVM$delegate;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SlidesDetailAppBarLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public boolean com_google_android_material_appbar_SlidesDetailAppBarLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_google_android_material_appbar_SlidesDetailAppBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private final C550890LcK getSizeVM() {
        return (C550890LcK) this.sizeVM$delegate.getValue();
    }

    private final int getAppBarUpOffsetDev() {
        C550890LcK sizeVM = getSizeVM();
        if (sizeVM == null) {
            return 0;
        }
        return RangesKt___RangesKt.coerceAtLeast((sizeVM.a - sizeVM.c) - sizeVM.d, 0);
    }

    @Override // com.google.android.material.appbar.AppBarLayout
    public int getUpNestedPreScrollRange() {
        if (this.needAdjustNestedPreScrollRange) {
            return super.getUpNestedPreScrollRange() - getAppBarUpOffsetDev();
        }
        return super.getUpNestedPreScrollRange();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlidesDetailAppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.needAdjustNestedPreScrollRange = true;
        this.sizeVM$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS844S0100000_13(context, 64));
    }

    public static boolean com_google_android_material_appbar_SlidesDetailAppBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SlidesDetailAppBarLayout slidesDetailAppBarLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(slidesDetailAppBarLayout.com_google_android_material_appbar_SlidesDetailAppBarLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, slidesDetailAppBarLayout);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public /* synthetic */ SlidesDetailAppBarLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}

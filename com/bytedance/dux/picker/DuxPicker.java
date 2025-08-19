package com.bytedance.dux.picker;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes43.dex */
public final class DuxPicker extends ConstraintLayout {
    public static final DuxComponent h = DuxComponent.PICKER;
    public final boolean a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public boolean g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxPicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, false, 28);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final View getBottomMask() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final View getTopMask() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final WheelView getWheelView1() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WheelView) value;
    }

    private final WheelView getWheelView2() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WheelView) value;
    }

    private final WheelView getWheelView3() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (WheelView) value;
    }

    public final List<WheelView> getWheelViews() {
        ArrayList arrayList = new ArrayList();
        if (ViewExtensionsKt.isVisibile(getWheelView1())) {
            arrayList.add(getWheelView1());
        }
        if (ViewExtensionsKt.isVisibile(getWheelView2())) {
            arrayList.add(getWheelView2());
        }
        if (ViewExtensionsKt.isVisibile(getWheelView3())) {
            arrayList.add(getWheelView3());
        }
        return arrayList;
    }

    private final void setAdaptLargeFontInternal(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.g = DuxLargeFontHelper.LIZ(h, bool);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.pic.DuxPicker", "com_bytedance_dux_picker_DuxPicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final List<WheelView> setEntries(List<String> firstColumnEntries) {
        Intrinsics.checkNotNullParameter(firstColumnEntries, "firstColumnEntries");
        getWheelView1().setEntries(firstColumnEntries);
        ViewExtensionsKt.makeGone(getWheelView2());
        ViewExtensionsKt.makeGone(getWheelView3());
        return CollectionsKt__CollectionsJVMKt.listOf(getWheelView1());
    }

    public final List<WheelView> setEntries(List<String> firstColumnEntries, List<String> secondColumnEntries) {
        Intrinsics.checkNotNullParameter(firstColumnEntries, "firstColumnEntries");
        Intrinsics.checkNotNullParameter(secondColumnEntries, "secondColumnEntries");
        getWheelView1().setShowTopRightCorner(false);
        getWheelView1().setShowBottomRightCorner(false);
        ViewExtensionsKt.LJIIIIZZ(getWheelView2());
        ViewExtensionsKt.makeGone(getWheelView3());
        float f = 32;
        getWheelView1().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        getWheelView2().setPadding(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        getWheelView1().setShowTopRightCorner(false);
        getWheelView1().setShowBottomRightCorner(false);
        getWheelView2().setShowTopLeftCorner(false);
        getWheelView2().setShowBottomLeftCorner(false);
        getWheelView1().setEntries(firstColumnEntries);
        getWheelView2().setEntries(secondColumnEntries);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new WheelView[]{getWheelView1(), getWheelView2()});
    }

    public final List<WheelView> setEntries(List<String> firstColumnEntries, List<String> secondColumnEntries, List<String> thirdColumnEntries) {
        Intrinsics.checkNotNullParameter(firstColumnEntries, "firstColumnEntries");
        Intrinsics.checkNotNullParameter(secondColumnEntries, "secondColumnEntries");
        Intrinsics.checkNotNullParameter(thirdColumnEntries, "thirdColumnEntries");
        getWheelView1().setEntries(firstColumnEntries);
        getWheelView2().setEntries(secondColumnEntries);
        ViewExtensionsKt.LJIIIIZZ(getWheelView2());
        getWheelView3().setEntries(thirdColumnEntries);
        ViewExtensionsKt.LJIIIIZZ(getWheelView3());
        float f = 24;
        getWheelView1().setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        getWheelView3().setPadding(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        getWheelView1().setShowTopRightCorner(false);
        getWheelView1().setShowBottomRightCorner(false);
        getWheelView2().setShowTopLeftCorner(false);
        getWheelView2().setShowBottomLeftCorner(false);
        getWheelView2().setShowTopRightCorner(false);
        getWheelView2().setShowBottomRightCorner(false);
        getWheelView3().setShowTopLeftCorner(false);
        getWheelView3().setShowBottomLeftCorner(false);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new WheelView[]{getWheelView1(), getWheelView2(), getWheelView3()});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxPicker(Context context, AttributeSet attributeSet, boolean z, int i) {
        int iRoundToInt;
        int iRoundToInt2;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        z = (i & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.a = z;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 90));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 91));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 92));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 89));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 88));
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.g = DuxLargeFontHelper.LIZ(h, null);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0c1f, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f04085e, R.attr.__res_0x7f0409a2, R.attr.__res_0x7f0409a3});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setAdaptLargeFontInternal(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false)));
        }
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(1, z);
        this.a = z2;
        typedArrayObtainStyledAttributes.recycle();
        ALambdaS931S0100000_47 aLambdaS931S0100000_47 = new ALambdaS931S0100000_47(this, 49);
        if (this.g) {
            aLambdaS931S0100000_47.invoke(getWheelView1());
            aLambdaS931S0100000_47.invoke(getWheelView2());
            aLambdaS931S0100000_47.invoke(getWheelView3());
            View topMask = getTopMask();
            ViewGroup.LayoutParams layoutParams = topMask.getLayoutParams();
            if (layoutParams != null) {
                if (z2) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                layoutParams.height = iRoundToInt;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topMask, layoutParams);
                View bottomMask = getBottomMask();
                ViewGroup.LayoutParams layoutParams2 = bottomMask.getLayoutParams();
                if (layoutParams2 != null) {
                    if (z2) {
                        iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    } else {
                        iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    layoutParams2.height = iRoundToInt2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomMask, layoutParams2);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
    }
}

package com.bytedance.android.shopping.anchorv3.detail.widget;

import X.C0XNL;
import X.C291100BMj;
import X.InterfaceC339800DDr;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes52.dex */
public final class InflowFeedServiceView extends C291100BMj<String> implements InterfaceC339800DDr {
    public int b;
    public float c;
    public int d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InflowFeedServiceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    public final int getDesiredChildHeight() {
        return this.d;
    }

    public final int getTextColor() {
        return this.b;
    }

    public final float getTextSizeDP() {
        return this.c;
    }

    public final void setDesiredChildHeight(int i) {
        this.d = i;
    }

    public final void setTextColor(int i) {
        this.b = i;
    }

    public final void setTextSizeDP(float f) {
        this.c = f;
    }

    public final void setDividerDrawableRes(int i) {
        setDividerDrawable(ResUtilKt.getDrawable(i));
    }

    @Override // X.C291100BMj, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.InflowFeedServiceView", "com_bytedance_android_shopping_anchorv3_detail_widget_InflowFeedServiceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C291100BMj
    public final void LIZ(List<? extends String> list) {
        super.LIZ(list);
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    TextView serviceView = getServiceView();
                    serviceView.setIncludeFontPadding(false);
                    serviceView.setGravity(17);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(serviceView, new LinearLayout.LayoutParams(-2, this.d));
                    serviceView.setSingleLine();
                    serviceView.setTextColor(this.b);
                    serviceView.setTextSize(1, this.c);
                    serviceView.setVisibility(0);
                    serviceView.setText(str);
                    addView(serviceView);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3;
        int i4;
        int i5;
        int iRoundToInt;
        int i6;
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0), i2);
            int size = View.MeasureSpec.getSize(i);
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            for (Object obj : ViewKt.getChildren(this)) {
                int i10 = i8 + 1;
                if (i8 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = (View) obj;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (i8 == 0) {
                    int measuredWidth = view.getMeasuredWidth();
                    if (marginLayoutParams != null) {
                        i6 = marginLayoutParams.leftMargin;
                    } else {
                        i6 = 0;
                    }
                    i5 = measuredWidth + i6;
                    if (marginLayoutParams != null) {
                        iRoundToInt = marginLayoutParams.rightMargin;
                    } else {
                        iRoundToInt = 0;
                    }
                } else {
                    int measuredWidth2 = view.getMeasuredWidth();
                    if (marginLayoutParams != null) {
                        i3 = marginLayoutParams.leftMargin;
                    } else {
                        i3 = 0;
                    }
                    int i11 = measuredWidth2 + i3;
                    if (marginLayoutParams != null) {
                        i4 = marginLayoutParams.rightMargin;
                    } else {
                        i4 = 0;
                    }
                    i5 = i11 + i4;
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 9, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                i9 += i5 + iRoundToInt;
                if (i9 > size) {
                    view.setVisibility(8);
                } else {
                    i7 = i9;
                }
                i8 = i10;
            }
            setMeasuredDimension(i7, getMeasuredHeight());
            return;
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InflowFeedServiceView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.b = ResUtilKt.getColor(R.color.__res_0x7f06081f);
        this.c = 12.0f;
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        setDividerDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f0811ae));
        setDividerPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}

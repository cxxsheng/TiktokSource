package com.bytedance.android.shopping.anchorv4.voavhs.base.components;

import X.C0XNL;
import X.C323100Cen;
import X.C337460D4r;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.ScaleFrame;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class KolGridComponentView extends FrameLayout {
    public final C337460D4r a;
    public List<KolReviewElement> b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KolGridComponentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.a.LJ(canvas);
        super.draw(canvas);
        this.a.LIZLLL(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.com7.KolGridComponentView", "com_bytedance_android_shopping_anchorv4_voavhs_base_components_KolGridComponentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List list, final Function0 function0) {
        List<KolReviewElement> listFilterNotNull;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.b = list;
        if (list != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list)) != null) {
            for (KolReviewElement kolReviewElement : listFilterNotNull) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C323100Cen c323100Cen = new C323100Cen(context);
                c323100Cen.LIZ(kolReviewElement, new FrameLayout.LayoutParams(-1, -1));
                addView(c323100Cen);
            }
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Cdq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float fFloatValue;
        KolReviewElement kolReviewElement;
        ScaleFrame scaleFrame;
        Float scaleWidth;
        super.onMeasure(i, i2);
        int i3 = 0;
        for (Object obj : ViewKt.getChildren(this)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            List<KolReviewElement> list = this.b;
            if (list != null && (kolReviewElement = (KolReviewElement) CollectionsKt___CollectionsKt.getOrNull(list, i3)) != null && (scaleFrame = kolReviewElement.getScaleFrame()) != null && (scaleWidth = scaleFrame.getScaleWidth()) != null) {
                fFloatValue = scaleWidth.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            int measuredWidth = (int) (fFloatValue * getMeasuredWidth());
            view.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824));
            i3 = i4;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public KolGridComponentView(Context context, AttributeSet attributeSet, int i) {
        View view;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        C337460D4r c337460D4r = new C337460D4r(this);
        this.a = c337460D4r;
        Object parent = getParent();
        if ((parent instanceof FrameLayout) && (view = (View) parent) != null) {
            view.setBackgroundColor(ResourceHelper.Companion.getColor(context, R.color.__res_0x7f061995));
        }
        c337460D4r.LJFF(new Radius(10, 10, 10, 10));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.LIZJ(i, i2);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ScaleFrame scaleFrame;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        Float scaleY;
        Float scaleX;
        Float scaleY2;
        Float scaleX2;
        KolReviewElement kolReviewElement;
        super.onLayout(z, i, i2, i + getMeasuredWidth(), i2 + getMeasuredWidth());
        int i5 = 0;
        for (Object obj : ViewKt.getChildren(this)) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            View view = (View) obj;
            List<KolReviewElement> list = this.b;
            if (list != null && (kolReviewElement = (KolReviewElement) CollectionsKt___CollectionsKt.getOrNull(list, i5)) != null) {
                scaleFrame = kolReviewElement.getScaleFrame();
            } else {
                scaleFrame = null;
            }
            float fFloatValue4 = 0.0f;
            if (scaleFrame != null && (scaleX2 = scaleFrame.getScaleX()) != null) {
                fFloatValue = scaleX2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            int measuredWidth = (int) (fFloatValue * getMeasuredWidth());
            if (scaleFrame != null && (scaleY2 = scaleFrame.getScaleY()) != null) {
                fFloatValue2 = scaleY2.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            int measuredWidth2 = (int) (fFloatValue2 * getMeasuredWidth());
            if (scaleFrame != null && (scaleX = scaleFrame.getScaleX()) != null) {
                fFloatValue3 = scaleX.floatValue();
            } else {
                fFloatValue3 = 0.0f;
            }
            int measuredWidth3 = ((int) (fFloatValue3 * getMeasuredWidth())) + view.getMeasuredWidth();
            if (scaleFrame != null && (scaleY = scaleFrame.getScaleY()) != null) {
                fFloatValue4 = scaleY.floatValue();
            }
            view.layout(measuredWidth, measuredWidth2, measuredWidth3, ((int) (fFloatValue4 * getMeasuredWidth())) + view.getMeasuredWidth());
            i5 = i6;
        }
    }
}

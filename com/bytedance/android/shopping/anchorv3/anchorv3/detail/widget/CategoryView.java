package com.bytedance.android.shopping.anchorv3.anchorv3.detail.widget;

import X.C0CSP;
import X.C0CSQ;
import X.C0CSR;
import X.C0XNL;
import X.C357840Dtj;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CategoryView extends View {
    public C0CSP a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CategoryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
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
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.anc.de.w.CategoryView", "com_bytedance_android_shopping_anchorv3_anchorv3_detail_widget_CategoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C0CSP categoryStyle, boolean z) {
        Intrinsics.checkNotNullParameter(categoryStyle, "categoryStyle");
        this.a = categoryStyle;
        if (categoryStyle instanceof C0CSQ) {
            if (z) {
                setBackgroundResource(R.color.__res_0x7f061996);
            } else {
                setBackgroundResource(R.color.__res_0x7f0619fe);
            }
        } else if (categoryStyle instanceof C0CSR) {
            setBackgroundResource(R.color.__res_0x7f0619fd);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        C0CSP c0csp = this.a;
        if (c0csp instanceof C0CSQ) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), 1);
        } else {
            if (c0csp instanceof C0CSR) {
                setMeasuredDimension(View.MeasureSpec.getSize(i), C357840Dtj.LIZIZ(10));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CategoryView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        C0CSQ c0csq = C0CSQ.LIZ;
        this.a = c0csq;
        if (isInEditMode()) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            layoutParams.height = 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
            setBackgroundResource(R.color.__res_0x7f0619fe);
        }
        LIZ(c0csq, false);
    }
}

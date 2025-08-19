package com.ss.android.ugc.aweme.search.common.ab;

import X.C0XNL;
import X.C1381705Me;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ECSearchABSkeletonDiagramView extends FrameLayout {
    public final C1381705Me a;
    public boolean b;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C1381705Me c1381705Me = this.a;
        if (c1381705Me != null) {
            c1381705Me.LIZJ();
        }
        super.onDetachedFromWindow();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.ab.ECSearchABSkeletonDiagramView", "com_ss_android_ugc_aweme_search_common_ab_ECSearchABSkeletonDiagramView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 0) {
            if (!this.b) {
                this.b = true;
                setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f08531b));
            }
            C1381705Me c1381705Me = this.a;
            if (c1381705Me != null) {
                c1381705Me.LIZIZ();
            }
        } else {
            C1381705Me c1381705Me2 = this.a;
            if (c1381705Me2 != null) {
                c1381705Me2.LIZJ();
            }
        }
        super.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECSearchABSkeletonDiagramView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1381705Me c1381705Me = new C1381705Me(context);
        this.a = c1381705Me;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1381705Me, new FrameLayout.LayoutParams(-1, -1));
        addView(c1381705Me);
    }
}

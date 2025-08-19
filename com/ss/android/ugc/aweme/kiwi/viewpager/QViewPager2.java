package com.ss.android.ugc.aweme.kiwi.viewpager;

import X.C0XNL;
import X.InterfaceC1654450t2u;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.viewpager.internal.QViewPager2Adapter;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class QViewPager2 extends FrameLayout {
    public final ViewPager2 a;
    public QViewPager2Adapter b;

    public final ViewPager2 getViewPager2() {
        return this.a;
    }

    public final InterfaceC1654450t2u<?> getDataCenter() {
        QViewPager2Adapter qViewPager2Adapter = this.b;
        if (qViewPager2Adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            qViewPager2Adapter = null;
        }
        return qViewPager2Adapter.d;
    }

    public final void LIZ(int i) {
        if (i >= 0) {
            QViewPager2Adapter qViewPager2Adapter = this.b;
            QViewPager2Adapter qViewPager2Adapter2 = null;
            if (qViewPager2Adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                qViewPager2Adapter = null;
            }
            if (i < qViewPager2Adapter.getItemCount()) {
                this.a.setCurrentItem(i);
                QViewPager2Adapter qViewPager2Adapter3 = this.b;
                if (qViewPager2Adapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    qViewPager2Adapter2 = qViewPager2Adapter3;
                }
                qViewPager2Adapter2.LLLLIL(i);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.kiw.vie4.QViewPager2", "com_ss_android_ugc_aweme_kiwi_viewpager_QViewPager2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QViewPager2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewPager2 viewPager2 = new ViewPager2(context, attributeSet, 0);
        this.a = viewPager2;
        addView(viewPager2, -1, -1);
    }
}

package com.ss.android.ugc.aweme.listen.v2.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ListenAwemeRefreshLayout extends SmartRefreshLayout {
    public float b4;
    public float k4;
    public final int l4;
    public boolean m4;
    public ViewPager2 n4;

    public final ViewPager2 getChildViewPager() {
        return this.n4;
    }

    public final void setChildViewPager(ViewPager2 viewPager2) {
        this.n4 = viewPager2;
    }

    @Override // com.scwang.smartrefresh.layout.SmartRefreshLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.ListenAwemeRefreshLayout", "com_ss_android_ugc_aweme_listen_v2_widget_ListenAwemeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.scwang.smartrefresh.layout.SmartRefreshLayout, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        ViewPager2 viewPager2 = this.n4;
        boolean zDispatchTouchEvent = false;
        if (viewPager2 != null && motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getActionMasked())) != null) {
            if (numValueOf.intValue() == 0) {
                this.b4 = motionEvent.getX();
                this.k4 = motionEvent.getY();
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    if (!this.m4) {
                        float fAbs = Math.abs(motionEvent.getX() - this.b4);
                        float fAbs2 = Math.abs(motionEvent.getY() - this.k4);
                        if (viewPager2.getOrientation() == 0) {
                            if (fAbs > this.l4 && fAbs > fAbs2) {
                                this.m4 = true;
                            } else if (fAbs2 > this.a && fAbs2 > fAbs * 1.5d) {
                                this.m4 = true;
                                viewPager2.setUserInputEnabled(false);
                            }
                        } else if (fAbs2 > this.l4 && fAbs2 > fAbs) {
                            this.m4 = true;
                        } else if (fAbs > this.a && fAbs > fAbs2 * 1.5d) {
                            this.m4 = true;
                            viewPager2.setUserInputEnabled(false);
                        }
                    }
                } else if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                    viewPager2.setUserInputEnabled(true);
                    this.m4 = false;
                }
            }
        }
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            return zDispatchTouchEvent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lis1.v2.w.ListenAwemeRefreshLayout", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            return zDispatchTouchEvent;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l4 = ViewConfiguration.get(context).getScaledPagingTouchSlop();
    }
}

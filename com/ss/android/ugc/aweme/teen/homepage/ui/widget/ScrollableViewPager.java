package com.ss.android.ugc.aweme.teen.homepage.ui.widget;

import X.C0XNL;
import X.C1069280dp5;
import X.C1313230kAY;
import X.InterfaceC1313240kAZ;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import dmt.viewpager.DmtRtlViewPager;
import java.util.ArrayList;

/* loaded from: classes22.dex */
public class ScrollableViewPager extends DmtRtlViewPager {
    public boolean V3;
    public boolean b4;
    public float k4;
    public boolean l4;
    public final C1313230kAY m4;

    public void setOnFlingEndListener(InterfaceC1313240kAZ interfaceC1313240kAZ) {
    }

    public boolean getBlockCanScroll() {
        return this.l4;
    }

    public boolean getEnablePaging() {
        return this.V3;
    }

    public int getItemCount() {
        PagerAdapter adapter = getAdapter();
        if (adapter == null) {
            return 0;
        }
        return adapter.getCount();
    }

    public void setBlockCanScroll(boolean z) {
        this.l4 = z;
    }

    public void setEnableDispatchTouchEventCheck(boolean z) {
        this.b4 = z;
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.V3 && this.b4) {
            if (motionEvent.getAction() == 0) {
                this.k4 = motionEvent.getX();
                motionEvent.getY();
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                LJJJJJ(motionEvent);
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.ho.ui.w.ScrollableViewPager", "dis2toe", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public final boolean LJJJJJ(MotionEvent motionEvent) {
        boolean z = true;
        if ((motionEvent.getAction() & 255) == 0) {
            this.k4 = motionEvent.getX();
            motionEvent.getY();
            return true;
        }
        float x = motionEvent.getX() - this.k4;
        motionEvent.getY();
        if (Math.abs(x) < 1.0E-6f) {
            return true;
        }
        if (C1069280dp5.LIZ(getContext())) {
            x = -x;
        }
        if (x > 0.0f) {
            if (getCurrentItem() > 0) {
                getClass();
            }
            return z;
        }
        if (getCurrentItem() < getItemCount() - 1) {
            getClass();
            return true;
        }
        z = false;
        if (x > 0.0f) {
            this.k4 = motionEvent.getX();
            return false;
        }
        return z;
    }

    @Override // dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zPush = SceneContextTracker.push(this, "onInterceptTouchEvent", "view");
        boolean zOnInterceptTouchEvent = false;
        if ((this.V3 && LJJJJJ(motionEvent)) || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.ui.w.ScrollableViewPager", "com_ss_android_ugc_aweme_teen_homepage_ui_widget_ScrollableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SceneContextTracker.pop(zPush);
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // dmt.viewpager.DmtRtlViewPager, dmt.viewpager.DmtViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        boolean zOnTouchEvent = false;
        if ((this.V3 && LJJJJJ(motionEvent)) || motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.ui.w.ScrollableViewPager", "com_ss_android_ugc_aweme_teen_homepage_ui_widget_ScrollableViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0kAY] */
    public ScrollableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.V3 = true;
        this.m4 = new Object(this) { // from class: X.0kAY
        };
        UnitUtils.dp2px(8.0d);
        setDefaultGutterSize(0);
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        try {
            super.addFocusables(arrayList, i, i2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.ui.w.ScrollableViewPager", "afoc1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            ExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean canScroll(View view, boolean z, int i, int i2, int i3) {
        if (!this.l4 && ViewUtils.LJI(view) && super.canScroll(view, z, i, i2, i3)) {
            return true;
        }
        return false;
    }
}

package com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.searchphotoaltasandconfig;

import X.C0XNL;
import X.C10765042u;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class SearchPhotosViewPager extends ViewPager {
    public boolean a;
    public int b;
    public C10765042u c;

    public final C10765042u getProgressManager() {
        return null;
    }

    public final void setProgressManager(C10765042u c10765042u) {
    }

    public final void setIsScroll(boolean z) {
        this.a = z;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.a) {
            return false;
        }
        return super.canScrollVertically(i);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent ev) {
        boolean zOnInterceptTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a) {
            zOnInterceptTouchEvent = false;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(ev);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.w.sea441.SearchPhotosViewPager", "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_searchphotoaltasandconfig_SearchPhotosViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int actionMasked = ev.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                Math.abs(((int) ev.getX()) - this.b);
            }
        } else {
            this.b = (int) ev.getX();
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(ev));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, ev, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.w.sea441.SearchPhotosViewPager", "com_ss_android_ugc_aweme_discover_mixfeed_ui_widget_searchphotoaltasandconfig_SearchPhotosViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchPhotosViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewConfiguration.get(context).getScaledTouchSlop();
    }
}

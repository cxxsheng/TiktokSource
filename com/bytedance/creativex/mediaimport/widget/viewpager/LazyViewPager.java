package com.bytedance.creativex.mediaimport.widget.viewpager;

import X.C0B8E;
import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes52.dex */
public class LazyViewPager extends ViewPager {
    public C0B8E<?> a;

    @Override // androidx.viewpager.widget.ViewPager
    public void setAdapter(PagerAdapter pagerAdapter) throws Resources.NotFoundException {
        C0B8E<?> c0b8e;
        super.setAdapter(pagerAdapter);
        if (pagerAdapter instanceof C0B8E) {
            c0b8e = (C0B8E) pagerAdapter;
        } else {
            c0b8e = null;
        }
        this.a = c0b8e;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.cre.med4.w.vie4.LazyViewPager", "com_bytedance_creativex_mediaimport_widget_viewpager_LazyViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LazyViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void LJII(float f, int i) {
        if (f >= 0.1f && this.a.a.get(i) != null) {
            this.a.startUpdate((ViewGroup) this);
            this.a.addLazyItem(this, i);
            this.a.finishUpdate((ViewGroup) this);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager
    public final void onPageScrolled(int i, float f, int i2) {
        if (this.a != null) {
            if (getCurrentItem() == i) {
                LJII(f, i + 1);
            } else if (getCurrentItem() > i) {
                LJII(1.0f - f, i);
            }
        }
        super.onPageScrolled(i, f, i2);
    }
}

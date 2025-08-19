package com.bytedance.locallife.aweme.groupon.container.impl;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import defpackage.v2;
import dmt.viewpager.DmtViewPager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class NearbyC2HorizontalViewPager extends DmtViewPager {
    public LazyFragmentPagerAdapter H3;
    public final float P3;

    @Override // dmt.viewpager.DmtViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        return false;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        return true;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final boolean LJI() {
        if (this.H3 != null) {
            return false;
        }
        return this.I;
    }

    @Override // dmt.viewpager.DmtViewPager
    public void setAdapter(PagerAdapter pagerAdapter) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        super.setAdapter(pagerAdapter);
        if (pagerAdapter instanceof LazyFragmentPagerAdapter) {
            this.H3 = (LazyFragmentPagerAdapter) pagerAdapter;
        }
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zPush = SceneContextTracker.push(this, "onInterceptTouchEvent", "view");
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(false, motionEvent, this);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.nea93", "com_bytedance_locallife_aweme_groupon_container_impl_NearbyC2HorizontalViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            SceneContextTracker.pop(zPush);
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // dmt.viewpager.DmtViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.con.im.nea93", "com_bytedance_locallife_aweme_groupon_container_impl_NearbyC2HorizontalViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2HorizontalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.P3 = 0.1f;
    }

    @Override // dmt.viewpager.DmtViewPager
    public final void LJJII(float f, int i, int i2, int i3) {
        LazyFragmentPagerAdapter lazyFragmentPagerAdapter = this.H3;
        if (lazyFragmentPagerAdapter != null) {
            if (getCurrentItem() == i) {
                int i4 = i + 1;
                if (f >= this.P3 && lazyFragmentPagerAdapter.isLazyItem(i4)) {
                    lazyFragmentPagerAdapter.startUpdate((ViewGroup) this);
                    lazyFragmentPagerAdapter.addLazyItem((ViewGroup) this, i4);
                    lazyFragmentPagerAdapter.finishUpdate((ViewGroup) this);
                }
            } else if (getCurrentItem() > i && 1 - f >= this.P3 && lazyFragmentPagerAdapter.isLazyItem(i)) {
                lazyFragmentPagerAdapter.startUpdate((ViewGroup) this);
                lazyFragmentPagerAdapter.addLazyItem((ViewGroup) this, i);
                lazyFragmentPagerAdapter.finishUpdate((ViewGroup) this);
            }
        }
        super.LJJII(f, i, i2, i3);
    }
}

package com.ss.android.ugc.aweme.feedliveshare.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ISlidesPhotosViewPagerInterceptor;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedHorizontalViewPager extends ViewPager {
    public int a;
    public ScrollInterceptor b;
    public ISlidesPhotosViewPagerInterceptor c;

    public final int getScrollState() {
        return this.a;
    }

    public final ISlidesPhotosViewPagerInterceptor getSlidesPhotosViewPagerInterceptor() {
        return this.c;
    }

    public final void setISlidesPhotosViewPagerInterceptor(ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor) {
        this.c = iSlidesPhotosViewPagerInterceptor;
    }

    public final void setScrollInterceptor(ScrollInterceptor scrollInterceptor) {
        this.b = scrollInterceptor;
    }

    public final void setSlidesPhotosViewPagerInterceptor(ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor) {
        this.c = iSlidesPhotosViewPagerInterceptor;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor;
        if (i > 0) {
            ISlidesPhotosViewPagerInterceptor iSlidesPhotosViewPagerInterceptor2 = this.c;
            if (iSlidesPhotosViewPagerInterceptor2 != null && iSlidesPhotosViewPagerInterceptor2.interceptInLastPage()) {
                return false;
            }
        } else if (i < 0 && (iSlidesPhotosViewPagerInterceptor = this.c) != null && iSlidesPhotosViewPagerInterceptor.interceptInFirstPage()) {
            return false;
        }
        return super.canScrollHorizontally(i);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.v.FeedHorizontalViewPager", "com_ss_android_ugc_aweme_feedliveshare_view_FeedHorizontalViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.v.FeedHorizontalViewPager", "com_ss_android_ugc_aweme_feedliveshare_view_FeedHorizontalViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedHorizontalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0tRg
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.a = i;
            }
        });
    }
}

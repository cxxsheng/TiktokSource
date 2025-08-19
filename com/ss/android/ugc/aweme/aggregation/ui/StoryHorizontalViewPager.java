package com.ss.android.ugc.aweme.aggregation.ui;

import X.AbstractC1659010tAG;
import X.C0XNL;
import X.C1655610t4m;
import X.InterfaceC1655640t4p;
import X.InterfaceC1661110tDe;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Scroller;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.feed.api.ui.ScrollInterceptor;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class StoryHorizontalViewPager extends AbstractC1659010tAG implements InterfaceC1655640t4p {
    public int C2;
    public boolean G2;
    public boolean H2;
    public InterfaceC1661110tDe P2;
    public ScrollInterceptor T2;
    public boolean V1;
    public boolean b2;
    public float g2;
    public float p2;
    public float u2;
    public float v2;
    public int x2;
    public int y2;

    public final int getActivePointerId() {
        return this.C2;
    }

    public final boolean getMInterceptSlideLeft() {
        return this.H2;
    }

    public final boolean getMInterceptSlideRight() {
        return this.G2;
    }

    public final boolean getMIsDisableScroll() {
        return this.V1;
    }

    public final float getMLastX() {
        return this.u2;
    }

    public final float getMLastY() {
        return this.v2;
    }

    public final ScrollInterceptor getMScrollInterceptor() {
        return this.T2;
    }

    public final int getMScrollState() {
        return this.x2;
    }

    public final float getMStartDragX() {
        return this.g2;
    }

    public final float getMStartDragY() {
        return this.p2;
    }

    public final int getMTouchSlop() {
        return this.y2;
    }

    public final InterfaceC1661110tDe getScrollListener() {
        return this.P2;
    }

    public final int getScrollState() {
        return this.x2;
    }

    public final void setActivePointerId(int i) {
        this.C2 = i;
    }

    @Override // X.InterfaceC1655640t4p
    public void setAdapterM(PagerAdapter pagerAdapter) {
        setAdapter(pagerAdapter);
    }

    public final void setDisableOutScroll(boolean z) {
        this.b2 = z;
    }

    @Override // X.AbstractC1659010tAG
    public void setDisableScroll(boolean z) {
        this.V1 = z;
    }

    @Override // X.InterfaceC1655640t4p
    public void setDisableScrollM(boolean z) {
        setDisableScroll(z);
    }

    public final void setMInterceptSlideLeft(boolean z) {
        this.H2 = z;
    }

    public final void setMInterceptSlideRight(boolean z) {
        this.G2 = z;
    }

    public final void setMIsDisableScroll(boolean z) {
        this.V1 = z;
    }

    public final void setMLastX(float f) {
        this.u2 = f;
    }

    public final void setMLastY(float f) {
        this.v2 = f;
    }

    public final void setMScrollInterceptor(ScrollInterceptor scrollInterceptor) {
        this.T2 = scrollInterceptor;
    }

    public final void setMScrollState(int i) {
        this.x2 = i;
    }

    public final void setMStartDragX(float f) {
        this.g2 = f;
    }

    public final void setMStartDragY(float f) {
        this.p2 = f;
    }

    public final void setMTouchSlop(int i) {
        this.y2 = i;
    }

    @Override // X.AbstractC1659010tAG
    public void setScrollInterceptor(ScrollInterceptor scrollInterceptor) {
        this.T2 = scrollInterceptor;
    }

    public final void setScrollListener(InterfaceC1661110tDe interfaceC1661110tDe) {
        this.P2 = interfaceC1661110tDe;
    }

    @Override // X.InterfaceC1655640t4p
    public void setScrollerM(Scroller scroller) {
        setScroller(scroller);
    }

    @Override // X.InterfaceC1655640t4p
    public final void LJFF(C1655610t4m listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJII(listener);
    }

    @Override // com.bytedance.android.horizon.view.HandyViewPager
    public void setOffscreenPageLimit(int i) throws Resources.NotFoundException {
        if (i != getOffscreenPageLimit() && i == 0) {
            setOffscreenPageLimitNoPopulate(i);
        } else {
            super.setOffscreenPageLimit(i);
        }
    }

    @Override // com.bytedance.android.horizon.view.HandyViewPager, android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.V1) {
            return false;
        }
        if (this.b2) {
            return true;
        }
        return super.canScrollHorizontally(i);
    }

    public final boolean LJJIJIIJIL(MotionEvent motionEvent) {
        int count;
        ScrollInterceptor scrollInterceptor;
        ScrollInterceptor scrollInterceptor2;
        if (motionEvent == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (getCurrentItem() == 0 && x - this.g2 > 20.0f && Math.abs(x - this.u2) >= Math.abs(y - this.v2) && x >= this.u2 && (scrollInterceptor2 = this.T2) != null && scrollInterceptor2.interceptSlideRight()) {
            this.G2 = true;
            this.H2 = false;
            return true;
        }
        int currentItem = getCurrentItem();
        PagerAdapter adapter = getAdapter();
        if (adapter != null) {
            count = adapter.getCount();
        } else {
            count = 0;
        }
        if (currentItem == count - 1 && this.g2 - x > 20.0f && Math.abs(x - this.u2) >= Math.abs(y - this.v2) && x <= this.u2 && (scrollInterceptor = this.T2) != null && scrollInterceptor.interceptSlideLeft()) {
            this.H2 = true;
            this.G2 = false;
            return true;
        }
        this.H2 = false;
        this.G2 = false;
        return false;
    }

    @Override // X.AbstractC1659010tAG, com.bytedance.android.horizon.view.HandyViewPager, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTouchEvent ");
        Integer numValueOf2 = null;
        if (motionEvent != null) {
            numValueOf2 = Integer.valueOf(motionEvent.getAction());
        }
        sb.append(numValueOf2);
        StringBuilderCache.release(sb);
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 2) {
            LJJIJIIJIL(motionEvent);
            this.u2 = motionEvent.getX();
            this.v2 = motionEvent.getY();
        }
        if (this.G2 && motionEvent != null && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            ScrollInterceptor scrollInterceptor = this.T2;
            if (scrollInterceptor != null) {
                scrollInterceptor.onInterceptSlideRight();
            }
            this.G2 = false;
        }
        if (this.H2 && motionEvent != null) {
            if (motionEvent.getAction() == 1) {
                ScrollInterceptor scrollInterceptor2 = this.T2;
                if (scrollInterceptor2 != null) {
                    scrollInterceptor2.onInterceptSlideLeft();
                }
                this.H2 = false;
            } else if (motionEvent.getAction() == 3) {
                this.H2 = false;
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ag.ui.StoryHorizontalViewPager", "com_ss_android_ugc_aweme_aggregation_ui_StoryHorizontalViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ff  */
    @Override // com.bytedance.android.horizon.view.HandyViewPager, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.ui.StoryHorizontalViewPager.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.InterfaceC1655640t4p
    public final void LIZ(int i, boolean z) {
        LJJIIJZLJL(i, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryHorizontalViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.y2 = -1;
        this.C2 = -1;
        LJII(new ViewPager.OnPageChangeListener() { // from class: X.0tDc
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.setMScrollState(i);
            }
        });
    }
}

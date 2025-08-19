package com.ss.android.ugc.aweme.poi.player.ui.indicator;

import X.AbstractC796070V4o;
import X.C0XNL;
import X.C1HN2;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsPagerIndicatorAdapter;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsRecyclerPagerIndicator;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.base.PageSwipeDirection;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PoiRecyclerPagerIndicator extends AbsRecyclerPagerIndicator {
    /* JADX WARN: Type inference failed for: r0v0, types: [X.1HN2] */
    @Override // com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsRecyclerPagerIndicator
    public final C1HN2 LIZIZ() {
        return new AbstractC796070V4o() { // from class: X.1HN2
            @Override // X.AbstractC796070V4o
            public final void LIZ(int i) {
                int currentItem;
                if (i == 0 && this.LIZLLL.getIndicatorCenterAlign()) {
                    C1HN3 mPager = this.LIZLLL.getMPager();
                    if (mPager != null) {
                        currentItem = mPager.getCurrentItem();
                    } else {
                        currentItem = 0;
                    }
                    this.LIZLLL.LJFF(currentItem);
                }
            }

            @Override // X.AbstractC796070V4o
            public final void LIZJ(float f, int i, int i2, int i3) {
                float indicatorSize = this.LIZLLL.getIndicatorSize() + ((this.LIZLLL.getIndicatorSelectedSize() - this.LIZLLL.getIndicatorSize()) * (1 - f));
                float indicatorSize2 = this.LIZLLL.getIndicatorSize() + ((this.LIZLLL.getIndicatorSelectedSize() - this.LIZLLL.getIndicatorSize()) * f);
                AbsPagerIndicatorAdapter mAdapter = this.LIZLLL.getMAdapter();
                Intrinsics.checkNotNull(mAdapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.poi.player.ui.indicator.PoiRecyclerIndicatorAdapter");
                if (i >= 0 && i < ((ArrayList) mAdapter.e).size()) {
                    mAdapter.f = i;
                    mAdapter.g = indicatorSize;
                }
                if (i2 >= 0 && i2 < ((ArrayList) mAdapter.e).size()) {
                    mAdapter.h = i2;
                    mAdapter.i = indicatorSize2;
                }
                mAdapter.notifyDataSetChanged();
                if (i3 == PageSwipeDirection.PAGE_SWIPE_DIRECTION_IDLE.getDirection()) {
                    return;
                }
                int iCeil = (int) Math.ceil((this.LIZLLL.getIndicatorSelectedSize() - this.LIZLLL.getIndicatorSpacing()) * (f - i3));
                int i4 = iCeil - this.LIZJ;
                if (this.LIZLLL.getIndicatorOrientation() == 0) {
                    this.LIZLLL.getMRecyclerView().scrollBy(i4, 0);
                } else {
                    this.LIZLLL.getMRecyclerView().scrollBy(0, i4);
                }
                this.LIZJ = iCeil;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsRecyclerPagerIndicator
    public final PoiRecyclerIndicatorAdapter LIZJ() {
        return new PoiRecyclerIndicatorAdapter(getIndicatorOrientation(), getIndicatorVisibleCount(), getIndicatorEdgeAlphaCount(), getIndicatorEdgeAlpha());
    }

    @Override // com.ss.android.ugc.aweme.poi.player.ui.indicator.base.AbsRecyclerPagerIndicator, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.ui.ind1.PoiRecyclerPagerIndicator", "com_ss_android_ugc_aweme_poi_player_ui_indicator_PoiRecyclerPagerIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiRecyclerPagerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

package com.ss.android.ugc.aweme.ml.video.channel.pad.v2.view;

import X.C0XNL;
import X.C1147620frR;
import X.C140Z;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TouchMaskView extends FrameLayout {
    public VerticalViewPager a;
    public float b;
    public float c;

    private final void getViewPager() {
        VerticalViewPager viewPager;
        BaseListFragmentPanel baseListFragmentPanelHV;
        C140Z c140zLIZ = C1147620frR.LIZ(getContext());
        if (c140zLIZ != null && (baseListFragmentPanelHV = c140zLIZ.HV()) != null) {
            viewPager = baseListFragmentPanelHV.getViewPager();
        } else {
            viewPager = null;
        }
        this.a = viewPager;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        Integer numValueOf;
        BaseListFragmentPanel baseListFragmentPanelHV;
        LoadMoreFrameLayout loadMoreLayout;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.c = motionEvent.getY();
                getViewPager();
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    float y = motionEvent.getY() - this.c;
                    this.c = motionEvent.getY();
                    if (y != 0.0f || this.b != 0.0f) {
                        VerticalViewPager verticalViewPager = this.a;
                        if (verticalViewPager != null && !verticalViewPager.v1) {
                            verticalViewPager.LIZLLL();
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        VerticalViewPager verticalViewPager2 = this.a;
                        if (verticalViewPager2 != null && verticalViewPager2.canScrollVertically(1)) {
                            VerticalViewPager verticalViewPager3 = this.a;
                            if (verticalViewPager3 != null) {
                                verticalViewPager3.LIZIZ(y);
                            }
                        } else {
                            C140Z c140zLIZ = C1147620frR.LIZ(getContext());
                            if (c140zLIZ != null && (baseListFragmentPanelHV = c140zLIZ.HV()) != null && (loadMoreLayout = baseListFragmentPanelHV.getLoadMoreLayout()) != null) {
                                loadMoreLayout.LJFF();
                            }
                        }
                        this.b += y;
                    }
                } else if (numValueOf.intValue() == 3) {
                    VerticalViewPager verticalViewPager4 = this.a;
                    if (verticalViewPager4 != null && verticalViewPager4.v1) {
                        verticalViewPager4.LJ();
                    }
                    this.b = 0.0f;
                    this.a = null;
                } else if (numValueOf.intValue() == 1) {
                    VerticalViewPager verticalViewPager5 = this.a;
                    if (verticalViewPager5 != null && verticalViewPager5.v1) {
                        verticalViewPager5.LJ();
                    } else {
                        performClick();
                    }
                    this.b = 0.0f;
                    this.a = null;
                }
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.pad1.v2.v.TouchMaskView", "com_ss_android_ugc_aweme_ml_video_channel_pad_v2_view_TouchMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}

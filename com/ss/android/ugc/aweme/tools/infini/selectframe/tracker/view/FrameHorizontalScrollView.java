package com.ss.android.ugc.aweme.tools.infini.selectframe.tracker.view;

import X.C0LYM;
import X.C0LYN;
import X.C0MC0;
import X.C0MC1;
import X.C0XNL;
import X.C560230LrO;
import X.C769180Tzd;
import X.C769210Tzg;
import X.InterfaceC769200Tzf;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public final class FrameHorizontalScrollView extends HorizontalScrollView implements C0LYN {
    public final Function0<Unit> a;
    public C769210Tzg b;
    public VideoFrameCache c;
    public int d;
    public C0MC1 e;
    public final C769180Tzd f;
    public final C0LYM g;
    public boolean h;
    public boolean i;
    public int j;
    public final ViewGroup k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final C560230LrO f13457m;

    @Override // X.C0LYN
    public final C560230LrO LIZ() {
        return this.f13457m;
    }

    public final C0MC1 getFrameScrollListener() {
        return this.e;
    }

    public final long getCurTimePosition() {
        if (this.b != null) {
            return (long) Math.floor(getScrollX() / r0.getPxPerMs());
        }
        return 0L;
    }

    public final void setFrameScrollListener(C0MC1 c0mc1) {
        this.e = c0mc1;
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.h = false;
                TimonTransmit.android_view_View_removeCallbacks(this, new C0MC0(this.a));
                TimonTransmit.android_view_View_postDelayed(this, new C0MC0(this.a), this.l * 2);
            }
        } else {
            this.h = true;
            this.i = true;
            TimonTransmit.android_view_View_removeCallbacks(this, new C0MC0(this.a));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.selectframe.tra8.v.FrameHorizontalScrollView", "com_ss_android_ugc_aweme_tools_infini_selectframe_tracker_view_FrameHorizontalScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Tzd] */
    public FrameHorizontalScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ALambdaS844S0100000_13(this, 710);
        int screenWidth = UIUtils.getScreenWidth(context) / 2;
        final ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13(this, 709);
        this.f = new InterfaceC769200Tzf(aLambdaS844S0100000_13) { // from class: X.0Tzd
            public final Function0<VideoFrameCache> LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS844S0100000_13, "videoFrameCache");
                this.LIZ = aLambdaS844S0100000_13;
            }

            @Override // X.InterfaceC769200Tzf
            public final Bitmap LIZ(C769190Tze segmentData, int i) {
                Intrinsics.checkNotNullParameter(segmentData, "segmentData");
                VideoFrameCache videoFrameCacheInvoke = this.LIZ.invoke();
                if (videoFrameCacheInvoke != null) {
                    return videoFrameCacheInvoke.LJFF(i, segmentData.LJFF, segmentData.LIZLLL);
                }
                return null;
            }
        };
        this.g = new C0LYM(this, new ALambdaS897S0100000_13(this, 655));
        FrameLayout frameLayout = new FrameLayout(context);
        this.k = frameLayout;
        this.l = ValueAnimator.getFrameDelay();
        this.f13457m = new C560230LrO(this, context);
        setHorizontalScrollBarEnabled(false);
        addView(frameLayout, 0, new FrameLayout.LayoutParams(-2, -1));
        frameLayout.setPadding(screenWidth, 0, screenWidth, 0);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        int i5;
        int frameWidth;
        super.onScrollChanged(i, i2, i3, i4);
        if (this.b != null) {
            int iAbs = Math.abs(getScrollX() - this.d);
            C769210Tzg c769210Tzg = this.b;
            if (c769210Tzg != null) {
                frameWidth = c769210Tzg.getFrameWidth();
            } else {
                frameWidth = 0;
            }
            if (iAbs >= frameWidth * 5) {
                VideoFrameCache videoFrameCache = this.c;
                if (videoFrameCache != null) {
                    videoFrameCache.LJI(false, RefreshFrom.UNKNOWN);
                }
                this.d = getScrollX();
            }
        }
        C769210Tzg c769210Tzg2 = this.b;
        if (c769210Tzg2 != null) {
            c769210Tzg2.postInvalidate();
        }
        if (this.h) {
            i5 = 1;
        } else {
            i5 = 2;
        }
        if (this.j != i5) {
            this.j = i5;
            C0MC1 c0mc1 = this.e;
            if (c0mc1 != null) {
                c0mc1.LIZIZ();
            }
        }
        C0MC1 c0mc12 = this.e;
        if (c0mc12 != null) {
            getScrollX();
            c0mc12.LIZ(this.i);
        }
        if (!this.h) {
            TimonTransmit.android_view_View_removeCallbacks(this, new C0MC0(this.a));
            TimonTransmit.android_view_View_postDelayed(this, new C0MC0(this.a), this.l * 2);
        }
    }
}

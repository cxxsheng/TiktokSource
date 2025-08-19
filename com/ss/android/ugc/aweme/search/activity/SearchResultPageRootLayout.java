package com.ss.android.ugc.aweme.search.activity;

import X.C0XNL;
import X.C2380391I0c;
import X.C2380421I0f;
import X.C2380511I0o;
import X.InterfaceC1192860h2P;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.layout.DrawChildOptFrameLayout;
import com.ss.android.ugc.aweme.search.monitor.TraceType;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchResultPageRootLayout extends DrawChildOptFrameLayout implements InterfaceC1192860h2P {
    public long a;
    public long b;
    public long c;
    public long d;
    public C2380391I0c e;

    @Override // X.InterfaceC1192860h2P
    public long getLayoutCost() {
        return this.d;
    }

    @Override // X.InterfaceC1192860h2P
    public long getMeasureCost() {
        return this.c;
    }

    @Override // X.InterfaceC1192860h2P
    public long getMeasureStartCurTimeMillis() {
        return this.a;
    }

    public long getMeasureStartTime() {
        return this.b;
    }

    public final C2380391I0c getTraceCollector() {
        return this.e;
    }

    public void setLayoutCost(long j) {
        this.d = j;
    }

    public void setMeasureCost(long j) {
        this.c = j;
    }

    public void setMeasureStartCurTimeMillis(long j) {
        this.a = j;
    }

    public void setMeasureStartTime(long j) {
        this.b = j;
    }

    public final void setTraceCollector(C2380391I0c c2380391I0c) {
        this.e = c2380391I0c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultPageRootLayout(Context context) {
        super(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.search.layout.DrawChildOptFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.act.SearchResultPageRootLayout", "com_ss_android_ugc_aweme_search_activity_SearchResultPageRootLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchResultPageRootLayout(Context context, AttributeSet attr) {
        super(context, attr, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        C2380391I0c c2380391I0c;
        long jUptimeMillis = SystemClock.uptimeMillis();
        setMeasureStartTime(jUptimeMillis);
        setMeasureStartCurTimeMillis(System.currentTimeMillis());
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onMeasure(i, i2);
        setMeasureCost(System.currentTimeMillis() - jCurrentTimeMillis);
        C2380391I0c c2380391I0c2 = this.e;
        if (c2380391I0c2 != null && c2380391I0c2.a != null) {
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            if (jUptimeMillis2 > 5 && (c2380391I0c = this.e) != null) {
                c2380391I0c.Yk1(new C2380511I0o(new C2380421I0f(jUptimeMillis2, jUptimeMillis), TraceType.PAGE_MEASURE_LAYOUT));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C2380391I0c c2380391I0c;
        long jUptimeMillis = SystemClock.uptimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onLayout(z, i, i2, i3, i4);
        setLayoutCost(System.currentTimeMillis() - jCurrentTimeMillis);
        C2380391I0c c2380391I0c2 = this.e;
        if (c2380391I0c2 != null && c2380391I0c2.a != null) {
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            if (jUptimeMillis2 > 5 && (c2380391I0c = this.e) != null) {
                c2380391I0c.Yk1(new C2380511I0o(new C2380421I0f(jUptimeMillis2, jUptimeMillis), TraceType.PAGE_MEASURE_LAYOUT));
            }
        }
    }
}

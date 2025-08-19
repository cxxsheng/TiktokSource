package com.bytedance.android.shopping.feed.photofindsimilar.view.bottomview;

import X.C0DLH;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.customview.widget.ViewDragHelper;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.photofindsimilar.enums.SearchAppBarState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BottomViewRootView extends FrameLayout {
    public C0DLH a;
    public ViewDragHelper b;
    public final int c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public String j;
    public float k;
    public float l;

    private final boolean getImageTypeNormal() {
        int i = this.h;
        if (i == 1 || i == 3) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void computeScroll() {
        ViewDragHelper viewDragHelper = this.b;
        if (viewDragHelper != null && viewDragHelper.continueSettling(true)) {
            postInvalidateOnAnimation();
        }
    }

    public final void LIZIZ() {
        if (this.d) {
            return;
        }
        ECLogService.INSTANCE.tag("BottomViewRootView").d("exit");
        this.d = true;
        this.b = null;
        C0DLH c0dlh = this.a;
        if (c0dlh != null) {
            c0dlh.onExit();
        }
    }

    public final boolean LIZ() {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BottomViewRootView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchCanScrollTop = ");
        sb.append(this.i);
        sb.append(" slideRawY = ");
        sb.append(this.l);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (!getImageTypeNormal()) {
            float f = this.l;
            if (f < 0.0f && Math.abs(f) >= this.c && !this.i && Intrinsics.areEqual(this.j, SearchAppBarState.EXPANDED.getState())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void setInnerLandingImageSearch(int i) {
        this.h = i;
    }

    public void setViewDisappearDistance(int i) {
        this.g = i;
    }

    public void setDisallowInterceptTouchEventParentView(ViewGroup... viewGroups) {
        Intrinsics.checkNotNullParameter(viewGroups, "viewGroups");
    }

    public void setOnDragListener(C0DLH dragListener) {
        Intrinsics.checkNotNullParameter(dragListener, "dragListener");
        this.a = dragListener;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        boolean zOnTouchEvent;
        Intrinsics.checkNotNullParameter(event, "event");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BottomViewRootView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTouchEvent ev = ");
        sb.append(event.getAction());
        eCLoggerTag.d(StringBuilderCache.release(sb));
        event.getAction();
        if (getImageTypeNormal()) {
            if (this.f == 0) {
                ViewDragHelper viewDragHelper = this.b;
                if (viewDragHelper != null) {
                    viewDragHelper.processTouchEvent(event);
                }
                zOnTouchEvent = true;
            }
            zOnTouchEvent = super.onTouchEvent(event);
        } else {
            if (LIZ()) {
                ViewDragHelper viewDragHelper2 = this.b;
                if (viewDragHelper2 != null) {
                    viewDragHelper2.processTouchEvent(event);
                }
                zOnTouchEvent = true;
            }
            zOnTouchEvent = super.onTouchEvent(event);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, event, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.pho7.v.bot16.BottomViewRootView", "com_bytedance_android_shopping_feed_photofindsimilar_view_bottomview_BottomViewRootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.android.ec.sdk.log.ECLogService r1 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = "BottomViewRootView"
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r2 = r1.tag(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onInterceptTouchEvent ev = "
            r1.append(r0)
            int r0 = r7.getAction()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.d(r0)
            int r0 = r7.getAction()
            r2 = r0 & 255(0xff, float:3.57E-43)
            if (r2 == 0) goto L6d
            r0 = 2
            if (r2 != r0) goto L38
            float r1 = r6.k
            float r0 = r7.getRawY()
            float r1 = r1 - r0
            r6.l = r1
        L38:
            boolean r0 = r6.getImageTypeNormal()
            if (r0 == 0) goto L55
            int r0 = r6.f
            if (r0 != 0) goto L68
            androidx.customview.widget.ViewDragHelper r0 = r6.b
            if (r0 == 0) goto L66
            boolean r0 = r0.shouldInterceptTouchEvent(r7)
        L4a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L96
            boolean r5 = r0.booleanValue()
            goto L77
        L55:
            boolean r0 = r6.LIZ()
            if (r0 != 0) goto L5d
            if (r2 != 0) goto L68
        L5d:
            androidx.customview.widget.ViewDragHelper r0 = r6.b
            if (r0 == 0) goto L66
            boolean r0 = r0.shouldInterceptTouchEvent(r7)
            goto L4a
        L66:
            r0 = 0
            goto L4a
        L68:
            boolean r0 = super.onInterceptTouchEvent(r7)
            goto L4a
        L6d:
            float r0 = r7.getRawY()
            r6.k = r0
            r0 = 0
            r6.l = r0
            goto L38
        L77:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L89
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L95
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L89
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L95
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L89
            return r5
        L89:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.f.pho7.v.bot16.BottomViewRootView"
            java.lang.String r0 = "com_bytedance_android_shopping_feed_photofindsimilar_view_bottomview_BottomViewRootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L95:
            return r5
        L96:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.photofindsimilar.view.bottomview.BottomViewRootView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomViewRootView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
        this.j = SearchAppBarState.EXPANDED.getState();
    }

    public final void LIZJ(int i, boolean z) {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("BottomViewRootView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSearchPanelScroll canScrollTop = ");
        sb.append(z);
        sb.append(" searchPanelDy = ");
        sb.append(i);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        this.i = z;
    }
}

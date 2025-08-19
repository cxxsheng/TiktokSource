package com.ss.android.ugc.aweme.discover.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NestedWebScrollView extends NestedScrollView {
    public float a;
    public WebView b;
    public boolean c;
    public final int d;

    private final int getReactRootViewOrWebViewMeasureHeight() {
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        while (true) {
            if (linkedList.isEmpty()) {
                return 0;
            }
            Object objPoll = linkedList.poll();
            Intrinsics.checkNotNullExpressionValue(objPoll, "poll(...)");
            ViewGroup viewGroup = (ViewGroup) objPoll;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                    if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof WebView) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() == R.id.alf) {
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() == R.id.vgf) {
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                        }
                        linkedList.offer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                }
            }
        }
    }

    public final void setTop(boolean z) {
        this.c = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedWebScrollView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    public final WebView LJ(ViewGroup viewGroup) {
        WebView webViewLJ;
        WebView webView = this.b;
        if (webView != null) {
            return webView;
        }
        int childCount = viewGroup.getChildCount();
        if (childCount >= 0) {
            int i = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof WebView) {
                    return (WebView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (webViewLJ = LJ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                    return webViewLJ;
                }
                if (i != childCount) {
                    i++;
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.nes4", "com_ss_android_ugc_aweme_discover_ui_NestedWebScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        int childCount;
        WebView webViewLJ;
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.b == null && (childCount = getChildCount()) >= 0) {
            int i = 0;
            while (true) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof WebView) {
                    this.b = (WebView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                    break;
                }
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (webViewLJ = LJ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                    this.b = webViewLJ;
                    break;
                }
                if (i != childCount) {
                    i++;
                }
            }
        }
        try {
            return super.dispatchTouchEvent(ev);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.nes4", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            java.lang.String r4 = "c.s.a.u.aw.d.ui.nes4"
            java.lang.String r3 = "1"
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5 = 0
            boolean r7 = super.onInterceptTouchEvent(r9)     // Catch: java.lang.Exception -> L11
            goto L18
        L11:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_discover_ui_NestedWebScrollView__onInterceptTouchEvent$___twin___"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
            r7 = 0
        L18:
            int r1 = r9.getAction()
            if (r1 == 0) goto L60
            r6 = 0
            r0 = 1
            if (r1 == r0) goto L5d
            r0 = 2
            if (r1 == r0) goto L33
            r0 = 3
            if (r1 == r0) goto L5d
        L28:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            if (r0 == 0) goto L85
            boolean r5 = r0.booleanValue()
            goto L67
        L33:
            float r1 = r8.a
            float r0 = r9.getRawY()
            float r1 = r1 - r0
            float r1 = java.lang.Math.abs(r1)
            int r0 = r8.d
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 >= 0) goto L47
            r5 = r7
            goto L28
        L47:
            float r1 = r8.a
            float r0 = r9.getRawY()
            float r1 = r1 - r0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 <= 0) goto L55
            r8.c = r5
            goto L28
        L55:
            boolean r0 = r8.c
            r0 = r0 ^ 1
            if (r0 != 0) goto L28
            r5 = 1
            goto L28
        L5d:
            r8.a = r6
            goto L28
        L60:
            float r0 = r9.getRawY()
            r8.a = r0
            goto L28
        L67:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L7e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L84
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L7e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L7e
            if (r0 == 0) goto L84
            java.lang.String r0 = "This.get()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)     // Catch: java.lang.Exception -> L7e
            defpackage.v2.LIZIZ(r5, r9, r8)     // Catch: java.lang.Exception -> L7e
            return r5
        L7e:
            r1 = move-exception
            java.lang.String r0 = "com_ss_android_ugc_aweme_discover_ui_NestedWebScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r0, r2, r3)
        L84:
            return r5
        L85:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.NestedWebScrollView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedWebScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.d = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i2) != 0 && getChildCount() > 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
            int measuredHeight = getMeasuredHeight();
            int reactRootViewOrWebViewMeasureHeight = getReactRootViewOrWebViewMeasureHeight();
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() < measuredHeight) {
                if (reactRootViewOrWebViewMeasureHeight == 0 || viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() < reactRootViewOrWebViewMeasureHeight) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight(), ((FrameLayout.LayoutParams) layoutParams).width), View.MeasureSpec.makeMeasureSpec((measuredHeight - getPaddingTop()) - getPaddingBottom(), 1073741824));
                }
            }
        }
    }
}

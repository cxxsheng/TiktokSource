package com.ss.android.ugc.aweme.ml.video.channel.banner;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.DuxBanner;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BannerNestScrollHost extends FixedRatioFrameLayout {
    public final int g;
    public float h;
    public float i;

    private final View getChildBannerView() {
        DuxBanner duxBanner;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, 0);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof DuxBanner) || (duxBanner = (DuxBanner) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) == null) {
            return null;
        }
        return duxBanner.getViewPager2();
    }

    @Override // com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.ban.BannerNestScrollHost", "com_ss_android_ugc_aweme_ml_video_channel_banner_BannerNestScrollHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r11) {
        /*
            r10 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            kotlin.Lazy r4 = com.ss.android.ugc.aweme.ml.video.channel.experiment.MLBannerScrollFix.LIZ
            java.lang.Object r0 = r4.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r1 = r0.floatValue()
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L26
            int r1 = r11.getAction()
            r3 = 1
            if (r1 == 0) goto La3
            r2 = 0
            if (r1 == r3) goto L9b
            r0 = 2
            if (r1 == r0) goto L36
            r0 = 3
            if (r1 == r0) goto L9b
        L26:
            boolean r0 = super.onInterceptTouchEvent(r11)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto Ld7
            boolean r5 = r0.booleanValue()
            goto Lb8
        L36:
            float r9 = r11.getX()
            float r0 = r10.h
            float r9 = r9 - r0
            float r8 = r11.getY()
            float r0 = r10.i
            float r8 = r8 - r0
            float r0 = r8 / r9
            float r1 = java.lang.Math.abs(r0)
            java.lang.Object r0 = r4.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            double r4 = (double) r1
            double r0 = (double) r0
            double r0 = java.lang.Math.toRadians(r0)
            double r6 = java.lang.Math.tan(r0)
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 > 0) goto L63
            r3 = 0
        L63:
            float r1 = java.lang.Math.abs(r9)
            int r0 = r10.g
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L79
            float r1 = java.lang.Math.abs(r8)
            int r0 = r10.g
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L26
        L79:
            if (r3 == 0) goto L83
            android.view.ViewParent r0 = r10.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L26
        L83:
            float r0 = java.lang.Math.signum(r9)
            int r0 = (int) r0
            int r1 = -r0
            android.view.View r0 = r10.getChildBannerView()
            if (r0 == 0) goto L93
            boolean r2 = r0.canScrollHorizontally(r1)
        L93:
            android.view.ViewParent r0 = r10.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L26
        L9b:
            android.view.ViewParent r0 = r10.getParent()
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L26
        La3:
            float r0 = r11.getX()
            r10.h = r0
            float r0 = r11.getY()
            r10.i = r0
            android.view.ViewParent r0 = r10.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            goto L26
        Lb8:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lca
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lca
            if (r0 == 0) goto Ld6
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lca
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lca
            if (r0 == 0) goto Ld6
            defpackage.v2.LIZIZ(r5, r11, r10)     // Catch: java.lang.Exception -> Lca
            return r5
        Lca:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ml.vi.cha1.ban.BannerNestScrollHost"
            java.lang.String r0 = "com_ss_android_ugc_aweme_ml_video_channel_banner_BannerNestScrollHost_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Ld6:
            return r5
        Ld7:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.banner.BannerNestScrollHost.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerNestScrollHost(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = ViewConfiguration.get(context).getScaledTouchSlop();
    }
}

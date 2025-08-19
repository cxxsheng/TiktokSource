package com.ss.android.ugc.aweme.base.ui;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class BulletContainerViewOfCanClick extends BulletContainerView {
    public boolean a;

    public BulletContainerViewOfCanClick() {
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletContainerViewOfCanClick(Context context) {
        this(context, null, 6);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BulletContainerViewOfCanClick(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BulletContainerView, com.bytedance.ies.bullet.ui.common.BulletCardView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.BulletContainerViewOfCanClick", "com_ss_android_ugc_aweme_base_ui_BulletContainerViewOfCanClick_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L25
            float r0 = r8.getRawX()
            java.lang.Float r4 = java.lang.Float.valueOf(r0)
            float r0 = r8.getRawY()
            java.lang.Float r3 = java.lang.Float.valueOf(r0)
            int r0 = r8.getAction()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r6 = 1
            if (r2 == 0) goto L25
            int r0 = r2.intValue()
            if (r0 != 0) goto L34
            r7.a = r6
        L25:
            boolean r0 = super.onInterceptTouchEvent(r8)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto La5
            boolean r5 = r0.booleanValue()
            goto L86
        L34:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L78
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r4 == 0) goto L72
            float r4 = r4.floatValue()
        L43:
            if (r3 == 0) goto L49
            float r5 = r3.floatValue()
        L49:
            int[] r3 = new int[r0]
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r7, r3)
            r2 = 0
            r1 = r3[r2]
            float r0 = (float) r1
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L75
            int r0 = r7.getWidth()
            int r1 = r1 + r0
            float r0 = (float) r1
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 >= 0) goto L75
            r1 = r3[r6]
            float r0 = (float) r1
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L75
            int r0 = r7.getHeight()
            int r1 = r1 + r0
            float r0 = (float) r1
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 >= 0) goto L75
            goto L25
        L72:
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L43
        L75:
            r7.a = r2
            goto L25
        L78:
            int r0 = r2.intValue()
            if (r0 != r6) goto L25
            boolean r0 = r7.a
            if (r0 == 0) goto L25
            r7.performClick()
            goto L25
        L86:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L98
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L98
            if (r0 == 0) goto La4
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L98
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L98
            if (r0 == 0) goto La4
            defpackage.v2.LIZIZ(r5, r8, r7)     // Catch: java.lang.Exception -> L98
            return r5
        L98:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ba.ui.BulletContainerViewOfCanClick"
            java.lang.String r0 = "com_ss_android_ugc_aweme_base_ui_BulletContainerViewOfCanClick_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        La4:
            return r5
        La5:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.base.ui.BulletContainerViewOfCanClick.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BulletContainerViewOfCanClick(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
    }
}

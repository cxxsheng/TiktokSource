package com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea;

import X.C0NBR;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ToolRecyclerView extends RecyclerView {
    public final boolean a;
    public float b;
    public float c;

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.too11.ToolRecyclerView", "com_bytedance_android_shopping_mall_homepage_card_headercard_toolarea_ToolRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            android.view.ViewParent r4 = r6.getParent()
            boolean r0 = r6.a
            if (r0 == 0) goto L1f
            if (r7 == 0) goto L1f
            if (r4 == 0) goto L1f
            r5 = 1
            r4.requestDisallowInterceptTouchEvent(r5)
            int r1 = r7.getAction()
            if (r1 == 0) goto L54
            r3 = 0
            if (r1 == r5) goto L50
            r0 = 2
            if (r1 == r0) goto L2e
            r0 = 3
            if (r1 == r0) goto L50
        L1f:
            boolean r0 = super.onInterceptTouchEvent(r7)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L83
            boolean r5 = r0.booleanValue()
            goto L64
        L2e:
            float r1 = r7.getX()
            float r0 = r6.b
            float r1 = r1 - r0
            float r2 = java.lang.Math.abs(r1)
            float r1 = r7.getY()
            float r0 = r6.c
            float r1 = r1 - r0
            float r0 = java.lang.Math.abs(r1)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4c
            r4.requestDisallowInterceptTouchEvent(r5)
            goto L1f
        L4c:
            r4.requestDisallowInterceptTouchEvent(r3)
            goto L1f
        L50:
            r4.requestDisallowInterceptTouchEvent(r3)
            goto L1f
        L54:
            float r0 = r7.getX()
            r6.b = r0
            float r0 = r7.getY()
            r6.c = r0
            r4.requestDisallowInterceptTouchEvent(r5)
            goto L1f
        L64:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L82
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L76
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L76
            if (r0 == 0) goto L82
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L76
            return r5
        L76:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.ma.ho.car.hea1.too11.ToolRecyclerView"
            java.lang.String r0 = "com_bytedance_android_shopping_mall_homepage_card_headercard_toolarea_ToolRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L82:
            return r5
        L83:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolRecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToolRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ToolRecyclerView(Context context, AttributeSet attributeSet, int i) {
        IHybridHostABService hostAB;
        Object value;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = 1;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_header_card_tool_slide_opt", num)) != 0) {
            num = value;
        }
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBR c0nbr = C0NBR.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Key : ");
        sb.append("ec_mall_header_card_tool_slide_opt");
        sb.append(", Value: ");
        sb.append(num);
        ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
        this.a = num.intValue() == 1;
    }
}

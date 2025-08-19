package com.ss.android.ugc.tools.view.style;

import X.C0QZ3;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class StyleLinearLayout extends LinearLayout {
    public final C0QZ3 a;
    public C0QZ3 b;
    public int c;

    public final void LIZ(Function1<? super C0QZ3, Unit> function1) {
        int iIntValue;
        Integer num;
        if (function1 != null) {
            C0QZ3 c0qz3 = this.a;
            int iIntValue2 = 0;
            if (c0qz3 != null && (num = c0qz3.LIZIZ) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            this.c = iIntValue;
            C0QZ3 c0qz32 = this.a;
            if (c0qz32 != null) {
                this.b = c0qz32;
                Integer num2 = c0qz32.LIZIZ;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                this.c = iIntValue2;
                function1.invoke(c0qz32);
                setBackground(c0qz32.LIZ());
                invalidate();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.sty.StyleLinearLayout", "com_ss_android_ugc_tools_view_style_StyleLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StyleLinearLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public StyleLinearLayout(android.content.Context r12, android.util.AttributeSet r13, int r14) throws android.content.res.Resources.NotFoundException {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r11.<init>(r12, r13, r14)
            r4 = 0
            r3 = 0
            android.content.res.Resources r1 = r12.getResources()
            r0 = 2131106852(0x7f061c24, float:1.7826267E38)
            int r10 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            r8 = 1
            r7 = 2
            r5 = 0
            if (r13 == 0) goto L60
            r0 = 28
            int[] r0 = new int[r0]
            r0 = {x009a: FILL_ARRAY_DATA , data: [2130972196, 2130972197, 2130972198, 2130972199, 2130972200, 2130972201, 2130972202, 2130972203, 2130972204, 2130972205, 2130972206, 2130972207, 2130972208, 2130972209, 2130972210, 2130972211, 2130972212, 2130972213, 2130972214, 2130972215, 2130972216, 2130972217, 2130972218, 2130972219, 2130972220, 2130972221, 2130972222, 2130972223} // fill-array
            android.content.res.TypedArray r2 = r12.obtainStyledAttributes(r13, r0)
            java.lang.String r0 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            boolean r9 = r2.getBoolean(r8, r4)
            r0 = 17
            float r6 = r2.getDimension(r0, r5)
            r0 = 27
            boolean r1 = r2.getBoolean(r0, r4)
            int r10 = r2.getColor(r4, r10)
            boolean r0 = r2.getBoolean(r7, r8)
            r2.recycle()
            if (r0 != 0) goto L63
            r2 = r3
        L48:
            r11.a = r2
            if (r2 == 0) goto L54
            java.lang.Integer r0 = r2.LIZIZ
            if (r0 == 0) goto L54
            int r4 = r0.intValue()
        L54:
            r11.c = r4
            if (r2 == 0) goto L5c
            android.graphics.drawable.GradientDrawable r3 = r2.LIZ()
        L5c:
            r11.setBackground(r3)
            return
        L60:
            r9 = 0
            r1 = 0
            r6 = 0
        L63:
            X.0QZ3 r2 = new X.0QZ3
            r2.<init>()
            r2.LIZIZ(r10)
            r2.LJ(r10, r4)
            if (r9 == 0) goto L74
            r2.LIZLLL(r8)
            goto L48
        L74:
            r2.LIZLLL(r4)
            if (r1 == 0) goto L95
            r0 = 8
            float[] r1 = new float[r0]
            r1[r4] = r6
            r1[r8] = r6
            r1[r7] = r6
            r0 = 3
            r1[r0] = r6
            r0 = 4
            r1[r0] = r5
            r0 = 5
            r1[r0] = r5
            r0 = 6
            r1[r0] = r5
            r0 = 7
            r1[r0] = r5
            r2.LJIIIIZZ = r1
            goto L48
        L95:
            r2.LIZJ(r6)
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.view.style.StyleLinearLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }
}

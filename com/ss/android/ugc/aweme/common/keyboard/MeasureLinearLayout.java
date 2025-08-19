package com.ss.android.ugc.aweme.common.keyboard;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes22.dex */
public class MeasureLinearLayout extends LinearLayout {
    public KeyBoardObservable a;
    public int b;
    public int c;

    public KeyBoardObservable getKeyBoardObservable() {
        return this.a;
    }

    public void setKeyBoardObservable(KeyBoardObservable keyBoardObservable) {
        this.a = keyBoardObservable;
    }

    public MeasureLinearLayout(Context context) {
        this(context, null);
    }

    public void setKeyboardThreshold(int i) {
        KeyBoardObservable keyBoardObservable = this.a;
        if (keyBoardObservable != null) {
            keyBoardObservable.LJ = i;
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ke.MeasureLinearLayout", "com_ss_android_ugc_aweme_common_keyboard_MeasureLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MeasureLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new KeyBoardObservable();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r11, int r12) {
        /*
            r10 = this;
            int r1 = r10.c
            int r0 = r10.b
            if (r1 != r0) goto Lcc
            com.ss.android.ugc.aweme.common.keyboard.KeyBoardObservable r4 = r10.a
            android.content.Context r8 = r10.getContext()
            r4.getClass()
            int r3 = android.view.View.MeasureSpec.getSize(r12)
            boolean r0 = com.ss.android.ugc.aweme.utils.imm.RomUtils.isVivoRom()
            r5 = 1
            r2 = 0
            if (r0 == 0) goto L39
            java.lang.String r0 = "window"
            java.lang.Object r0 = r8.getSystemService(r0)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            android.graphics.Point r1 = new android.graphics.Point
            r1.<init>()
            android.view.Display r0 = r0.getDefaultDisplay()
            r0.getSize(r1)
            int r1 = r1.y
            if (r3 > r1) goto Lc9
            int r0 = r4.LIZ
            if (r0 != 0) goto Lc7
            r4.LIZ = r1
        L39:
            r0 = 0
        L3a:
            java.lang.String r9 = "KeyBoardObservable"
            r7 = 3
            if (r0 == 0) goto L48
            java.lang.String r0 = "adaptiveVivo"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r7, r9, r0)
        L44:
            super.onMeasure(r11, r12)
            return
        L48:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "lH: "
            r1.append(r0)
            int r0 = r4.LIZIZ
            r1.append(r0)
            java.lang.String r0 = ", mH: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ", kv: "
            r1.append(r0)
            boolean r0 = r4.LIZLLL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r7, r9, r0)
            int r6 = r4.LIZIZ
            if (r6 != 0) goto L76
            r4.LIZIZ = r3
            goto L44
        L76:
            if (r6 == r3) goto L44
            int r6 = r6 - r3
            int r0 = java.lang.Math.abs(r6)
            float r1 = (float) r0
            int r0 = r4.LJ
            float r0 = (float) r0
            float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r8, r0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L44
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "mO: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r7, r9, r0)
            if (r6 <= 0) goto Lc0
            r4.LIZLLL = r5
        La0:
            int r5 = java.lang.Math.abs(r6)
            boolean r2 = r4.LIZLLL
            java.util.List<com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver> r0 = r4.LIZJ
            if (r0 == 0) goto Lc3
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        Lb0:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver r0 = (com.ss.android.ugc.aweme.common.keyboard.KeyBoardObserver) r0
            r0.updateSoftKeyboardState(r2, r5)
            goto Lb0
        Lc0:
            r4.LIZLLL = r2
            goto La0
        Lc3:
            r4.LIZIZ = r3
            goto L44
        Lc7:
            if (r0 == r1) goto L39
        Lc9:
            r0 = 1
            goto L3a
        Lcc:
            r10.c = r0
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.keyboard.MeasureLinearLayout.onMeasure(int, int):void");
    }
}

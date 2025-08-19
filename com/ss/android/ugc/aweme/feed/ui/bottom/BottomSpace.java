package com.ss.android.ugc.aweme.feed.ui.bottom;

import X.C1275350jBS;
import X.C818160VwR;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.power.ab.BottomBarColorResumeAB;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class BottomSpace extends View {
    public View a;
    public boolean b;

    public final boolean getEnable() {
        return this.b;
    }

    public final View getTargetView() {
        return this.a;
    }

    public final void setEnable(boolean z) {
        this.b = z;
    }

    public final void setTargetView(View view) {
        this.a = view;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        LIZIZ(i, "unknown");
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper() && (this instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.b
            r3 = 0
            if (r0 == 0) goto L28
            r2 = 1
            if (r7 == 0) goto L53
            int r1 = r7.getActionMasked()
            if (r1 == 0) goto L43
            if (r1 == r2) goto L33
            r0 = 3
            if (r1 == r0) goto L33
        L13:
            android.view.View r2 = r6.a
            if (r2 == 0) goto L53
            int r0 = r2.getHeight()
            float r0 = (float) r0
            r1 = 0
            r7.offsetLocation(r1, r0)
            boolean r3 = r2.dispatchTouchEvent(r7)
            float r0 = -r0
            r7.offsetLocation(r1, r0)
        L28:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r0 == 0) goto L74
            boolean r5 = r0.booleanValue()
            goto L55
        L33:
            android.view.ViewParent r1 = r6.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L13
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L13
            r1.setMotionEventSplittingEnabled(r2)
            goto L13
        L43:
            android.view.ViewParent r1 = r6.getParent()
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L13
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            if (r1 == 0) goto L13
            r1.setMotionEventSplittingEnabled(r3)
            goto L13
        L53:
            r3 = 1
            goto L28
        L55:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L67
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L73
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L67
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L73
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L67
            return r5
        L67:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.ui.bot.BottomSpace"
            java.lang.String r0 = "com_ss_android_ugc_aweme_feed_ui_bottom_BottomSpace_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L73:
            return r5
        L74:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.ui.bottom.BottomSpace.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LIZ(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestLayout from ");
        sb.append(source);
        sb.append(", height is ");
        sb.append(i);
        CrashlyticsWrapper.log(4, "MainPage_BottomSpace", StringBuilderCache.release(sb));
        requestLayout();
    }

    public final void LIZIZ(int i, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("visibility update from ");
        sb.append(getVisibility());
        sb.append(" to ");
        sb.append(i);
        sb.append(", cause by ");
        sb.append(source);
        CrashlyticsWrapper.log(4, "MainPage_BottomSpace", StringBuilderCache.release(sb));
        super.setVisibility(i);
    }

    public BottomSpace(Context context, AttributeSet attributeSet) {
        Drawable background;
        super(context, attributeSet);
        C1275350jBS.LIZ.getClass();
        if (C1275350jBS.LIZJ() && C1275350jBS.LIZ("remove_bottom_space_bg")) {
            setBackground(null);
        }
        BottomBarColorResumeAB.LIZ.getClass();
        if (BottomBarColorResumeAB.LIZ() && (background = getBackground()) != null && (background instanceof ColorDrawable) && ((ColorDrawable) background).getColor() == ((Number) BottomBarColorResumeAB.LIZLLL.getValue()).intValue()) {
            setBackgroundColor(((Number) BottomBarColorResumeAB.LJ.getValue()).intValue());
        }
    }
}

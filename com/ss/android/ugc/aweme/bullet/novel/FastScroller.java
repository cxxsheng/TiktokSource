package com.ss.android.ugc.aweme.bullet.novel;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class FastScroller extends View {
    public RecyclerView a;
    public final Drawable b;
    public final int c;
    public final int d;
    public float e;
    public boolean f;
    public boolean g;

    public final boolean getReverseLayout() {
        return this.g;
    }

    public final void setReverseLayout(boolean z) {
        this.g = z;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        Drawable drawable = this.b;
        if (drawable != null) {
            float width = getWidth();
            int i = this.d;
            float f = width - i;
            float f2 = this.e;
            drawable.setBounds((int) f, (int) f2, (int) (f + i), (int) (f2 + this.c));
            drawable.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r3 = r7.getAction()
            r2 = 0
            r4 = 1
            if (r3 == 0) goto L74
            if (r3 == r4) goto L71
            r1 = 2
            if (r3 == r1) goto L24
            r0 = 3
            if (r3 == r0) goto L71
        L15:
            boolean r4 = super.onTouchEvent(r7)
        L19:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
            if (r0 == 0) goto Lb9
            boolean r5 = r0.booleanValue()
            goto L9a
        L24:
            boolean r0 = r6.f
            if (r0 == 0) goto L15
            float r2 = r7.getY()
            int r0 = r6.c
            int r0 = r0 / r1
            float r0 = (float) r0
            float r2 = r2 - r0
            r6.e = r2
            int r0 = r6.getHeight()
            float r1 = (float) r0
            int r0 = r6.c
            float r0 = (float) r0
            float r1 = r1 - r0
            r0 = 0
            float r0 = kotlin.ranges.RangesKt.coerceIn(r2, r0, r1)
            r6.e = r0
            r6.invalidate()
            androidx.recyclerview.widget.RecyclerView r5 = r6.a
            if (r5 == 0) goto L19
            float r3 = r6.e
            int r1 = r6.getHeight()
            int r0 = r6.c
            int r1 = r1 - r0
            float r0 = (float) r1
            float r3 = r3 / r0
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r5.getAdapter()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r2 = r0.getItemCount()
            boolean r0 = r6.g
            if (r0 == 0) goto L6d
            float r1 = (float) r4
            float r1 = r1 - r3
            float r0 = (float) r2
            float r1 = r1 * r0
            int r0 = (int) r1
        L69:
            r5.scrollToPosition(r0)
            goto L19
        L6d:
            float r0 = (float) r2
            float r3 = r3 * r0
            int r0 = (int) r3
            goto L69
        L71:
            r6.f = r2
            goto L15
        L74:
            float r3 = r7.getX()
            float r2 = r7.getY()
            int r0 = r6.getWidth()
            float r1 = (float) r0
            int r0 = r6.d
            float r0 = (float) r0
            float r1 = r1 - r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L15
            float r1 = r6.e
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 < 0) goto L15
            int r0 = r6.c
            float r0 = (float) r0
            float r1 = r1 + r0
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 > 0) goto L15
            r6.f = r4
            goto L19
        L9a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lac
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto Lb8
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lac
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lac
            if (r0 == 0) goto Lb8
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> Lac
            return r5
        Lac:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.bul.nov.FastScroller"
            java.lang.String r0 = "com_ss_android_ugc_aweme_bullet_novel_FastScroller_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lb8:
            return r5
        Lb9:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.novel.FastScroller.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FastScroller(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.b = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0832bf);
        float f = 42;
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}

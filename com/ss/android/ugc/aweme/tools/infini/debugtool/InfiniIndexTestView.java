package com.ss.android.ugc.aweme.tools.infini.debugtool;

import X.InterfaceC2220621Bov;
import X.InterfaceC741680SwN;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class InfiniIndexTestView extends View {
    public List<? extends InterfaceC741680SwN> a;
    public float b;
    public final Lazy c;
    public final HashMap<String, Integer> d;

    public final InterfaceC2220621Bov getActionListener() {
        return null;
    }

    public final void setActionListener(InterfaceC2220621Bov interfaceC2220621Bov) {
    }

    public final HashMap<String, Integer> getMap() {
        return this.d;
    }

    public final List<InterfaceC741680SwN> getPacks() {
        return this.a;
    }

    public final float getTrackX() {
        return this.b;
    }

    private final Paint getBoxPaint() {
        return (Paint) this.c.getValue();
    }

    public final void setTrackX(float f) {
        this.b = f;
    }

    public final void setPacks(List<? extends InterfaceC741680SwN> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int height = getHeight();
        Iterator<T> it = this.a.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Paint boxPaint = getBoxPaint();
            Collection<Integer> collectionValues = this.d.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            boxPaint.setColor(((Number) CollectionsKt___CollectionsKt.toList(collectionValues).get(i % this.d.values().size())).intValue());
            canvas.drawRect(i * height, 0.0f, r3 + height, getHeight(), getBoxPaint());
            i = i2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6.getHeight()
            float r0 = r7.getX()
            r6.b = r0
            int r1 = r7.getActionMasked()
            r5 = 1
            if (r1 == 0) goto L33
            if (r1 == r5) goto L2c
            r0 = 2
            if (r1 == r0) goto L25
            r0 = 5
            if (r1 == r0) goto L33
            r0 = 6
            if (r1 == r0) goto L2c
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            if (r0 == 0) goto L59
            goto L3a
        L25:
            int r0 = r7.getPointerCount()
            if (r0 != r5) goto L20
            goto L20
        L2c:
            int r0 = r7.getPointerCount()
            if (r0 != r5) goto L20
            goto L20
        L33:
            int r0 = r7.getPointerCount()
            if (r0 != r5) goto L20
            goto L20
        L3a:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4c
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4c
            if (r0 == 0) goto L58
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4c
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4c
            if (r0 == 0) goto L58
            defpackage.v2.LIZJ(r5, r7, r6)     // Catch: java.lang.Exception -> L4c
            return r5
        L4c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.t.inf.deb1.InfiniIndexTestView"
            java.lang.String r0 = "com_ss_android_ugc_aweme_tools_infini_debugtool_InfiniIndexTestView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L58:
            return r5
        L59:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniIndexTestView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniIndexTestView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(449));
        HashMap<String, Integer> map = new HashMap<>();
        map.put("black", Integer.valueOf(ViewCompat.MEASURED_STATE_MASK));
        map.put("darkgray", -12303292);
        map.put("gray", -7829368);
        map.put("lightgray", -3355444);
        map.put("white", -1);
        map.put("red", -65536);
        map.put("green", -16711936);
        map.put("blue", -16776961);
        map.put("yellow", -256);
        map.put("cyan", -16711681);
        map.put("magenta", -65281);
        map.put("aqua", -16711681);
        map.put("fuchsia", -65281);
        map.put("darkgrey", -12303292);
        map.put("grey", -7829368);
        map.put("lightgrey", -3355444);
        map.put("lime", -16711936);
        map.put("maroon", -8388608);
        map.put("navy", -16777088);
        map.put("olive", -8355840);
        map.put("purple", -8388480);
        map.put("silver", -4144960);
        map.put("teal", -16744320);
        this.d = map;
    }
}

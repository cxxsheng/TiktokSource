package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.view;

import X.C0XNL;
import X.C10940049n;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class TeenMultiSegmentMaskView extends View {
    public Paint a;
    public List<C10940049n> b;
    public int[] c;
    public float[] d;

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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.fee16.v.TeenMultiSegmentMaskView", "com_ss_android_ugc_aweme_teen_commonfeed_feedwidget_view_TeenMultiSegmentMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        List<C10940049n> list = this.b;
        if (list != null && !list.isEmpty()) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            float f = measuredHeight;
            if (this.a == null) {
                this.a = new Paint();
            }
            Paint paint = this.a;
            if (paint != null) {
                paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, f, this.c, this.d, Shader.TileMode.CLAMP));
                canvas.drawRect(new Rect(0, 0, measuredWidth, measuredHeight), paint);
            }
        }
    }

    public final void LIZ(List<C10940049n> list) {
        this.b = list;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                i += ((C10940049n) it.next()).LIZ;
            }
            if (!list.isEmpty() && i > 0) {
                float f = 0.0f;
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f));
                List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(((C10940049n) CollectionsKt___CollectionsKt.first((List) list)).LIZIZ.getFirst());
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    listMutableListOf2.add(((C10940049n) it2.next()).LIZIZ.getSecond());
                    f += r1.LIZ / i;
                    listMutableListOf.add(Float.valueOf(f));
                }
                this.c = CollectionsKt___CollectionsKt.toIntArray(listMutableListOf2);
                this.d = CollectionsKt___CollectionsKt.toFloatArray(listMutableListOf);
                getLayoutParams().height = i;
                if (getBackground() != null) {
                    setBackground(null);
                }
                requestLayout();
                invalidate();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenMultiSegmentMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new int[0];
        this.d = new float[0];
    }
}

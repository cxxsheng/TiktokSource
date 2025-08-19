package com.ss.android.ugc.aweme.hotspot.ui;

import X.C01J7;
import X.C0XNL;
import X.C836450Wkq;
import X.C836460Wkr;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class BrandView extends View {
    public List<C01J7> a;
    public List<C836450Wkq> b;
    public final TextPaint c;
    public final C836460Wkr d;

    public final List<C01J7> getItems() {
        return this.a;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ui.BrandView", "com_ss_android_ugc_aweme_hotspot_ui_BrandView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setItems(List<C01J7> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a = value;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            arrayList.add(new C836450Wkq(this, (C01J7) it.next()));
        }
        this.b = arrayList;
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        for (C836450Wkq c836450Wkq : this.b) {
            c836450Wkq.getClass();
            TextPaint textPaintLIZ = c836450Wkq.LIZ();
            float f = textPaintLIZ.getFontMetrics().bottom;
            c836450Wkq.LIZ.getClass();
            float paddingTop = c836450Wkq.LIZJ.getPaddingTop();
            c836450Wkq.LIZ.getClass();
            float measuredHeight = (c836450Wkq.LIZJ.getMeasuredHeight() - c836450Wkq.LIZJ.getPaddingTop()) - c836450Wkq.LIZJ.getPaddingBottom();
            c836450Wkq.LIZ.getClass();
            c836450Wkq.LIZ.getClass();
            c836450Wkq.LIZ.getClass();
            c836450Wkq.LIZ.getClass();
            c836450Wkq.LIZ.getClass();
            canvas.drawText(null, paddingLeft + 0.0f, (((paddingTop + 0.0f) + ((measuredHeight - 0.0f) / 2)) + 0.0f) - f, textPaintLIZ);
            paddingLeft += c836450Wkq.LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BrandView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = CollectionsKt__CollectionsKt.emptyList();
        this.b = CollectionsKt__CollectionsKt.emptyList();
        TextPaint textPaint = new TextPaint(1);
        textPaint.density = context.getResources().getDisplayMetrics().density;
        this.c = textPaint;
        this.d = new C836460Wkr(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F01B5B"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF9113"), CollectionsKt__CollectionsJVMKt.listOf(Float.valueOf(0.6357f)), CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF5A44"))));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0060 A[PHI: r13
      0x0060: PHI (r13v4 float) = (r13v1 float), (r13v7 float) binds: [B:27:0x00e0, B:9:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006c A[PHI: r10
      0x006c: PHI (r10v7 float) = (r10v2 float), (r10v10 float) binds: [B:24:0x00d7, B:13:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d9 A[PHI: r10
      0x00d9: PHI (r10v3 float) = (r10v2 float), (r10v10 float) binds: [B:24:0x00d7, B:13:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e2 A[PHI: r13
      0x00e2: PHI (r13v2 float) = (r13v1 float), (r13v7 float) binds: [B:27:0x00e0, B:9:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r21, int r22) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.ui.BrandView.onMeasure(int, int):void");
    }
}

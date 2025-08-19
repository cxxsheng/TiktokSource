package com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PoiFilterCornerBg extends FilterCornerBg {
    public static final /* synthetic */ int r = 0;
    public final Paint p;
    public boolean q;

    public final void setShouldPainExpandArea(boolean z) {
        this.q = z;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        int height;
        View view;
        View view2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.q) {
            Object parent = getParent();
            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                width = view2.getWidth();
            } else {
                width = getWidth();
            }
            Object parent2 = getParent();
            if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                height = view.getHeight();
            } else {
                height = getHeight();
            }
            canvas.drawPath(LIZ(width, height), this.p);
        }
        super.onDraw(canvas);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.selects.filters.ite.PoiFilterCornerBg", "com_ss_android_ugc_aweme_discover_commodity_holder_selects_filters_items_PoiFilterCornerBg_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiFilterCornerBg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.p = new Paint();
    }
}

package com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items;

import X.C0XNL;
import X.C1187100gt7;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import com.ss.android.ugc.aweme.poi.widget.BubbleLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HeadLineFilterCornerBg extends FilterCornerBg {
    public boolean p;
    public Rect q;
    public Paint r;

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg, android.view.View
    public final void onDraw(Canvas canvas) {
        Rect rect;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.p && (rect = this.q) != null && this.r != null) {
            Intrinsics.checkNotNull(rect);
            Paint paint = this.r;
            Intrinsics.checkNotNull(paint);
            canvas.drawRect(rect, paint);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.selects.filters.ite.HeadLineFilterCornerBg", "com_ss_android_ugc_aweme_discover_commodity_holder_selects_filters_items_HeadLineFilterCornerBg_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadLineFilterCornerBg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.q = new Rect(0, 0, LiveAdUtilsKt.LIZJ(context, 2.0f), LiveAdUtilsKt.LIZJ(context, 48.0f));
        Paint paint = new Paint();
        paint.setColor(C1187100gt7.LIZ(R.color.__res_0x7f061857, context, null, "#FE2C55"));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(BubbleLayout.w);
        this.r = paint;
    }
}

package com.ss.android.ugc.aweme.search.vision.videosearch.view;

import X.C0XNL;
import X.C1199970hDs;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class VideoCornerBorderBackgroundView extends View {
    public boolean a;
    public final Paint b;
    public final RectF c;
    public final float d;

    public final void setSeleted(boolean z) {
        this.a = z;
    }

    public final void setColor(int i) {
        this.b.setColor(i);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.vid33.v.VideoCornerBorderBackgroundView", "com_ss_android_ugc_aweme_search_vision_videosearch_view_VideoCornerBorderBackgroundView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.a) {
            int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
            this.c.set(getLeft(), getTop(), getRight(), getBottom());
            canvas.drawColor(C1199970hDs.LJ);
            RectF rectF = this.c;
            float f = this.d;
            canvas.drawRoundRect(rectF, f, f, this.b);
            canvas.restoreToCount(iSaveLayer);
            return;
        }
        canvas.drawColor(C1199970hDs.LJ);
    }

    public VideoCornerBorderBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        int i = C1199970hDs.LIZ;
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new RectF();
        this.d = UIUtils.dip2Px(context, 8.0f);
        float fDip2Px = UIUtils.dip2Px(context, 4.0f);
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fDip2Px);
    }
}

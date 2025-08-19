package com.bytedance.locallife.poi.newdetail.widget;

import X.C0XNL;
import X.C2250308l0;
import X.C2250808l5;
import X.InterfaceC2250908l6;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PoiRepeatTextureBgView extends View {
    public C2250808l5 a;
    public final C2250308l0 b;
    public final Rect c;
    public final Rect d;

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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.w.PoiRepeatTextureBgView", "com_bytedance_locallife_poi_newdetail_widget_PoiRepeatTextureBgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setManager(C2250808l5 c2250808l5) {
        this.a = c2250808l5;
        if (c2250808l5 == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        C2250808l5 c2250808l52 = this.a;
        if (c2250808l52 == null || c2250808l52.LIZ != null || c2250808l52 == null) {
            return;
        }
        C2250308l0 callback = this.b;
        Intrinsics.checkNotNullParameter(callback, "callback");
        c2250808l52.LIZIZ.add(callback);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        C2250808l5 c2250808l5 = this.a;
        if (c2250808l5 != null && (bitmap = c2250808l5.LIZ) != null) {
            int width = (getWidth() * bitmap.getHeight()) / bitmap.getWidth();
            for (int height = getHeight(); height > 0; height -= width) {
                this.c.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
                this.d.set(0, getHeight() - height, getWidth(), (getHeight() - height) + width);
                canvas.drawBitmap(bitmap, this.c, this.d, (Paint) null);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.08l0] */
    public PoiRepeatTextureBgView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new InterfaceC2250908l6() { // from class: X.08l0
            @Override // X.InterfaceC2250908l6
            public final void LIZIZ() {
                C2250808l5 c2250808l5 = this.LIZ.a;
                if (c2250808l5 != null) {
                    c2250808l5.LIZIZ.remove(this);
                }
            }

            @Override // X.InterfaceC2250908l6
            public final void LIZ() {
                C2250808l5 c2250808l5 = this.LIZ.a;
                if (c2250808l5 != null) {
                    c2250808l5.LIZIZ.remove(this);
                }
                this.LIZ.invalidate();
            }
        };
        this.c = new Rect();
        this.d = new Rect();
    }
}

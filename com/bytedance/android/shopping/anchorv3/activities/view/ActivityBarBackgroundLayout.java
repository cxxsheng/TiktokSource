package com.bytedance.android.shopping.anchorv3.activities.view;

import X.C0XNL;
import X.C10842045t;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ActivityBarBackgroundLayout extends RelativeLayout {
    public ImageView a;
    public int b;
    public C10842045t c;

    public final ImageView getIcon() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    public final void setBorderRadius(int i) {
        LIZIZ(getWidth(), getHeight());
        this.b = i;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.act18.v.ActivityBarBackgroundLayout", "com_bytedance_android_shopping_anchorv3_activities_view_ActivityBarBackgroundLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0052, code lost:
    
        if (r7 != 0) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r7) {
        /*
            r6 = this;
            r4 = 0
            r6.setBorderRadius(r4)
            android.widget.ImageView r0 = r6.a
            if (r0 != 0) goto L52
            if (r7 == 0) goto L55
            r6.setClipChildren(r4)
            r6.setClipToPadding(r4)
            android.widget.ImageView r5 = new android.widget.ImageView
            android.content.Context r0 = r6.getContext()
            r5.<init>(r0)
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_XY
            r5.setScaleType(r0)
            android.widget.RelativeLayout$LayoutParams r3 = new android.widget.RelativeLayout$LayoutParams
            r1 = -2
            r0 = -1
            r3.<init>(r1, r0)
            int[] r2 = r3.getRules()
            r1 = 11
            r0 = 1
            r2[r1] = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r3)
            r5.setAdjustViewBounds(r0)
            r6.a = r5
            int r0 = r6.getPaddingRight()
            float r0 = (float) r0
            r5.setTranslationX(r0)
            android.widget.ImageView r0 = r6.a
            r6.addView(r0, r4)
        L43:
            android.widget.ImageView r0 = r6.a
            if (r0 == 0) goto L4a
            r0.setImageResource(r7)
        L4a:
            android.widget.ImageView r0 = r6.a
            if (r0 == 0) goto L51
            r0.setVisibility(r4)
        L51:
            return
        L52:
            if (r7 == 0) goto L55
            goto L43
        L55:
            android.widget.ImageView r1 = r6.a
            if (r1 == 0) goto L51
            r0 = 8
            r1.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv3.activities.view.ActivityBarBackgroundLayout.LIZ(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityBarBackgroundLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZIZ(int i, int i2) {
        if (this.b > 0) {
            if (this.c == null) {
                this.c = new C10842045t();
            }
            setClipToOutline(true);
            C10842045t c10842045t = this.c;
            if (c10842045t != null) {
                c10842045t.LIZ = this.b;
                c10842045t.LIZIZ = i;
                c10842045t.LIZJ = i2;
            }
            setOutlineProvider(c10842045t);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZIZ(i, i2);
    }
}

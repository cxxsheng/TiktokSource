package com.bytedance.android.livesdk.overscroll;

import X.C10878047d;
import X.C1IH9;
import X.C1IHD;
import X.C274850AjA;
import X.C442650HHg;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.overscroll.view.OverScrollFooterView;

/* loaded from: classes49.dex */
public class VerticalOverScrollBounceEffectDecorator extends OverScrollBounceEffectDecoratorBase {
    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final C1IHD LIZJ() {
        return new C1IHD() { // from class: X.1IHC
            {
                this.LIZ = View.TRANSLATION_Y;
            }

            @Override // X.C1IHD
            public final void LIZ(View view) {
                this.LIZIZ = view.getTranslationY();
                this.LIZJ = view.getHeight();
            }
        };
    }

    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final C1IH9 LIZLLL() {
        return new C1IH9() { // from class: X.1IH5
            @Override // X.C1IH9
            public final boolean LIZ(MotionEvent motionEvent, View view) {
                boolean z = false;
                if (motionEvent.getHistorySize() == 0) {
                    return false;
                }
                float y = motionEvent.getY(0) - motionEvent.getHistoricalY(0, 0);
                if (Math.abs(motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0)) > Math.abs(y)) {
                    return false;
                }
                this.LIZ = view.getTranslationY();
                this.LIZIZ = y;
                if (y > 0.0f) {
                    z = true;
                }
                this.LIZJ = z;
                return true;
            }
        };
    }

    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final void LJI(float f, View view) {
        view.setTranslationY(LJIIIIZZ(f, view));
    }

    public final float LJIIIIZZ(float f, View view) {
        float fAbs = 0.5f;
        if (f < 0.0f) {
            View view2 = this.A;
            if (view2 == null) {
                return 0.0f;
            }
            if (view2 instanceof OverScrollFooterView) {
                float fAbs2 = Math.abs(f);
                float f2 = OverScrollBounceEffectDecoratorBase.C;
                if (fAbs2 < f2) {
                    fAbs = 0.5f * (Math.abs(f) / f2);
                }
                if (Math.abs(fAbs - ((OverScrollFooterView) this.A).getTextAlpha()) > 0.01f) {
                    ((OverScrollFooterView) this.A).setTextAlpha(fAbs);
                }
            } else {
                float height = view2.getHeight() - 5;
                if (Math.abs(f) > Math.abs(height)) {
                    f = -height;
                }
            }
            this.A.setTranslationY((view.getBottom() + f) - 5.0f);
        } else if (f > 0.0f) {
            View view3 = this.z;
            if (view3 == null) {
                return 0.0f;
            }
            if (view3 instanceof C10878047d) {
                float f3 = OverScrollBounceEffectDecoratorBase.B;
                if (f > f3 && !this.k && C442650HHg.LIZ() != null && (C442650HHg.LIZ().getSystemService("vibrator") instanceof Vibrator)) {
                    ((Vibrator) C442650HHg.LIZ().getSystemService("vibrator")).vibrate(100L);
                    this.k = true;
                }
                if (f < f3) {
                    fAbs = 0.5f * (f / f3);
                }
                if (Math.abs(fAbs - ((C10878047d) this.z).getTextAlpha()) > 0.01f) {
                    ((C10878047d) this.z).setTextAlpha(fAbs);
                }
            }
            float height2 = this.z.getHeight() - 5;
            if (Math.abs(f) > Math.abs(height2)) {
                f = height2;
            }
            this.z.setTranslationY((f - r1.getHeight()) + 5.0f);
            return f;
        }
        return f;
    }

    public VerticalOverScrollBounceEffectDecorator(C274850AjA c274850AjA, View view, View view2) {
        super(c274850AjA, view, view2);
    }

    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final void LJII(View view, float f, MotionEvent motionEvent) {
        float fLJIIIIZZ = LJIIIIZZ(f, view);
        view.setTranslationY(fLJIIIIZZ);
        motionEvent.offsetLocation(fLJIIIIZZ - motionEvent.getY(0), 0.0f);
    }
}

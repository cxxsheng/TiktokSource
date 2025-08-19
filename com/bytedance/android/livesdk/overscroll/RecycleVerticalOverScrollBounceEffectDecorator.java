package com.bytedance.android.livesdk.overscroll;

import X.C1IH9;
import X.C1IHD;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livesdk.overscroll.adapters.IOverScrollDecoratorAdapter;

/* loaded from: classes49.dex */
public class RecycleVerticalOverScrollBounceEffectDecorator extends OverScrollBounceEffectDecoratorBase {
    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final C1IHD LIZJ() {
        return new C1IHD() { // from class: X.1IHB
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
        return new C1IH9() { // from class: X.1IH6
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

    public RecycleVerticalOverScrollBounceEffectDecorator(IOverScrollDecoratorAdapter iOverScrollDecoratorAdapter) {
        super(iOverScrollDecoratorAdapter);
    }

    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final void LJI(float f, View view) {
        view.setTranslationY(f);
    }

    @Override // com.bytedance.android.livesdk.overscroll.OverScrollBounceEffectDecoratorBase
    public final void LJII(View view, float f, MotionEvent motionEvent) {
        view.setTranslationY(f);
        motionEvent.offsetLocation(f - motionEvent.getY(0), 0.0f);
    }
}

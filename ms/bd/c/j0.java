package ms.bd.c;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;

/* loaded from: classes48.dex */
public final class j0 extends View {
    public final /* synthetic */ k0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, Context context) {
        super(context);
        this.a = k0Var;
    }

    public final boolean ms_bd_c_j0__onTouchEvent$___twin___(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        long eventTime = motionEvent.getEventTime();
        this.a.g.c = this.a.g.d != 0 ? eventTime - this.a.g.d : 0L;
        this.a.g.d = eventTime;
        this.a.g.e.a = motionEvent.getX();
        this.a.g.e.b = motionEvent.getY();
        this.a.g.b++;
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b6224a", new byte[]{87, 59, 84, Byte.MAX_VALUE, 2, 120, 77, 30, 117, 103});
        com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4f2623", new byte[]{96, 96, 27, 2, 32, 43, 35, 78, 108, 104, 0, 114, 68, 76, 25, 126, 119, 2, 112});
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return ms_bd_c_j0_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public static boolean ms_bd_c_j0_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(j0 j0Var, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(j0Var.ms_bd_c_j0__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, j0Var);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}

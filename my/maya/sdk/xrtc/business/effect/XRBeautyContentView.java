package my.maya.sdk.xrtc.business.effect;

import X.C0XNL;
import X.C1393100mFN;
import X.C838030WnO;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class XRBeautyContentView extends C838030WnO {
    @Override // X.C838030WnO, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XRBeautyContentView(Context context, ViewGroup parent, C1393100mFN viewConfig) {
        super(context, parent, viewConfig, new ALambdaS832S0100000_1(context, 564));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        addView(getRoot());
    }
}

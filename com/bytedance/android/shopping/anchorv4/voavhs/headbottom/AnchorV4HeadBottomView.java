package com.bytedance.android.shopping.anchorv4.voavhs.headbottom;

import X.C0XNL;
import X.C1054803xf;
import X.C357840Dtj;
import X.InterfaceC328280Cn9;
import X.InterfaceC328350CnG;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4HeadBottomView extends FrameLayout {
    public final C1054803xf a;
    public final Lazy b;
    public InterfaceC328280Cn9 c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorV4HeadBottomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final InterfaceC328280Cn9 getHeadViewAbility() {
        return this.c;
    }

    public final InterfaceC328350CnG getHeadViewStatusListener() {
        return getHeadBottomHandler();
    }

    private final AnchorV4HeadBottomHandler getHeadBottomHandler() {
        return (AnchorV4HeadBottomHandler) this.b.getValue();
    }

    public final void setHeadViewAbility(InterfaceC328280Cn9 interfaceC328280Cn9) {
        this.c = interfaceC328280Cn9;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea3.AnchorV4HeadBottomView", "com_bytedance_android_shopping_anchorv4_voavhs_headbottom_AnchorV4HeadBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AnchorV4HeadBottomView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        C1054803xf c1054803xf = new C1054803xf(context);
        this.a = c1054803xf;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 457));
        addView(c1054803xf, -1, C357840Dtj.LIZIZ(12));
    }
}

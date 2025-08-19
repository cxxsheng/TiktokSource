package com.ss.android.ugc.aweme.feed.ui.visibility;

import X.C0XNL;
import X.C1681980tlJ;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public final class VisibilityControlledView extends View {
    public final Lazy a;

    private final C1681980tlJ getVisibilityManager() {
        return (C1681980tlJ) this.a.getValue();
    }

    public final void LIZIZ(int i) {
        super.setVisibility(i);
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledView$setVisibility$1, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, VisibilityControlledView.class, "superSetVisibility", "superSetVisibility(I)V", 0);
        }

        public final void invoke(int i) {
            ((VisibilityControlledView) this.receiver).LIZIZ(i);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        LIZ(i, Integer.MIN_VALUE);
    }

    public VisibilityControlledView(Context context) {
        super(context);
        this.a = LazyKt__LazyJVMKt.lazy(new Function0<C1681980tlJ>() { // from class: com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledView$visibilityManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1681980tlJ invoke() {
                VisibilityControlledView visibilityControlledView = this.this$0;
                return new C1681980tlJ(visibilityControlledView, visibilityControlledView.getVisibility());
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.visibility.VisibilityControlledView", "com_ss_android_ugc_aweme_feed_ui_visibility_VisibilityControlledView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public VisibilityControlledView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = LazyKt__LazyJVMKt.lazy(new Function0<C1681980tlJ>() { // from class: com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledView$visibilityManager$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1681980tlJ invoke() {
                VisibilityControlledView visibilityControlledView = this.this$0;
                return new C1681980tlJ(visibilityControlledView, visibilityControlledView.getVisibility());
            }
        });
    }

    public final void LIZ(int i, int i2) {
        getVisibilityManager().LIZ(i, i2, new AnonymousClass1(this));
    }
}

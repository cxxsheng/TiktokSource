package com.bytedance.android.window.shop.holder.footer;

import X.C0DY3;
import X.C0XNL;
import X.C357840Dtj;
import X.C608010NmG;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.ec.core.widget.LoadMoreStatusView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class WindowFooterStatusView extends FrameLayout {
    public CharSequence a;
    public final Lazy b;
    public final Lazy c;

    public final CharSequence getNoMoreContent() {
        return this.a;
    }

    private final Unit getSubViewInitializer() {
        this.c.getValue();
        return Unit.INSTANCE;
    }

    private final LoadMoreStatusView getStatusView() {
        return (LoadMoreStatusView) this.b.getValue();
    }

    public final void LIZIZ() {
        int iLIZIZ = C357840Dtj.LIZIZ(12);
        setPadding(0, iLIZIZ, 0, iLIZIZ);
        addView(getStatusView(), new FrameLayout.LayoutParams(-1, -2));
    }

    public final void setNoMoreContent(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<set-?>");
        this.a = charSequence;
    }

    public final void LIZ(C0DY3 vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        getSubViewInitializer();
        int i = C608010NmG.LIZ[vo.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    getStatusView().showECEmpty();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            getStatusView().resetEC();
            return;
        }
        getStatusView().showECLoading();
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hol.footer.WindowFooterStatusView", "com_bytedance_android_window_shop_holder_footer_WindowFooterStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowFooterStatusView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setMinimumHeight(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070547) + (context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070548) * 2));
        CharSequence text = context.getText(R.string.__res_0x7f1128e4);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        this.a = text;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1043));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1044));
    }
}

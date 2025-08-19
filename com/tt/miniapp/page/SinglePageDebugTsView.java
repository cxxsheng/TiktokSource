package com.tt.miniapp.page;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.core.BdpLocalAB;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.view.DraggableLinearLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SinglePageDebugTsView extends DraggableLinearLayout {
    public final Lazy mStatusView$delegate;

    public boolean com_tt_miniapp_page_SinglePageDebugTsView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.view.DraggableLinearLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_SinglePageDebugTsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final StatusTextView getMStatusView() {
        return (StatusTextView) this.mStatusView$delegate.getValue();
    }

    public final void updateTimestamp() {
        if (BdpLocalAB.LcpTest.getValue()) {
            BdpPool.postMain(new ALambdaS832S0100000_1(this, 560));
        } else {
            setVisibility(8);
        }
    }

    public static final class StatusTextView extends AppCompatTextView {
        public boolean com_tt_miniapp_page_SinglePageDebugTsView$StatusTextView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_tt_miniapp_page_SinglePageDebugTsView$StatusTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        public static final int _init_$dp2px(float f) {
            return (int) (f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatusTextView(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            setWidth(_init_$dp2px((312 * 0.5f) + 50));
            float f = 24;
            setHeight(_init_$dp2px((1.5f * f) + 40));
            setVisibility(0);
            setTextSize(f);
            setTextColor(-65536);
            setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }

        public static boolean com_tt_miniapp_page_SinglePageDebugTsView$StatusTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(StatusTextView statusTextView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(statusTextView.com_tt_miniapp_page_SinglePageDebugTsView$StatusTextView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, statusTextView);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pag.SinglePageDebugTsView$StatusTextView", "com_tt_miniapp_page_SinglePageDebugTsView$StatusTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePageDebugTsView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setVisibility(8);
        this.mStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 559));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePageDebugTsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setVisibility(8);
        this.mStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 559));
    }

    public static boolean com_tt_miniapp_page_SinglePageDebugTsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SinglePageDebugTsView singlePageDebugTsView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(singlePageDebugTsView.com_tt_miniapp_page_SinglePageDebugTsView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, singlePageDebugTsView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.SinglePageDebugTsView", "com_tt_miniapp_page_SinglePageDebugTsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePageDebugTsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setVisibility(8);
        this.mStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 559));
    }
}

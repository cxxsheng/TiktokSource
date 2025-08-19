package com.tt.miniapp.page;

import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.mmkv.KVUtil;
import com.tt.miniapp.view.DraggableLinearLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS81S1300000_11;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SinglePageDebugView extends DraggableLinearLayout {
    public Boolean hideDebugView;
    public final Lazy mStatusView$delegate;

    public boolean com_tt_miniapp_page_SinglePageDebugView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.view.DraggableLinearLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_SinglePageDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final StatusTextView getMStatusView() {
        return (StatusTextView) this.mStatusView$delegate.getValue();
    }

    public static final class StatusTextView extends AppCompatTextView {
        public boolean com_tt_miniapp_page_SinglePageDebugView$StatusTextView__onTouchEvent$___twin___(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            return com_tt_miniapp_page_SinglePageDebugView$StatusTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StatusTextView(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            setVisibility(0);
            setTextSize(9.0f);
            setTypeface(Typeface.MONOSPACE);
            setTextColor(-1);
        }

        public static boolean com_tt_miniapp_page_SinglePageDebugView$StatusTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(StatusTextView statusTextView, MotionEvent motionEvent) {
            Boolean boolValueOf = Boolean.valueOf(statusTextView.com_tt_miniapp_page_SinglePageDebugView$StatusTextView__onTouchEvent$___twin___(motionEvent));
            if (boolValueOf != null) {
                boolean zBooleanValue = boolValueOf.booleanValue();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        v2.LIZJ(zBooleanValue, motionEvent, statusTextView);
                        return zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.pag.SinglePageDebugView$StatusTextView", "com_tt_miniapp_page_SinglePageDebugView$StatusTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                }
                return zBooleanValue;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    }

    public final boolean shouldHideDebugView(Context context) {
        Boolean boolValueOf = this.hideDebugView;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(KVUtil.getSharedPreferences(context, "hide_debug_view").getBoolean("hide", false));
            this.hideDebugView = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePageDebugView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0604ce));
        this.mStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 561));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePageDebugView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0604ce));
        this.mStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 561));
    }

    public static boolean com_tt_miniapp_page_SinglePageDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SinglePageDebugView singlePageDebugView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(singlePageDebugView.com_tt_miniapp_page_SinglePageDebugView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, singlePageDebugView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.SinglePageDebugView", "com_tt_miniapp_page_SinglePageDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void update(MiniAppContext appContext, BaseRenderView baseRenderView, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        BdpPool.postMain(new ALambdaS81S1300000_11(this, appContext, str, baseRenderView, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePageDebugView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0604ce));
        this.mStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 561));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePageDebugView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setVisibility(8);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0604ce));
        this.mStatusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 561));
    }
}

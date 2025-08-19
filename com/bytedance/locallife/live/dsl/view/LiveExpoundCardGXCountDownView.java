package com.bytedance.locallife.live.dsl.view;

import X.C0XNL;
import X.C952350amU;
import X.ViewOnAttachStateChangeListenerC952360amV;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.api.GXICustomViewBindData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveExpoundCardGXCountDownView extends ViewOnAttachStateChangeListenerC952360amV implements GXICustomViewBindData {
    public boolean com_bytedance_locallife_live_dsl_view_LiveExpoundCardGXCountDownView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.ViewOnAttachStateChangeListenerC952360amV, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_locallife_live_dsl_view_LiveExpoundCardGXCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // X.ViewOnAttachStateChangeListenerC952360amV
    public void setTv() {
        final Ref.LongRef longRef = new Ref.LongRef();
        long end = getEnd() - (System.currentTimeMillis() - getCallTime());
        longRef.element = end;
        if (end < 0) {
            longRef.element = 0L;
        }
        C952350amU.LIZLLL(new Runnable() { // from class: X.0amX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getTv().setText(this.a.milliSecondsToForceShowHourTime(longRef.element));
            }
        });
        if (longRef.element > 0) {
            C952350amU.LIZ(getRunnable());
            C952350amU.LIZJ(getRunnable(), 1000L);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveExpoundCardGXCountDownView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.alibaba.gaiax.api.GXICustomViewBindData, com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) {
        Object objOpt;
        JSONObject jSONObject2;
        FrameLayout.LayoutParams layoutParams = null;
        if (jSONObject == null) {
            objOpt = null;
        } else {
            try {
                objOpt = jSONObject.opt("value");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.dsl.v.liv627", "obid", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        if ((objOpt instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt) != null) {
            long jOptLong = jSONObject2.optLong("count_down_seconds", 0L);
            setTextColor("#FFFFFF");
            ViewGroup.LayoutParams layoutParams2 = getTv().getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.gravity = 8388611;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getTv(), layoutParams);
            startCountDown(0L, 1000 * jOptLong, false);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveExpoundCardGXCountDownView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_bytedance_locallife_live_dsl_view_LiveExpoundCardGXCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LiveExpoundCardGXCountDownView liveExpoundCardGXCountDownView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(liveExpoundCardGXCountDownView.com_bytedance_locallife_live_dsl_view_LiveExpoundCardGXCountDownView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, liveExpoundCardGXCountDownView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.dsl.v.liv627", "com_bytedance_locallife_live_dsl_view_LiveExpoundCardGXCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveExpoundCardGXCountDownView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        getTv().setMaxLines(1);
    }
}

package com.ss.android.ugc.aweme.live.dsl.view;

import X.C0XNL;
import X.C2340401Gcd;
import X.C2343121Gh1;
import X.ViewOnAttachStateChangeListenerC952180amD;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.alibaba.gaiax.api.GXICustomViewBindData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class CountDownTextView extends ViewOnAttachStateChangeListenerC952180amD implements GXICustomViewBindData {
    public boolean com_ss_android_ugc_aweme_live_dsl_view_CountDownTextView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.ViewOnAttachStateChangeListenerC952180amD, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_live_dsl_view_CountDownTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // X.ViewOnAttachStateChangeListenerC952180amD
    public void setTv() {
        final Ref.LongRef longRef = new Ref.LongRef();
        long end = getEnd() - C2343121Gh1.LJIIJ();
        longRef.element = end;
        if (end < 0) {
            longRef.element = 0L;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0amE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getTv().setText(this.a.milliSecondsToForceShowHourTime(longRef.element));
            }
        });
        if (longRef.element > 0) {
            ThreadUtils.LIZ(getRunnable());
            ThreadUtils.LIZJ(1000L, getRunnable());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountDownTextView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.alibaba.gaiax.api.GXICustomViewBindData, com.alibaba.gaiax.render.view.GXIViewBindData
    public void onBindData(JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object objOpt = null;
        if (jSONObject != null) {
            try {
                objOpt = jSONObject.opt("value");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.dsl.v.CountDownTextView", "obid", "java/lang/Exception", ProfileManager.VERSION);
                C2340401Gcd.LIZ("live_life_dsl_shelf_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-84"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                return;
            }
        }
        if ((objOpt instanceof JSONObject) && (jSONObject2 = (JSONObject) objOpt) != null) {
            long jOptLong = jSONObject2.optLong("current", 0L);
            long jOptLong2 = jSONObject2.optLong("end", 0L);
            boolean zOptBoolean = jSONObject2.optBoolean("is_fit_format_length", false);
            setTextColor(jSONObject2.optString("text_color", ""));
            long j = 1000;
            startCountDown(jOptLong * j, jOptLong2 * j, zOptBoolean);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountDownTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_ss_android_ugc_aweme_live_dsl_view_CountDownTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(CountDownTextView countDownTextView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(countDownTextView.com_ss_android_ugc_aweme_live_dsl_view_CountDownTextView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, countDownTextView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.dsl.v.CountDownTextView", "com_ss_android_ugc_aweme_live_dsl_view_CountDownTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        getTv().setMaxLines(1);
    }
}

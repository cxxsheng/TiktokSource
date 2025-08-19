package com.ss.android.ugc.aweme.familiar.friends_story.card.view;

import X.C0QY6;
import X.C0XNL;
import Y.AConsumerS107S0100000_20;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class Story2VideoTimeView extends DuxTextView {
    public int i;
    public int j;
    public boolean k;
    public final Story2VideoTimeView$mRunnable$1 l;

    public final void LJIJJLI() {
        TimonTransmit.android_view_View_removeCallbacks(this, this.l);
        TimonTransmit.android_view_View_post(this, this.l);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimonTransmit.android_view_View_removeCallbacks(this, this.l);
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.car.v.Story2VideoTimeView", "com_ss_android_ugc_aweme_familiar_friends_story_card_view_Story2VideoTimeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2VideoTimeView$mRunnable$1] */
    public Story2VideoTimeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = true;
        this.l = new Runnable() { // from class: com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2VideoTimeView$mRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Story2VideoTimeView story2VideoTimeView = this.a;
                int i = story2VideoTimeView.j;
                if (i < 0) {
                    TimonTransmit.android_view_View_removeCallbacks(story2VideoTimeView, this);
                    return;
                }
                Observable.just(C0QY6.LIZ(i)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this.a, 118), 17));
                TimonTransmit.android_view_View_postDelayed(this.a, this, 1000L);
                Story2VideoTimeView story2VideoTimeView2 = this.a;
                story2VideoTimeView2.j -= 1000;
            }
        };
        setTypeface(Typeface.defaultFromStyle(1));
    }
}

package com.ss.android.ugc.aweme.feed.ui;

import X.C0BNF;
import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CountdownTextView extends DmtTextView {
    public C0BNF a;
    public String b;
    public int c;
    public long d;
    public long e;
    public Function0<Unit> f;
    public Disposable g;
    public final Lazy h;

    public static /* synthetic */ void getCountdownStrategy$annotations() {
    }

    public final String getCountdownFormat() {
        return this.b;
    }

    public final int getCountdownStrategy() {
        return this.c;
    }

    public final C0BNF getCountdownTimer() {
        return this.a;
    }

    private final Observer<Long> getTimerObserver() {
        return (Observer) this.h.getValue();
    }

    public final void LJJ() {
        ComponentActivity componentActivity;
        C0BNF c0bnf;
        MutableLiveData mutableLiveData;
        int i = this.c;
        if (i != 0) {
            if (i == 1) {
                this.g = null;
                return;
            }
            return;
        }
        C0BNF c0bnf2 = this.a;
        if (c0bnf2 != null) {
            CallbackContextCarrier.captureAndSet(c0bnf2);
            c0bnf2.start();
        }
        Context context = getContext();
        if (!(context instanceof FragmentActivity) || (componentActivity = (ComponentActivity) context) == null || (c0bnf = this.a) == null || (mutableLiveData = c0bnf.LIZJ) == null) {
            return;
        }
        mutableLiveData.observe(componentActivity, getTimerObserver());
    }

    public final void setCountdownStrategy(int i) {
        this.c = i;
    }

    public final void setCountdownTimer(C0BNF c0bnf) {
        this.a = c0bnf;
    }

    public final void setCountdownFormat(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void LJJI(long j) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        long hours = timeUnit.toHours(j);
        long minutes = timeUnit.toMinutes(j);
        long j2 = 60;
        String str = String.format(this.b, Arrays.copyOf(new Object[]{Long.valueOf(hours), Long.valueOf(minutes % j2), Long.valueOf(j % j2)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        setText(str);
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.CountdownTextView", "com_ss_android_ugc_aweme_feed_ui_CountdownTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CountdownTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIL(long j, Function0 function0) {
        MutableLiveData mutableLiveData;
        Disposable disposable;
        Disposable disposable2;
        int i = this.c;
        if (i != 0) {
            if (i == 1 && (disposable = this.g) != null && !disposable.isDisposed() && (disposable2 = this.g) != null) {
                disposable2.dispose();
            }
        } else {
            C0BNF c0bnf = this.a;
            if (c0bnf != null && (mutableLiveData = c0bnf.LIZJ) != null) {
                mutableLiveData.removeObserver(getTimerObserver());
            }
            C0BNF c0bnf2 = this.a;
            if (c0bnf2 != null) {
                c0bnf2.cancel();
            }
        }
        this.d = j;
        this.e = 500L;
        this.f = function0;
        this.c = 0;
        this.a = new C0BNF(this.d, this.e, this.f);
        LJJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountdownTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "%1$02d:%2$02d:%3$02d";
        this.e = 1L;
        this.h = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS837S0100000_6(this, 295));
    }
}

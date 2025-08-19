package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.conditions;

import X.C0ME3;
import X.C1B5I;
import X.C1FRO;
import com.ss.android.ugc.aweme.ml.video.channel.api.SessionPlayScene;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar.MLTopTabPinComponent;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes47.dex */
public final class PlayTimeCondition extends C1FRO {
    public final long b;
    public CountDownTimer c;
    public boolean d;

    @Override // X.C1FRO
    public final void LIZIZ() {
        CountDownTimer countDownTimer = this.c;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.c = null;
    }

    @Override // X.C1FRO
    public final void LIZJ() {
        this.d = false;
        this.c = new CountDownTimer(this.b, 1000L, new CountDownTimer.CountDownTimerListener() { // from class: X.1FRR
            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onStart() {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onTick(long j) {
            }

            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
            public final void onFinish() {
                this.a.LIZ();
                this.a.c = null;
            }
        });
    }

    @Override // X.C1FRO
    public final void LJ(C0ME3 archContext) {
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        archContext.WE0(Reflection.getOrCreateKotlinClass(C1B5I.class), archContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS934S0100000_50(this, 178));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayTimeCondition(long j, MLTopTabPinComponent component) {
        super(component);
        Intrinsics.checkNotNullParameter(component, "component");
        this.b = j;
        SessionPlayScene sessionPlayScene = SessionPlayScene.OUT_FLOW;
    }
}

package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity;

import X.C07U3;
import X.InterfaceC1632220sT3;
import Y.AActionS609S0100000_51;
import Y.AConsumerS138S0100000_51;
import Y.AObjectS186S0100000_51;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PaidCountDownTimerAbility implements C07U3 {
    public final IPaidSceneScope a;
    public int b;
    public Function0<Unit> c;
    public Disposable d;
    public boolean e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        release();
    }

    @Override // X.C07U3
    public final void reset() {
        release();
    }

    public final void LIZIZ() {
        this.e = false;
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
    }

    public final void release() {
        this.b = -1;
        this.c = null;
        LIZIZ();
    }

    public final void LIZ() {
        if (this.b >= 0 && !this.e && this.c != null) {
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
            }
            this.d = Observable.timer(1L, TimeUnit.SECONDS).repeatUntil(new InterfaceC1632220sT3() { // from class: X.1HTY
                @Override // X.InterfaceC1632220sT3
                public final boolean getAsBoolean() {
                    if (this.a.b < 0) {
                        return true;
                    }
                    return false;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 123), 26), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 124), 26), new AActionS609S0100000_51(this, 8));
            this.e = true;
        }
    }

    public PaidCountDownTimerAbility(IPaidSceneScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = -1;
    }

    @Override // X.C07U3
    public final void Bf0(int i, Function0<Unit> endTask) {
        ILivePlayerClient iLivePlayerClientInvoke;
        ILivePlayerClient iLivePlayerClientInvoke2;
        IRoomEventHub eventHub;
        Intrinsics.checkNotNullParameter(endTask, "endTask");
        release();
        this.b = i;
        this.c = endTask;
        Function0<ILivePlayerClient> playerClient = this.a.getPaidScopeDataProvider().getPlayerClient();
        if (playerClient != null && (iLivePlayerClientInvoke2 = playerClient.invoke()) != null && (eventHub = iLivePlayerClientInvoke2.getEventHub()) != null) {
            eventHub.getStopped().observe(this.a.getPaidScopeDataProvider().LIZ(), new AObjectS186S0100000_51(this, 3));
            eventHub.getPlaying().observe(this.a.getPaidScopeDataProvider().LIZ(), new AObjectS186S0100000_51(this, 4));
            eventHub.getReleased().observe(this.a.getPaidScopeDataProvider().LIZ(), new AObjectS186S0100000_51(this, 5));
        }
        Function0<ILivePlayerClient> playerClient2 = this.a.getPaidScopeDataProvider().getPlayerClient();
        if (playerClient2 != null && (iLivePlayerClientInvoke = playerClient2.invoke()) != null && iLivePlayerClientInvoke.isPlaying()) {
            LIZ();
        }
    }
}

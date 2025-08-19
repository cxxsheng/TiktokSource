package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity;

import X.C07U3;
import X.InterfaceC1632220sT3;
import Y.AActionS609S0100000_51;
import Y.AConsumerS138S0100000_51;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.privilegeclarity.PaidReplayCountDownTimerAbility;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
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
public final class PaidReplayCountDownTimerAbility implements C07U3 {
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

    public final void release() {
        this.b = -1;
        this.c = null;
        this.e = false;
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
    }

    public final void LIZ() {
        if (this.b >= 0 && !this.e && this.c != null) {
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
            }
            this.d = Observable.timer(1L, TimeUnit.SECONDS).repeatUntil(new InterfaceC1632220sT3() { // from class: X.1HTX
                @Override // X.InterfaceC1632220sT3
                public final boolean getAsBoolean() {
                    if (this.a.b < 0) {
                        return true;
                    }
                    return false;
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 125), 27), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 126), 27), new AActionS609S0100000_51(this, 9));
            this.e = true;
        }
    }

    public PaidReplayCountDownTimerAbility(IPaidSceneScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = -1;
    }

    @Override // X.C07U3
    public final void Bf0(int i, Function0<Unit> endTask) {
        Intrinsics.checkNotNullParameter(endTask, "endTask");
        release();
        this.b = i;
        this.c = endTask;
        VideoContext videoContext = this.a.getPaidScopeDataProvider().getVideoContext();
        if (videoContext != null) {
            videoContext.registerVideoPlayListener(new IVideoPlayListener.Stub() { // from class: X.1HTW
                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                    this.a.LIZ();
                }

                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                    this.a.release();
                }

                @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
                public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                    PaidReplayCountDownTimerAbility paidReplayCountDownTimerAbility = this.a;
                    paidReplayCountDownTimerAbility.e = false;
                    Disposable disposable = paidReplayCountDownTimerAbility.d;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    paidReplayCountDownTimerAbility.d = null;
                }
            });
        }
        VideoContext videoContext2 = this.a.getPaidScopeDataProvider().getVideoContext();
        if (videoContext2 != null && videoContext2.isPlaying()) {
            LIZ();
        }
    }
}

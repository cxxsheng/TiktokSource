package com.bytedance.android.livesdk.lottie;

import X.C2236471CYo;
import X.C2240021Cf7;
import X.C775710UOg;
import com.bytedance.android.live.lottie.ILottieService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

/* loaded from: classes44.dex */
public class LottieService implements ILottieService {
    public LottieService() {
        ServiceManager.registerService(ILottieService.class, this);
    }

    @Override // com.bytedance.android.live.lottie.ILottieService
    public void finishLottieAnimation() {
        RxBus.LIZJ().LIZ(new C775710UOg());
    }

    @Override // com.bytedance.android.live.lottie.ILottieService
    public Observable<Integer> tryStartLottieAnimation(final long j, final boolean z) {
        return Observable.create(new ObservableOnSubscribe() { // from class: X.1Cf8
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                this.LIZ.lambda$tryStartLottieAnimation$0(j, z, observableEmitter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$tryStartLottieAnimation$0(long j, boolean z, ObservableEmitter observableEmitter) {
        RxBus.LIZJ().LIZ(new C2236471CYo(j, z, new C2240021Cf7(observableEmitter)));
    }
}

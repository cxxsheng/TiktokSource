package com.bytedance.livesdk.live.impl.hybrid.lite;

import X.C1303270juU;
import Y.AConsumerS115S0100000_28;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LiveHybridContextForMira extends C1303270juU {
    public final ILiveOuterService LIZ = LiveOuterService.LLLLLLIL();

    @Override // X.C1303270juU
    public final boolean LIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.C1303270juU
    public final void LIZIZ(final Function0<Unit> success, final Function1<? super Throwable, Unit> failed) {
        Observable<T> observableSubscribeOn;
        Observable observableObserveOn;
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(failed, "failed");
        BehaviorSubject behaviorSubjectLLILLIZIL = this.LIZ.LLILLIZIL(Boolean.FALSE);
        if (behaviorSubjectLLILLIZIL != null && (observableSubscribeOn = behaviorSubjectLLILLIZIL.subscribeOn(Schedulers.io())) != 0 && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new Function1<Boolean, Unit>() { // from class: com.bytedance.livesdk.live.impl.hybrid.lite.LiveHybridContextForMira$loadLivePlugin$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    if (bool.booleanValue()) {
                        success.invoke();
                    } else {
                        failed.invoke(new Throwable("getLiveInitObservable return false"));
                    }
                    return Unit.INSTANCE;
                }
            }, 13), new AConsumerS115S0100000_28((Function1) failed, 13));
        }
    }
}

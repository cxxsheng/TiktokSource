package com.ss.android.ugc.aweme.tools.infini.tag;

import X.C0T0N;
import X.C2318551FiU;
import X.C2330461G4b;
import X.C2330501G4f;
import Y.AConsumerS104S0100000_17;
import com.ss.android.ugc.aweme.tag.datasource.TagPanelDataCenter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniTagPanelNetwork {
    public final TagPanelDataCenter LIZ = new TagPanelDataCenter();
    public final CompositeDisposable LIZIZ = new CompositeDisposable();
    public Disposable LIZJ;

    public final void LIZ(boolean z, C2330501G4f userListRequestCallback) {
        Intrinsics.checkNotNullParameter(userListRequestCallback, "userListRequestCallback");
        this.LIZIZ.add(this.LIZ.LIZ(z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(userListRequestCallback, (C0T0N<C2318551FiU>) 688), 24), new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(userListRequestCallback, (C0T0N<C2318551FiU>) 689), 24)));
    }

    public final void LIZJ(String keyword, boolean z, C2330461G4b callback) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Disposable disposable2 = this.LIZJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LIZJ) != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = this.LIZ.LIZJ(keyword, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(callback, (C0T0N<C2318551FiU>) 692), 24), new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(callback, (C0T0N<C2318551FiU>) 693), 24));
        this.LIZJ = disposableSubscribe;
        CompositeDisposable compositeDisposable = this.LIZIZ;
        Intrinsics.checkNotNull(disposableSubscribe);
        compositeDisposable.add(disposableSubscribe);
    }

    public final void LIZIZ(String keyword, String recommendStrategy, String currentFrameUri, C0T0N<C2318551FiU> requestCallback) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(recommendStrategy, "recommendStrategy");
        Intrinsics.checkNotNullParameter(currentFrameUri, "currentFrameUri");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        this.LIZIZ.add(this.LIZ.LIZIZ(keyword, recommendStrategy, currentFrameUri).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(requestCallback, (C0T0N<C2318551FiU>) 690), 24), new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(requestCallback, (C0T0N<C2318551FiU>) 691), 24)));
    }
}

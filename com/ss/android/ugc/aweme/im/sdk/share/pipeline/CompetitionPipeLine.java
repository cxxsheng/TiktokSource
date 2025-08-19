package com.ss.android.ugc.aweme.im.sdk.share.pipeline;

import X.C1847130y3g;
import X.C559630LqQ;
import X.InterfaceC2397151Ily;
import Y.AConsumerS123S0100000_36;
import Y.AOSubscribeS198S0300000_36;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.CompetitionPipeLine;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class CompetitionPipeLine<INPUT, OUTPUT> implements InterfaceC2397151Ily<INPUT, OUTPUT> {
    public final List<InterfaceC2397151Ily<INPUT, OUTPUT>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public CompetitionPipeLine(List<? extends InterfaceC2397151Ily<INPUT, OUTPUT>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = list;
        if (((ArrayList) list).isEmpty()) {
            C559630LqQ.LJFF("list is empty", false, false, false, 14);
        }
    }

    @Override // X.InterfaceC2397151Ily
    public final Observable<OUTPUT> LIZ(INPUT input, C1847130y3g shareContext) {
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Observable<OUTPUT> observableCreate = Observable.create(new AOSubscribeS198S0300000_36(this, input, shareContext, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public final void LIZIZ(final ObservableEmitter<OUTPUT> observableEmitter, final int i, final INPUT input, final C1847130y3g c1847130y3g) {
        if (observableEmitter.isDisposed()) {
            return;
        }
        if (i == this.LIZ.size()) {
            observableEmitter.onError(new RuntimeException("no result"));
        } else {
            this.LIZ.get(i).LIZ(input, c1847130y3g).doOnNext(new AConsumerS123S0100000_36((Function1) new ALambdaS896S0100000_12((ObservableEmitter) observableEmitter, (ObservableEmitter<ShelfCardInfo>) 468), 71)).doFinally(new Action(this) { // from class: X.0yET
                public final /* synthetic */ CompetitionPipeLine<INPUT, OUTPUT> a;

                {
                    this.a = this;
                }

                @Override // io.reactivex.functions.Action
                public final void run() {
                    this.a.LIZIZ(observableEmitter, i + 1, input, c1847130y3g);
                }
            }).doOnError(new AConsumerS123S0100000_36((Function1) new ALambdaS896S0100000_12((ObservableEmitter) observableEmitter, (ObservableEmitter<ShelfCardInfo>) 469), 71)).subscribe();
        }
    }
}

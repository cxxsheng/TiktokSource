package com.ss.android.ugc.aweme.publish.dataprefetch.task;

import X.AbstractC758520TiR;
import X.AbstractC758560TiV;
import X.AbstractC758630Tic;
import X.C0GHI;
import Y.AConsumerS105S0100000_18;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishPreConfigTask extends AbstractC758560TiV<AbstractC758630Tic> {
    @Override // X.AbstractC758560TiV
    public final boolean LIZ() {
        return true;
    }

    @Override // X.AbstractC758560TiV
    public final void LIZIZ(CreationData creationData, List<String> changedPacks, List<String> nleChangedPacks) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(changedPacks, "changedPacks");
        Intrinsics.checkNotNullParameter(nleChangedPacks, "nleChangedPacks");
    }

    @Override // X.AbstractC758560TiV
    public final Set<String> LJ() {
        return SetsKt__SetsKt.hashSetOf("FIRST_FRAME");
    }

    @Override // X.AbstractC758560TiV
    public final Disposable LIZLLL(CreationData creationData, AbstractC758520TiR event) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(event, "event");
        ToolsLogUtil.i(C0GHI.LIZIZ, "PublishPreConfigTask startTask");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Disposable disposableSubscribe = Observable.timer(500L, timeUnit).observeOn(Schedulers.io()).doOnNext(new AConsumerS105S0100000_18((Function1) AFLambdaS371S0000000_16.get$arr$(143), 13)).delay(500L, timeUnit).doOnNext(new AConsumerS105S0100000_18((Function1) new ALambdaS900S0100000_16(creationData, 347), 13)).subscribe();
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}

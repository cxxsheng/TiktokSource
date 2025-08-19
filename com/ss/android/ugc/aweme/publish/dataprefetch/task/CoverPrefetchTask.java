package com.ss.android.ugc.aweme.publish.dataprefetch.task;

import X.AbstractC758520TiR;
import X.AbstractC758560TiV;
import X.C1783510wP4;
import X.C758240Thz;
import X.C758370TiC;
import X.C758530TiS;
import X.C758570TiW;
import X.C758600TiZ;
import X.C758640Tid;
import Y.AConsumerS105S0100000_18;
import Y.AOSubscribeS367S0200000_18;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.PublishDataCoverPrefetchParamsSwitch;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CoverPrefetchTask extends AbstractC758560TiV<C758570TiW> {
    public final C758570TiW LJ;
    public final C758370TiC LJFF;

    @Override // X.AbstractC758560TiV
    public final boolean LIZ() {
        return true;
    }

    @Override // X.AbstractC758560TiV
    public final Set<String> LJ() {
        return SetsKt__SetsKt.hashSetOf("FIRST_FRAME", "CLICK_PUBLISH");
    }

    public CoverPrefetchTask() {
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.LJ = new C758570TiW(mapSynchronizedMap);
        C1783510wP4 c1783510wP4 = C758640Tid.LIZ;
        this.LJFF = new C758370TiC("CoverPrefetchTask");
    }

    @Override // X.AbstractC758560TiV
    public final Disposable LIZLLL(CreationData creationData, AbstractC758520TiR event) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(event, "event");
        Observable observableCreate = Observable.create(new AOSubscribeS367S0200000_18(this, creationData, 0));
        if (Intrinsics.areEqual(event, C758530TiS.LIZIZ)) {
            observableCreate = observableCreate.delay(PublishDataCoverPrefetchParamsSwitch.LIZ().getFirstFrameDelayTime(), TimeUnit.MILLISECONDS);
        }
        Disposable disposableSubscribe = observableCreate.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 75), 11), new AConsumerS105S0100000_18((Function1) AFLambdaS375S0000000_18.get$arr$(34), 11));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.AbstractC758560TiV
    public final void LIZIZ(CreationData creationData, List<String> changedPacks, List<String> nleChangedPacks) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(changedPacks, "changedPacks");
        Intrinsics.checkNotNullParameter(nleChangedPacks, "nleChangedPacks");
        for (String str : changedPacks) {
            C758240Thz c758240Thz = this.LJ.LIZ.get(str);
            if (c758240Thz == null) {
                this.LJ.LIZ.put(str, new C758240Thz(true, 1));
            } else {
                c758240Thz.LIZIZ = true;
            }
            C758370TiC c758370TiC = this.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mark ");
            sb.append(str);
            sb.append(" dirty");
            c758370TiC.LIZ(StringBuilderCache.release(sb));
        }
        LIZJ(new C758600TiZ(this.LJ));
    }
}

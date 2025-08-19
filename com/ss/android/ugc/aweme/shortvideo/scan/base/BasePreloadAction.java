package com.ss.android.ugc.aweme.shortvideo.scan.base;

import X.C0RN7;
import X.C1F9G;
import X.C423120Gbj;
import X.C620802Nn;
import X.InterfaceC698820RMn;
import X.InterfaceC699930RQu;
import Y.AActionS608S0100000_50;
import Y.AConsumerS137S0100000_50;
import Y.AOSubscribeS785S0100000_50;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.ReplaySubject;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BasePreloadAction<T> implements InterfaceC698820RMn<T> {
    public ReplaySubject<T> LIZ;
    public Disposable LIZIZ;
    public Function1<? super T, Unit> LIZJ;
    public Function1<? super Throwable, Unit> LIZLLL;
    public ObservableEmitter<T> LJ;

    @Override // X.InterfaceC698820RMn
    public abstract boolean LIZ();

    public final void LIZJ() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C1F9G) this).LJIIIIZZ);
        sb.append(" preload enter..");
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        this.LIZ = ReplaySubject.create();
        this.LIZIZ = Observable.create(new AOSubscribeS785S0100000_50(this, 1)).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 221), 43), new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 222), 43));
    }

    @Override // X.InterfaceC698820RMn
    public final Observable<T> load() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        C1F9G c1f9g = (C1F9G) this;
        sb.append(c1f9g.LJIIIIZZ);
        sb.append(" load enter..");
        interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
        if (LIZ()) {
            InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1f9g.LJIIIIZZ);
            sb2.append(" load replay");
            interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
            ReplaySubject<T> replaySubject = this.LIZ;
            Intrinsics.checkNotNull(replaySubject);
            return replaySubject;
        }
        this.LIZ = ReplaySubject.create();
        Observable<T> observableDoOnDispose = Observable.create(new AOSubscribeS785S0100000_50(this, 0)).doOnNext(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 219), 43)).doOnError(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 220), 43)).doOnDispose(new AActionS608S0100000_50(this, 4));
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }

    public final void LIZIZ(final ObservableEmitter<T> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        this.LJ = emitter;
        Function1<T, Unit> function1 = new Function1<T, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.base.BasePreloadAction$execute$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(final Object obj) {
                final ObservableEmitter<T> observableEmitter = emitter;
                C620802Nn.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.scan.base.BasePreloadAction$execute$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ObservableEmitter<T> observableEmitter2 = observableEmitter;
                        T t2 = obj;
                        Intrinsics.checkNotNull(t2);
                        observableEmitter2.onNext(t2);
                        observableEmitter.onComplete();
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        };
        ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(emitter, (ObservableEmitter<C423120Gbj>) 564);
        final C1F9G c1f9g = (C1F9G) this;
        c1f9g.LIZJ = function1;
        c1f9g.LIZLLL = aLambdaS893S0100000_9;
        c1f9g.LJI.d("fetchBEFViewSticker");
        c1f9g.LJII.config();
        c1f9g.LJFF.LIZ(CollectionsKt__CollectionsJVMKt.listOf(C0RN7.LIZ.LJIILL()), null, new IFetchEffectListByIdsListener() { // from class: X.1F9E
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                c1f9g.LIZLLL(exceptionResult, "fetch befview effect failed 2");
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) {
                EffectListResponse effectListResponse2 = effectListResponse;
                if (effectListResponse2 != null && effectListResponse2.getData().size() == 1) {
                    ThreadExtensionKt.LIZIZ(new ALambdaS575S0200000_50(c1f9g, effectListResponse2.getData().get(0), 54));
                } else {
                    c1f9g.LIZLLL(new ExceptionResult(90001), "fetch befview effect failed 1");
                }
            }
        });
    }
}

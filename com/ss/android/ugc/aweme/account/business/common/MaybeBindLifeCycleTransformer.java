package com.ss.android.ugc.aweme.account.business.common;

import X.InterfaceC1632170sSy;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeTakeUntilPublisher;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MaybeBindLifeCycleTransformer<T> implements InterfaceC1632170sSy<T, T>, ByteXGenericLifecycleObserver {
    public final BehaviorSubject<Integer> a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            disposeRequest();
        }
    }

    public MaybeBindLifeCycleTransformer() {
        BehaviorSubject<Integer> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.a = behaviorSubjectCreate;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void disposeRequest() {
        this.a.onNext(1);
    }

    @Override // X.InterfaceC1632170sSy
    public final MaybeSource<T> LIZJ(Maybe<T> upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        BehaviorSubject<Integer> behaviorSubject = this.a;
        final MaybeBindLifeCycleTransformer$apply$1 maybeBindLifeCycleTransformer$apply$1 = (MaybeBindLifeCycleTransformer$apply$1) new Function1<Integer, Boolean>() { // from class: com.ss.android.ugc.aweme.account.business.common.MaybeBindLifeCycleTransformer$apply$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                Integer it = num;
                Intrinsics.checkNotNullParameter(it, "it");
                boolean z = true;
                if (it.intValue() != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Flowable<Integer> flowable = behaviorSubject.skipWhile(new Predicate(maybeBindLifeCycleTransformer$apply$1) { // from class: X.0VL3
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(maybeBindLifeCycleTransformer$apply$1, "function");
                this.a = maybeBindLifeCycleTransformer$apply$1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).toFlowable(BackpressureStrategy.MISSING);
        upstream.getClass();
        ObjectHelper.requireNonNull(flowable, "other is null");
        return new MaybeTakeUntilPublisher(upstream, flowable);
    }
}

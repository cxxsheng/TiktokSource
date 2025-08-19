package io.reactivex.internal.operators.flowable;

import X.AbstractC1632210sT2;
import X.C19882812k3;
import X.InterfaceC1631510sRu;
import io.reactivex.Flowable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;

/* loaded from: classes27.dex */
public final class FlowableOnErrorReturn<T> extends AbstractC1632210sT2<T, T> {
    public final Function<? super Throwable, ? extends T> c;

    public static final class OnErrorReturnSubscriber<T> extends SinglePostCompleteSubscriber<T, T> {
        public static final long serialVersionUID = -3740826063558713822L;
        public final Function<? super Throwable, ? extends T> valueSupplier;

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, X.InterfaceC1631510sRu
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, X.InterfaceC1631510sRu
        public void onNext(T t2) {
            this.produced++;
            this.downstream.onNext(t2);
        }

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, X.InterfaceC1631510sRu
        public void onError(Throwable th) throws Throwable {
            try {
                T tApply = this.valueSupplier.apply(th);
                ObjectHelper.requireNonNull(tApply, "The valueSupplier returned a null value");
                complete(tApply);
            } catch (Throwable th2) {
                C19882812k3.LIZ(th2);
                this.downstream.onError(new CompositeException(th, th2));
            }
        }

        public OnErrorReturnSubscriber(InterfaceC1631510sRu<? super T> interfaceC1631510sRu, Function<? super Throwable, ? extends T> function) {
            super(interfaceC1631510sRu);
            this.valueSupplier = function;
        }
    }

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super T> interfaceC1631510sRu) {
        this.b.LJJIJIL(new OnErrorReturnSubscriber(interfaceC1631510sRu, this.c));
    }

    public FlowableOnErrorReturn(Flowable<T> flowable, Function<? super Throwable, ? extends T> function) {
        super(flowable);
        this.c = function;
    }
}

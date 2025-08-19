package io.reactivex.internal.operators.single;

import io.reactivex.Observable;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;

/* loaded from: classes27.dex */
public final class SingleInternalHelper {
    public static <T> Callable<NoSuchElementException> LIZ() {
        return NoSuchElementCallable.INSTANCE;
    }

    public static <T> Function<SingleSource<? extends T>, Publisher<? extends T>> LIZIZ() {
        return ToFlowable.INSTANCE;
    }

    public static <T> Function<SingleSource<? extends T>, Observable<? extends T>> LIZJ() {
        return ToObservable.INSTANCE;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class NoSuchElementCallable implements Callable<NoSuchElementException> {
        public static final /* synthetic */ NoSuchElementCallable[] $VALUES;
        public static final NoSuchElementCallable INSTANCE;

        static {
            NoSuchElementCallable noSuchElementCallable = new NoSuchElementCallable();
            INSTANCE = noSuchElementCallable;
            $VALUES = new NoSuchElementCallable[]{noSuchElementCallable};
        }

        public static NoSuchElementCallable[] values() {
            return (NoSuchElementCallable[]) $VALUES.clone();
        }

        @Override // java.util.concurrent.Callable
        public NoSuchElementException call() {
            return new NoSuchElementException();
        }

        public static NoSuchElementCallable valueOf(String str) {
            return (NoSuchElementCallable) Enum.valueOf(NoSuchElementCallable.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ToFlowable implements Function<SingleSource, Publisher> {
        public static final /* synthetic */ ToFlowable[] $VALUES;
        public static final ToFlowable INSTANCE;

        static {
            ToFlowable toFlowable = new ToFlowable();
            INSTANCE = toFlowable;
            $VALUES = new ToFlowable[]{toFlowable};
        }

        public static ToFlowable[] values() {
            return (ToFlowable[]) $VALUES.clone();
        }

        public static ToFlowable valueOf(String str) {
            return (ToFlowable) Enum.valueOf(ToFlowable.class, str);
        }

        @Override // io.reactivex.functions.Function
        public Publisher apply(SingleSource singleSource) {
            return new SingleToFlowable(singleSource);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ToObservable implements Function<SingleSource, Observable> {
        public static final /* synthetic */ ToObservable[] $VALUES;
        public static final ToObservable INSTANCE;

        static {
            ToObservable toObservable = new ToObservable();
            INSTANCE = toObservable;
            $VALUES = new ToObservable[]{toObservable};
        }

        public static ToObservable[] values() {
            return (ToObservable[]) $VALUES.clone();
        }

        public static ToObservable valueOf(String str) {
            return (ToObservable) Enum.valueOf(ToObservable.class, str);
        }

        @Override // io.reactivex.functions.Function
        public Observable apply(SingleSource singleSource) {
            return new SingleToObservable(singleSource);
        }
    }
}

package com.ss.android.ugc.aweme.comment.list.event;

import X.C894803Ux;
import X.InterfaceC1043340d9F;
import X.InterfaceC1043530d9Y;
import androidx.core.util.Consumer;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CustomEventDispatcherKt {
    public static final <T extends InterfaceC1043340d9F> void LIZ(InterfaceC1043530d9Y interfaceC1043530d9Y, Class<T> clazz, final Consumer<T> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1043530d9Y, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(observer, "observer");
        interfaceC1043530d9Y.LIZJ(clazz, new Consumer() { // from class: X.0Yd5
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Consumer<T> consumer = observer;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt.observe");
                consumer.accept(obj);
            }
        });
    }

    public static final <T extends InterfaceC1043340d9F> void LIZIZ(InterfaceC1043530d9Y interfaceC1043530d9Y, Class<T> clazz, LifecycleOwner lifecycleOwner, final Consumer<T> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1043530d9Y, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Consumer<InterfaceC1043340d9F> consumer = new Consumer() { // from class: X.0Yd6
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Consumer<T> consumer2 = observer;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt.observeEventAutoRemove");
                consumer2.accept(obj);
            }
        };
        interfaceC1043530d9Y.LIZJ(clazz, consumer);
        lifecycleOwner.getLifecycle().addObserver(new C894803Ux(lifecycleOwner, new ALambdaS298S0300000_24(interfaceC1043530d9Y, (InterfaceC1043530d9Y) clazz, (Consumer) consumer, (Consumer<InterfaceC1043340d9F>) 10)));
    }
}

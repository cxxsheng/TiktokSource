package com.bytedance.live.datacontext;

import com.bytedance.live.datacontext.EventMember;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T] */
/* loaded from: classes27.dex */
public /* synthetic */ class EventMember$eventObservable$1$1<T> extends FunctionReferenceImpl implements Function1<T, Observable<T>> {
    public EventMember$eventObservable$1$1(Object obj) {
        super(1, obj, EventMember.InterceptorSet.class, "filterEventAsync", "filterEventAsync(Ljava/lang/Object;)Lio/reactivex/Observable;", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke((EventMember$eventObservable$1$1<T>) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Observable<T> invoke(T p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((EventMember.InterceptorSet) this.receiver).LIZJ(p0);
    }
}

package io.reactivex.internal.operators.flowable;

import io.reactivex.functions.Consumer;
import org.reactivestreams.Subscription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class FlowableInternalHelper$RequestMax implements Consumer<Subscription> {
    public static final /* synthetic */ FlowableInternalHelper$RequestMax[] $VALUES;
    public static final FlowableInternalHelper$RequestMax INSTANCE;

    static {
        FlowableInternalHelper$RequestMax flowableInternalHelper$RequestMax = new FlowableInternalHelper$RequestMax();
        INSTANCE = flowableInternalHelper$RequestMax;
        $VALUES = new FlowableInternalHelper$RequestMax[]{flowableInternalHelper$RequestMax};
    }

    public static FlowableInternalHelper$RequestMax[] values() {
        return (FlowableInternalHelper$RequestMax[]) $VALUES.clone();
    }

    public static FlowableInternalHelper$RequestMax valueOf(String str) {
        return (FlowableInternalHelper$RequestMax) Enum.valueOf(FlowableInternalHelper$RequestMax.class, str);
    }

    @Override // io.reactivex.functions.Consumer
    public void accept(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }
}

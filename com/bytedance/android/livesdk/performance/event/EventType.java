package com.bytedance.android.livesdk.performance.event;

import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public abstract class EventType<T> {
    public static final Lazy<List<EventType<? extends Object>>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(29));
    public static final Lazy<HashMap<String, EventType<?>>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(30));
    public final String LIZ;

    public EventType(String str) {
        this.LIZ = str;
    }
}

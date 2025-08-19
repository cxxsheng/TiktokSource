package com.bytedance.ies.ugc.nunki.impl.feature;

import X.C969470bE6;
import X.InterfaceC20963083a;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

/* loaded from: classes36.dex */
public final class NunkiFeaturePool {
    public final ConcurrentHashMap<String, C969470bE6> LIZ = new ConcurrentHashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(78));
    public final ArrayList<InterfaceC20963083a> LIZJ = new ArrayList<>();
    public final ReentrantReadWriteLock LIZLLL = new ReentrantReadWriteLock();
}

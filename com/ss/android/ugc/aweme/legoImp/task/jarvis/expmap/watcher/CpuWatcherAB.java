package com.ss.android.ugc.aweme.legoImp.task.jarvis.expmap.watcher;

import X.C20162113o0;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("cpu_watcher_ab")
/* loaded from: classes36.dex */
public final class CpuWatcherAB {

    @Group(isDefault = true, value = "DEFAULT")
    public static final C20162113o0 LIZ = new C20162113o0();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(586));

    public static C20162113o0 LIZ() {
        return (C20162113o0) LIZIZ.getValue();
    }
}

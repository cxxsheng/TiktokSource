package com.bytedance.pitaya.api;

import com.bytedance.pitaya.api.mutilinstance.DelegateCoreProvider;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PitayaCoreFactory implements ReflectionCall {
    public static final PitayaCoreFactory INSTANCE = new PitayaCoreFactory();
    public static final CoreProvider provider = DelegateCoreProvider.INSTANCE;

    public final CoreProvider getProvider() {
        return provider;
    }

    @JvmStatic
    public static final IPitayaCore getCore(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return provider.getCore(aid);
    }
}

package com.bytedance.android.xrtc.proxy;

import com.bytedance.android.xrtc.api.proxy.IXrSettingsService;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class XrSettingsService implements IXrSettingsService {
    public static final XrSettingsService LIZ = new XrSettingsService();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(14));

    @Override // com.bytedance.android.xrtc.api.proxy.IXrSettingsService
    public final boolean getValue(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ((Keva) LIZIZ.getValue()).getBoolean(key, z);
    }

    @Override // com.bytedance.android.xrtc.api.proxy.IXrSettingsService
    public final void setValue(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((Keva) LIZIZ.getValue()).storeBoolean(key, z);
    }
}

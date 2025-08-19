package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.bullet.bridge.common.RebindPhoneSucceedMethod;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class bullet_Creator_rebindPhoneSucceed {
    public static final bullet_Creator_rebindPhoneSucceed INSTANCE = new bullet_Creator_rebindPhoneSucceed();

    @JvmStatic
    public static final BridgeMethod create(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new RebindPhoneSucceedMethod(factory);
    }
}

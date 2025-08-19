package com.bytedance.xbridge.cn.gen;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.SendImMessageMethod;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class bullet_Creator_sendMessage {
    public static final bullet_Creator_sendMessage INSTANCE = new bullet_Creator_sendMessage();

    @JvmStatic
    public static final BridgeMethod create(ContextProviderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return new SendImMessageMethod(factory);
    }
}

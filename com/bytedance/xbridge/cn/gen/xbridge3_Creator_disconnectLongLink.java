package com.bytedance.xbridge.cn.gen;

import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.longlink.LiveDisconnectLongLinkMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.JvmStatic;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_disconnectLongLink {
    public static final xbridge3_Creator_disconnectLongLink INSTANCE = new xbridge3_Creator_disconnectLongLink();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new LiveDisconnectLongLinkMethod();
    }
}

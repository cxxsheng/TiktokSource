package com.bytedance.xbridge.cn.gen;

import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.storage.LiveRemoveStorageMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.JvmStatic;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_removeStorage {
    public static final xbridge3_Creator_removeStorage INSTANCE = new xbridge3_Creator_removeStorage();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new LiveRemoveStorageMethod();
    }
}

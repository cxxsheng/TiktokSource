package com.bytedance.xbridge.cn.gen;

import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.storage.LiveSetStorageMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.JvmStatic;

/* loaded from: classes5.dex */
public final class xbridge3_Creator_setStorage {
    public static final xbridge3_Creator_setStorage INSTANCE = new xbridge3_Creator_setStorage();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new LiveSetStorageMethod();
    }
}

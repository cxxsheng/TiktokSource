package com.bytedance.xbridge.cn.gen;

import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.storage.LiveGetStorageMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.JvmStatic;

/* loaded from: classes26.dex */
public final class xbridge3_Creator_getStorage {
    public static final xbridge3_Creator_getStorage INSTANCE = new xbridge3_Creator_getStorage();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new LiveGetStorageMethod();
    }
}

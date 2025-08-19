package com.bytedance.xbridge.cn.gen;

import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.setting.LiveGetClientSettingMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.JvmStatic;

/* loaded from: classes.dex */
public final class xbridge3_Creator_getClientSetting {
    public static final xbridge3_Creator_getClientSetting INSTANCE = new xbridge3_Creator_getClientSetting();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new LiveGetClientSettingMethod();
    }
}

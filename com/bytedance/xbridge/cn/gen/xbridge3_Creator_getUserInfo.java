package com.bytedance.xbridge.cn.gen;

import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.userinfo.LiveGetUserInfoMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import kotlin.jvm.JvmStatic;

/* loaded from: classes48.dex */
public final class xbridge3_Creator_getUserInfo {
    public static final xbridge3_Creator_getUserInfo INSTANCE = new xbridge3_Creator_getUserInfo();

    @JvmStatic
    public static final IDLXBridgeMethod create() {
        return new LiveGetUserInfoMethod();
    }
}

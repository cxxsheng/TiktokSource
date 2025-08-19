package com.bytedance.minigame.merge.appbase.auth.util;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.core.IAppInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpAuthEventHelper {
    public static final BdpAuthEventHelper INSTANCE = new BdpAuthEventHelper();

    public final void reportAuthAlertShow(IAppInfo iAppInfo, String authType) {
        Intrinsics.checkNotNullParameter(authType, "authType");
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_auth_alert_show", iAppInfo);
        builder.kv("auth_type", authType);
        builder.build().flush();
    }

    public final void reportAuthSuccessResult(IAppInfo iAppInfo, String str) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_auth_alert_result", iAppInfo);
        builder.kv("auth_type", str);
        builder.kv("result", "success");
        builder.build().flush();
    }

    public final void reportAuthFailResult(IAppInfo iAppInfo, String str, String str2) {
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_auth_alert_result", iAppInfo);
        builder.kv("auth_type", str);
        builder.kv("fail_type", str2);
        builder.kv("result", "fail");
        builder.build().flush();
    }
}

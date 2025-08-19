package com.bytedance.ies.bullet.kit.web.jsbridge;

import X.InterfaceC1520660pZ7;
import X.InterfaceC1520760pZH;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IWebJsBridgeConfig {
    Map<Authenticator, AuthPriority> addCustomAuthenticator();

    String bridgeScheme();

    Boolean disableAllPermissionCheck(String str);

    List<String> getIgnoreGeckoSafeHost();

    List<String> getProtectedFunc();

    List<String> getPublicFunc();

    List<String> getSafeHost();

    InterfaceC1520760pZH getShouldBlockJsbCallListener();

    Boolean jsBridgeDebug();

    String jsObjectName();

    InterfaceC1520660pZ7 openJsbPermissionValidator();

    IBridgePermissionConfigurator.PermissionCheckingListener permissionCheckingListener();
}

package com.bytedance.ies.bullet.kit.web.export;

import X.InterfaceC1520660pZ7;
import X.InterfaceC1520760pZH;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.web.jsbridge2.IBridgePermissionConfigurator;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public class BaseWebJsBridgeConfig implements IWebJsBridgeConfig {
    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public Map<Authenticator, AuthPriority> addCustomAuthenticator() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public String bridgeScheme() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public Boolean disableAllPermissionCheck(String str) {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public List<String> getIgnoreGeckoSafeHost() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public List<String> getProtectedFunc() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public List<String> getPublicFunc() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public List<String> getSafeHost() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public InterfaceC1520760pZH getShouldBlockJsbCallListener() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public Boolean jsBridgeDebug() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public String jsObjectName() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public InterfaceC1520660pZ7 openJsbPermissionValidator() {
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
    public IBridgePermissionConfigurator.PermissionCheckingListener permissionCheckingListener() {
        return null;
    }
}

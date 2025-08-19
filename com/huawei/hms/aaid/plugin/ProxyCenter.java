package com.huawei.hms.aaid.plugin;

/* loaded from: classes3.dex */
public class ProxyCenter {
    public PushProxy proxy;

    public static class a {
        public static ProxyCenter a = new ProxyCenter();
    }

    public static ProxyCenter getInstance() {
        return a.a;
    }

    public static PushProxy getProxy() {
        return getInstance().proxy;
    }

    public static void register(PushProxy pushProxy) {
        getInstance().proxy = pushProxy;
    }
}

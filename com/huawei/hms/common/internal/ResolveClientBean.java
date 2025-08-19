package com.huawei.hms.common.internal;

/* loaded from: classes3.dex */
public class ResolveClientBean {
    public final int clientKey;
    public final AnyClient mClient;
    public int minSdkVersion;

    public AnyClient getClient() {
        return this.mClient;
    }

    public int hashCode() {
        return this.clientKey;
    }

    public void clientReconnect() {
        this.mClient.connect(this.minSdkVersion, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof ResolveClientBean)) {
            return this.mClient.equals(((ResolveClientBean) obj).mClient);
        }
        return false;
    }

    public ResolveClientBean(AnyClient anyClient, int i) {
        this.mClient = anyClient;
        this.clientKey = Objects.hashCode(anyClient);
        this.minSdkVersion = i;
    }
}

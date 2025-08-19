package com.bytedance.locallife.model.constant;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class SaasHost {
    public static final /* synthetic */ SaasHost[] $VALUES;
    public static final SaasHost AWEME;
    public final String hostName = "aweme";

    public static SaasHost valueOf(String str) {
        return (SaasHost) Enum.valueOf(SaasHost.class, str);
    }

    public static SaasHost[] values() {
        return (SaasHost[]) $VALUES.clone();
    }

    public final String getHostName() {
        return this.hostName;
    }

    static {
        SaasHost saasHost = new SaasHost();
        AWEME = saasHost;
        $VALUES = new SaasHost[]{saasHost};
    }
}

package com.bytedance.frameworks.baselib.network.asynctask;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes41.dex */
public final class NetworkAsyncTaskType {
    public static final /* synthetic */ NetworkAsyncTaskType[] $VALUES;
    public static final NetworkAsyncTaskType NETWORK;

    static {
        NetworkAsyncTaskType networkAsyncTaskType = new NetworkAsyncTaskType();
        NETWORK = networkAsyncTaskType;
        $VALUES = new NetworkAsyncTaskType[]{networkAsyncTaskType};
    }

    public static NetworkAsyncTaskType[] values() {
        return (NetworkAsyncTaskType[]) $VALUES.clone();
    }

    public static NetworkAsyncTaskType valueOf(String str) {
        return (NetworkAsyncTaskType) Enum.valueOf(NetworkAsyncTaskType.class, str);
    }
}

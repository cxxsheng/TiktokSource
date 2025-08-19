package com.minigame.merge.miniapphost.ubasicbase.stark.download.impl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class AdapterType {
    public static final /* synthetic */ AdapterType[] $VALUES;
    public static final AdapterType DEFAULT;
    public final String desc = "默认下载适配器，用downloader";

    public static AdapterType valueOf(String str) {
        return (AdapterType) Enum.valueOf(AdapterType.class, str);
    }

    public static AdapterType[] values() {
        return (AdapterType[]) $VALUES.clone();
    }

    public final String getDesc() {
        return this.desc;
    }

    static {
        AdapterType adapterType = new AdapterType();
        DEFAULT = adapterType;
        $VALUES = new AdapterType[]{adapterType};
    }
}

package com.ss.android.ugc.aweme.net_protector;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NetProtectorEnum {
    public static final /* synthetic */ NetProtectorEnum[] $VALUES;
    public static final NetProtectorEnum FEED;

    static {
        NetProtectorEnum netProtectorEnum = new NetProtectorEnum();
        FEED = netProtectorEnum;
        $VALUES = new NetProtectorEnum[]{netProtectorEnum};
    }

    public static NetProtectorEnum valueOf(String str) {
        return (NetProtectorEnum) Enum.valueOf(NetProtectorEnum.class, str);
    }

    public static NetProtectorEnum[] values() {
        return (NetProtectorEnum[]) $VALUES.clone();
    }
}

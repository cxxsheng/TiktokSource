package com.ss.android.ugc.aweme.bullet.experiments;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class HostLancetType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HostLancetType[] $VALUES;
    public static final HostLancetType BulletLifeCycleLancet;
    public static final HostLancetType MultiPlatformLancet;
    public static final HostLancetType SecLinkLancet;
    public static final HostLancetType SecWebViewLancet;
    public static final HostLancetType WebViewClientLancet;
    public static final HostLancetType WebViewLancet;

    public static EnumEntries<HostLancetType> getEntries() {
        return $ENTRIES;
    }

    public static HostLancetType[] values() {
        return (HostLancetType[]) $VALUES.clone();
    }

    static {
        HostLancetType hostLancetType = new HostLancetType("MultiPlatformLancet", 0);
        MultiPlatformLancet = hostLancetType;
        HostLancetType hostLancetType2 = new HostLancetType("WebViewClientLancet", 1);
        WebViewClientLancet = hostLancetType2;
        HostLancetType hostLancetType3 = new HostLancetType("WebViewLancet", 2);
        WebViewLancet = hostLancetType3;
        HostLancetType hostLancetType4 = new HostLancetType("BulletLifeCycleLancet", 3);
        BulletLifeCycleLancet = hostLancetType4;
        HostLancetType hostLancetType5 = new HostLancetType("SecWebViewLancet", 4);
        SecWebViewLancet = hostLancetType5;
        HostLancetType hostLancetType6 = new HostLancetType("SecLinkLancet", 5);
        SecLinkLancet = hostLancetType6;
        HostLancetType[] hostLancetTypeArr = {hostLancetType, hostLancetType2, hostLancetType3, hostLancetType4, hostLancetType5, hostLancetType6};
        $VALUES = hostLancetTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hostLancetTypeArr);
    }

    public static HostLancetType valueOf(String str) {
        return (HostLancetType) Enum.valueOf(HostLancetType.class, str);
    }

    public HostLancetType(String str, int i) {
    }
}

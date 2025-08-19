package com.ss.android.ugc.aweme.feed.cache.loader.store.provider;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class ProviderDataChannel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ProviderDataChannel[] $VALUES;
    public static final ProviderDataChannel CACHE_REQUEST;
    public static final ProviderDataChannel OFFLINE_DATA;
    public static final ProviderDataChannel RESTORE_DATA;
    public static final ProviderDataChannel UNCONSUMED_DATA;
    public static final ProviderDataChannel UNKNOWN;
    public final String type;

    public static EnumEntries<ProviderDataChannel> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ProviderDataChannel[] values() {
        return (ProviderDataChannel[]) $VALUES.clone();
    }

    static {
        ProviderDataChannel providerDataChannel = new ProviderDataChannel("RESTORE_DATA", 0, "restore_data");
        RESTORE_DATA = providerDataChannel;
        ProviderDataChannel providerDataChannel2 = new ProviderDataChannel("CACHE_REQUEST", 1, "cache_request");
        CACHE_REQUEST = providerDataChannel2;
        ProviderDataChannel providerDataChannel3 = new ProviderDataChannel("UNCONSUMED_DATA", 2, "unconsumed_data");
        UNCONSUMED_DATA = providerDataChannel3;
        ProviderDataChannel providerDataChannel4 = new ProviderDataChannel("OFFLINE_DATA", 3, "offline_data");
        OFFLINE_DATA = providerDataChannel4;
        ProviderDataChannel providerDataChannel5 = new ProviderDataChannel("UNKNOWN", 4, "unknown");
        UNKNOWN = providerDataChannel5;
        ProviderDataChannel[] providerDataChannelArr = {providerDataChannel, providerDataChannel2, providerDataChannel3, providerDataChannel4, providerDataChannel5};
        $VALUES = providerDataChannelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(providerDataChannelArr);
    }

    public static ProviderDataChannel valueOf(String str) {
        return (ProviderDataChannel) Enum.valueOf(ProviderDataChannel.class, str);
    }

    public ProviderDataChannel(String str, int i, String str2) {
        this.type = str2;
    }
}

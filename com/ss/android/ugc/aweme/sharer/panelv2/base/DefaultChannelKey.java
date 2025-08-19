package com.ss.android.ugc.aweme.sharer.panelv2.base;

import X.InterfaceC1081140e8D;
import com.ss.android.ugc.aweme.sharer.ui.utils.KeyFrom;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class DefaultChannelKey implements InterfaceC1081140e8D {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DefaultChannelKey[] $VALUES;

    /* renamed from: default, reason: not valid java name */
    public static final DefaultChannelKey f67default;
    public final KeyFrom from;
    public final String key = "default";

    public static EnumEntries<DefaultChannelKey> getEntries() {
        return $ENTRIES;
    }

    public final KeyFrom getFrom() {
        return this.from;
    }

    public final String getKey() {
        return this.key;
    }

    public KeyFrom getKeyFrom() {
        return this.from;
    }

    @Override // X.InterfaceC1081140e8D
    public String getValue() {
        return this.key;
    }

    public static DefaultChannelKey[] values() {
        return (DefaultChannelKey[]) $VALUES.clone();
    }

    static {
        DefaultChannelKey defaultChannelKey = new DefaultChannelKey(KeyFrom.common);
        f67default = defaultChannelKey;
        DefaultChannelKey[] defaultChannelKeyArr = {defaultChannelKey};
        $VALUES = defaultChannelKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(defaultChannelKeyArr);
    }

    public DefaultChannelKey(KeyFrom keyFrom) {
        this.from = keyFrom;
    }

    public static DefaultChannelKey valueOf(String str) {
        return (DefaultChannelKey) Enum.valueOf(DefaultChannelKey.class, str);
    }
}

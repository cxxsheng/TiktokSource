package com.bytedance.android.livesdkapi.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class LivePlayerHostFlavor {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LivePlayerHostFlavor[] $VALUES;
    public static final LivePlayerHostFlavor DEFAULT;
    public static final LivePlayerHostFlavor DOU_YIN;
    public static final LivePlayerHostFlavor DOU_YIN_LITE;
    public static final LivePlayerHostFlavor HOT_SOON;
    public static final LivePlayerHostFlavor SAAS;

    public static EnumEntries<LivePlayerHostFlavor> getEntries() {
        return $ENTRIES;
    }

    public static LivePlayerHostFlavor[] values() {
        return (LivePlayerHostFlavor[]) $VALUES.clone();
    }

    static {
        LivePlayerHostFlavor livePlayerHostFlavor = new LivePlayerHostFlavor("DOU_YIN", 0);
        DOU_YIN = livePlayerHostFlavor;
        LivePlayerHostFlavor livePlayerHostFlavor2 = new LivePlayerHostFlavor("DOU_YIN_LITE", 1);
        DOU_YIN_LITE = livePlayerHostFlavor2;
        LivePlayerHostFlavor livePlayerHostFlavor3 = new LivePlayerHostFlavor("HOT_SOON", 2);
        HOT_SOON = livePlayerHostFlavor3;
        LivePlayerHostFlavor livePlayerHostFlavor4 = new LivePlayerHostFlavor("SAAS", 3);
        SAAS = livePlayerHostFlavor4;
        LivePlayerHostFlavor livePlayerHostFlavor5 = new LivePlayerHostFlavor("DEFAULT", 4);
        DEFAULT = livePlayerHostFlavor5;
        LivePlayerHostFlavor[] livePlayerHostFlavorArr = {livePlayerHostFlavor, livePlayerHostFlavor2, livePlayerHostFlavor3, livePlayerHostFlavor4, livePlayerHostFlavor5};
        $VALUES = livePlayerHostFlavorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(livePlayerHostFlavorArr);
    }

    public static LivePlayerHostFlavor valueOf(String str) {
        return (LivePlayerHostFlavor) Enum.valueOf(LivePlayerHostFlavor.class, str);
    }

    public LivePlayerHostFlavor(String str, int i) {
    }
}

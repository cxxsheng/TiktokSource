package com.bytedance.android.ug.gecko;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class GeckoClient {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GeckoClient[] $VALUES;
    public static final GeckoClient DY;
    public static final GeckoClient LUCKYCAT;

    public static EnumEntries<GeckoClient> getEntries() {
        return $ENTRIES;
    }

    public static GeckoClient[] values() {
        return (GeckoClient[]) $VALUES.clone();
    }

    static {
        GeckoClient geckoClient = new GeckoClient("DY", 0);
        DY = geckoClient;
        GeckoClient geckoClient2 = new GeckoClient("LUCKYCAT", 1);
        LUCKYCAT = geckoClient2;
        GeckoClient[] geckoClientArr = {geckoClient, geckoClient2};
        $VALUES = geckoClientArr;
        $ENTRIES = EnumEntriesKt.enumEntries(geckoClientArr);
    }

    public static GeckoClient valueOf(String str) {
        return (GeckoClient) Enum.valueOf(GeckoClient.class, str);
    }

    public GeckoClient(String str, int i) {
    }
}

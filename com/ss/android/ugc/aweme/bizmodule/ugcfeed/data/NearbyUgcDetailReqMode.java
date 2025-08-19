package com.ss.android.ugc.aweme.bizmodule.ugcfeed.data;

import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class NearbyUgcDetailReqMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyUgcDetailReqMode[] $VALUES;
    public static final NearbyUgcDetailReqMode OFFLINE;
    public static final NearbyUgcDetailReqMode ONLINE;
    public final String str;

    public static EnumEntries<NearbyUgcDetailReqMode> getEntries() {
        return $ENTRIES;
    }

    public final String getStr() {
        return this.str;
    }

    public static NearbyUgcDetailReqMode[] values() {
        return (NearbyUgcDetailReqMode[]) $VALUES.clone();
    }

    static {
        NearbyUgcDetailReqMode nearbyUgcDetailReqMode = new NearbyUgcDetailReqMode("ONLINE", 0, "online");
        ONLINE = nearbyUgcDetailReqMode;
        NearbyUgcDetailReqMode nearbyUgcDetailReqMode2 = new NearbyUgcDetailReqMode("OFFLINE", 1, BuiltinFetcher.BUILTIN_DIR);
        OFFLINE = nearbyUgcDetailReqMode2;
        NearbyUgcDetailReqMode[] nearbyUgcDetailReqModeArr = {nearbyUgcDetailReqMode, nearbyUgcDetailReqMode2};
        $VALUES = nearbyUgcDetailReqModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyUgcDetailReqModeArr);
    }

    public static NearbyUgcDetailReqMode valueOf(String str) {
        return (NearbyUgcDetailReqMode) Enum.valueOf(NearbyUgcDetailReqMode.class, str);
    }

    public NearbyUgcDetailReqMode(String str, int i, String str2) {
        this.str = str2;
    }
}

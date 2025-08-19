package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MiniAppType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MiniAppType[] $VALUES;
    public static final MiniAppType COLLECTED;
    public static final MiniAppType RECENT_USED;

    public static EnumEntries<MiniAppType> getEntries() {
        return $ENTRIES;
    }

    public static MiniAppType[] values() {
        return (MiniAppType[]) $VALUES.clone();
    }

    static {
        MiniAppType miniAppType = new MiniAppType("RECENT_USED", 0);
        RECENT_USED = miniAppType;
        MiniAppType miniAppType2 = new MiniAppType("COLLECTED", 1);
        COLLECTED = miniAppType2;
        MiniAppType[] miniAppTypeArr = {miniAppType, miniAppType2};
        $VALUES = miniAppTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(miniAppTypeArr);
    }

    public static MiniAppType valueOf(String str) {
        return (MiniAppType) Enum.valueOf(MiniAppType.class, str);
    }

    public MiniAppType(String str, int i) {
    }
}

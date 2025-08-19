package com.ss.android.ugc.aweme.shortvideo.scan.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class PreloadActionTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreloadActionTag[] $VALUES;
    public static final PreloadActionTag SCAN_BEF;
    public final String nickname = "scan_bef";

    public static EnumEntries<PreloadActionTag> getEntries() {
        return $ENTRIES;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public static PreloadActionTag[] values() {
        return (PreloadActionTag[]) $VALUES.clone();
    }

    static {
        PreloadActionTag preloadActionTag = new PreloadActionTag();
        SCAN_BEF = preloadActionTag;
        PreloadActionTag[] preloadActionTagArr = {preloadActionTag};
        $VALUES = preloadActionTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preloadActionTagArr);
    }

    public static PreloadActionTag valueOf(String str) {
        return (PreloadActionTag) Enum.valueOf(PreloadActionTag.class, str);
    }
}

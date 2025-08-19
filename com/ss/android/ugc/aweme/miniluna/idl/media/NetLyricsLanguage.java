package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2198291Au0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class NetLyricsLanguage {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetLyricsLanguage[] $VALUES;
    public static final NetLyricsLanguage CHINESE;
    public static final C2198291Au0 Companion;
    public static final NetLyricsLanguage TRANSLATION_DEFAULT_LANGUAGE;
    public final String value = "ZH-HANS-CN";

    public static EnumEntries<NetLyricsLanguage> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NetLyricsLanguage[] values() {
        return (NetLyricsLanguage[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Au0] */
    static {
        NetLyricsLanguage netLyricsLanguage = new NetLyricsLanguage();
        CHINESE = netLyricsLanguage;
        NetLyricsLanguage[] netLyricsLanguageArr = {netLyricsLanguage};
        $VALUES = netLyricsLanguageArr;
        $ENTRIES = EnumEntriesKt.enumEntries(netLyricsLanguageArr);
        Companion = new Object() { // from class: X.1Au0
        };
        TRANSLATION_DEFAULT_LANGUAGE = netLyricsLanguage;
    }

    public static NetLyricsLanguage valueOf(String str) {
        return (NetLyricsLanguage) Enum.valueOf(NetLyricsLanguage.class, str);
    }
}

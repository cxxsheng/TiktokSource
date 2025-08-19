package com.ss.android.ugc.aweme.feed.mensa.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class MensaFunctionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MensaFunctionType[] $VALUES;
    public static final MensaFunctionType AT;
    public static final MensaFunctionType CAPTION;
    public static final MensaFunctionType COMMENT;
    public static final MensaFunctionType CO_SHOOT;
    public static final MensaFunctionType HASHTAG;
    public static final MensaFunctionType MORE;
    public static final MensaFunctionType NOTE;
    public static final MensaFunctionType PICTURE;
    public static final MensaFunctionType SEARCH_WORDS;
    public static final MensaFunctionType VIDEO;
    public final String value;

    public static EnumEntries<MensaFunctionType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MensaFunctionType[] values() {
        return (MensaFunctionType[]) $VALUES.clone();
    }

    static {
        MensaFunctionType mensaFunctionType = new MensaFunctionType("SEARCH_WORDS", 0, "word");
        SEARCH_WORDS = mensaFunctionType;
        MensaFunctionType mensaFunctionType2 = new MensaFunctionType("HASHTAG", 1, "hashtag");
        HASHTAG = mensaFunctionType2;
        MensaFunctionType mensaFunctionType3 = new MensaFunctionType("MORE", 2, "more");
        MORE = mensaFunctionType3;
        MensaFunctionType mensaFunctionType4 = new MensaFunctionType("CAPTION", 3, "caption");
        CAPTION = mensaFunctionType4;
        MensaFunctionType mensaFunctionType5 = new MensaFunctionType("AT", 4, "at");
        AT = mensaFunctionType5;
        MensaFunctionType mensaFunctionType6 = new MensaFunctionType("COMMENT", 5, UGCMonitor.EVENT_COMMENT);
        COMMENT = mensaFunctionType6;
        MensaFunctionType mensaFunctionType7 = new MensaFunctionType("CO_SHOOT", 6, "co_shoot");
        CO_SHOOT = mensaFunctionType7;
        MensaFunctionType mensaFunctionType8 = new MensaFunctionType("PICTURE", 7, "picture");
        PICTURE = mensaFunctionType8;
        MensaFunctionType mensaFunctionType9 = new MensaFunctionType("VIDEO", 8, UGCMonitor.TYPE_VIDEO);
        VIDEO = mensaFunctionType9;
        MensaFunctionType mensaFunctionType10 = new MensaFunctionType("NOTE", 9, "note");
        NOTE = mensaFunctionType10;
        MensaFunctionType[] mensaFunctionTypeArr = {mensaFunctionType, mensaFunctionType2, mensaFunctionType3, mensaFunctionType4, mensaFunctionType5, mensaFunctionType6, mensaFunctionType7, mensaFunctionType8, mensaFunctionType9, mensaFunctionType10};
        $VALUES = mensaFunctionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mensaFunctionTypeArr);
    }

    public static MensaFunctionType valueOf(String str) {
        return (MensaFunctionType) Enum.valueOf(MensaFunctionType.class, str);
    }

    public MensaFunctionType(String str, int i, String str2) {
        this.value = str2;
    }
}

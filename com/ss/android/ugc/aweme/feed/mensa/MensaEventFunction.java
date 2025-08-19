package com.ss.android.ugc.aweme.feed.mensa;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class MensaEventFunction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MensaEventFunction[] $VALUES;
    public static final MensaEventFunction AD_HASHTAG;
    public static final MensaEventFunction AT;
    public static final MensaEventFunction COMMENT;
    public static final MensaEventFunction CONTENT_TRANS;
    public static final MensaEventFunction CO_SHOOT;
    public static final MensaEventFunction HASHTAG;
    public static final MensaEventFunction OTHER;
    public static final MensaEventFunction PIC_MORE;
    public static final MensaEventFunction SEARCH_WORDS;
    public static final MensaEventFunction VIDEO_MORE;
    public final String value;

    public static EnumEntries<MensaEventFunction> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MensaEventFunction[] values() {
        return (MensaEventFunction[]) $VALUES.clone();
    }

    static {
        MensaEventFunction mensaEventFunction = new MensaEventFunction("VIDEO_MORE", 0, "video_more");
        VIDEO_MORE = mensaEventFunction;
        MensaEventFunction mensaEventFunction2 = new MensaEventFunction("PIC_MORE", 1, "pic_more");
        PIC_MORE = mensaEventFunction2;
        MensaEventFunction mensaEventFunction3 = new MensaEventFunction("HASHTAG", 2, "hashtag");
        HASHTAG = mensaEventFunction3;
        MensaEventFunction mensaEventFunction4 = new MensaEventFunction("AD_HASHTAG", 3, "ad_hashtag");
        AD_HASHTAG = mensaEventFunction4;
        MensaEventFunction mensaEventFunction5 = new MensaEventFunction("COMMENT", 4, UGCMonitor.EVENT_COMMENT);
        COMMENT = mensaEventFunction5;
        MensaEventFunction mensaEventFunction6 = new MensaEventFunction("AT", 5, "at");
        AT = mensaEventFunction6;
        MensaEventFunction mensaEventFunction7 = new MensaEventFunction("CO_SHOOT", 6, "co_shoot");
        CO_SHOOT = mensaEventFunction7;
        MensaEventFunction mensaEventFunction8 = new MensaEventFunction("SEARCH_WORDS", 7, "search_words");
        SEARCH_WORDS = mensaEventFunction8;
        MensaEventFunction mensaEventFunction9 = new MensaEventFunction("CONTENT_TRANS", 8, "content_trans");
        CONTENT_TRANS = mensaEventFunction9;
        MensaEventFunction mensaEventFunction10 = new MensaEventFunction("OTHER", 9, "other");
        OTHER = mensaEventFunction10;
        MensaEventFunction[] mensaEventFunctionArr = {mensaEventFunction, mensaEventFunction2, mensaEventFunction3, mensaEventFunction4, mensaEventFunction5, mensaEventFunction6, mensaEventFunction7, mensaEventFunction8, mensaEventFunction9, mensaEventFunction10};
        $VALUES = mensaEventFunctionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mensaEventFunctionArr);
    }

    public static MensaEventFunction valueOf(String str) {
        return (MensaEventFunction) Enum.valueOf(MensaEventFunction.class, str);
    }

    public MensaEventFunction(String str, int i, String str2) {
        this.value = str2;
    }
}

package com.ss.android.ugc.aweme.feed.mensa.behavior.transform;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class MensaTransformPriority {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MensaTransformPriority[] $VALUES;
    public static final MensaTransformPriority AD_FULL_TEXT_LABEL;
    public static final MensaTransformPriority AD_INCREASE_LINE;
    public static final MensaTransformPriority AD_TAIL_LINK;
    public static final MensaTransformPriority AD_TEXT_LABEL_REPORT;
    public static final MensaTransformPriority AD_TRU_TEXT_LABEL;
    public static final MensaTransformPriority CHAPTER_PREFIX;
    public static final MensaTransformPriority COMMENT_SELF_PUBLISH_TEXT_EXTRA;
    public static final MensaTransformPriority DURATION;
    public static final MensaTransformPriority EXPAND_MAX_LINE;
    public static final MensaTransformPriority JINGXUAN_CHAPTER_NUM;
    public static final MensaTransformPriority LIVE_AT_STATUS;
    public static final MensaTransformPriority MIX_NUM;
    public static final MensaTransformPriority OCR_PILE_AVOID;
    public static final MensaTransformPriority REDUCE_MAX_LINE;
    public static final MensaTransformPriority REEDIT_FULL_TEXT_LABEL;
    public static final MensaTransformPriority REEDIT_TRU_TEXT_LABEL;
    public static final MensaTransformPriority REPLACE_NEW_LINE;
    public static final MensaTransformPriority SERIES_EPISODE;
    public static final MensaTransformPriority SHARE_STORY_DESC;
    public static final MensaTransformPriority SLIDES_PHOTOS_DESC;
    public static final MensaTransformPriority TEEN_EPISODE;
    public static final MensaTransformPriority TEXT_EXTRA;
    public static final MensaTransformPriority TOGGLE;
    public static final MensaTransformPriority TOGGLE_TEXT;
    public static final MensaTransformPriority TOGGLE_WIDTH;
    public static final MensaTransformPriority TRUNCATE_PRECISELY;
    public static final MensaTransformPriority TRUNCATE_ROUGHLY;
    public static final MensaTransformPriority VIDEO_JUMP_PHOTO;
    public final int value;

    public static EnumEntries<MensaTransformPriority> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MensaTransformPriority[] values() {
        return (MensaTransformPriority[]) $VALUES.clone();
    }

    static {
        MensaTransformPriority mensaTransformPriority = new MensaTransformPriority("AD_TAIL_LINK", 0, 1000);
        AD_TAIL_LINK = mensaTransformPriority;
        MensaTransformPriority mensaTransformPriority2 = new MensaTransformPriority("AD_FULL_TEXT_LABEL", 1, 950);
        AD_FULL_TEXT_LABEL = mensaTransformPriority2;
        MensaTransformPriority mensaTransformPriority3 = new MensaTransformPriority("REEDIT_FULL_TEXT_LABEL", 2, 900);
        REEDIT_FULL_TEXT_LABEL = mensaTransformPriority3;
        MensaTransformPriority mensaTransformPriority4 = new MensaTransformPriority("COMMENT_SELF_PUBLISH_TEXT_EXTRA", 3, 860);
        COMMENT_SELF_PUBLISH_TEXT_EXTRA = mensaTransformPriority4;
        MensaTransformPriority mensaTransformPriority5 = new MensaTransformPriority("TEXT_EXTRA", 4, 850);
        TEXT_EXTRA = mensaTransformPriority5;
        MensaTransformPriority mensaTransformPriority6 = new MensaTransformPriority("SLIDES_PHOTOS_DESC", 5, 840);
        SLIDES_PHOTOS_DESC = mensaTransformPriority6;
        MensaTransformPriority mensaTransformPriority7 = new MensaTransformPriority("SHARE_STORY_DESC", 6, 830);
        SHARE_STORY_DESC = mensaTransformPriority7;
        MensaTransformPriority mensaTransformPriority8 = new MensaTransformPriority("TEEN_EPISODE", 7, 810);
        TEEN_EPISODE = mensaTransformPriority8;
        MensaTransformPriority mensaTransformPriority9 = new MensaTransformPriority("MIX_NUM", 8, 800);
        MIX_NUM = mensaTransformPriority9;
        MensaTransformPriority mensaTransformPriority10 = new MensaTransformPriority("SERIES_EPISODE", 9, 750);
        SERIES_EPISODE = mensaTransformPriority10;
        MensaTransformPriority mensaTransformPriority11 = new MensaTransformPriority("CHAPTER_PREFIX", 10, 745);
        CHAPTER_PREFIX = mensaTransformPriority11;
        MensaTransformPriority mensaTransformPriority12 = new MensaTransformPriority("LIVE_AT_STATUS", 11, 730);
        LIVE_AT_STATUS = mensaTransformPriority12;
        MensaTransformPriority mensaTransformPriority13 = new MensaTransformPriority("JINGXUAN_CHAPTER_NUM", 12, OpenOptimizeTakePhotoMaxW.OPTION_W);
        JINGXUAN_CHAPTER_NUM = mensaTransformPriority13;
        MensaTransformPriority mensaTransformPriority14 = new MensaTransformPriority("DURATION", 13, 100);
        DURATION = mensaTransformPriority14;
        MensaTransformPriority mensaTransformPriority15 = new MensaTransformPriority("TOGGLE", 14, 80);
        TOGGLE = mensaTransformPriority15;
        MensaTransformPriority mensaTransformPriority16 = new MensaTransformPriority("VIDEO_JUMP_PHOTO", 15, 760);
        VIDEO_JUMP_PHOTO = mensaTransformPriority16;
        MensaTransformPriority mensaTransformPriority17 = new MensaTransformPriority("EXPAND_MAX_LINE", 16, OpenOptimizeTakePhotoMaxW.OPTION_W);
        EXPAND_MAX_LINE = mensaTransformPriority17;
        MensaTransformPriority mensaTransformPriority18 = new MensaTransformPriority("AD_INCREASE_LINE", 17, 699);
        AD_INCREASE_LINE = mensaTransformPriority18;
        MensaTransformPriority mensaTransformPriority19 = new MensaTransformPriority("REPLACE_NEW_LINE", 18, 670);
        REPLACE_NEW_LINE = mensaTransformPriority19;
        MensaTransformPriority mensaTransformPriority20 = new MensaTransformPriority("REDUCE_MAX_LINE", 19, 560);
        REDUCE_MAX_LINE = mensaTransformPriority20;
        MensaTransformPriority mensaTransformPriority21 = new MensaTransformPriority("OCR_PILE_AVOID", 20, 555);
        OCR_PILE_AVOID = mensaTransformPriority21;
        MensaTransformPriority mensaTransformPriority22 = new MensaTransformPriority("TOGGLE_TEXT", 21, 552);
        TOGGLE_TEXT = mensaTransformPriority22;
        MensaTransformPriority mensaTransformPriority23 = new MensaTransformPriority("TOGGLE_WIDTH", 22, 551);
        TOGGLE_WIDTH = mensaTransformPriority23;
        MensaTransformPriority mensaTransformPriority24 = new MensaTransformPriority("TRUNCATE_ROUGHLY", 23, 550);
        TRUNCATE_ROUGHLY = mensaTransformPriority24;
        MensaTransformPriority mensaTransformPriority25 = new MensaTransformPriority("TRUNCATE_PRECISELY", 24, 549);
        TRUNCATE_PRECISELY = mensaTransformPriority25;
        MensaTransformPriority mensaTransformPriority26 = new MensaTransformPriority("REEDIT_TRU_TEXT_LABEL", 25, 450);
        REEDIT_TRU_TEXT_LABEL = mensaTransformPriority26;
        MensaTransformPriority mensaTransformPriority27 = new MensaTransformPriority("AD_TRU_TEXT_LABEL", 26, 400);
        AD_TRU_TEXT_LABEL = mensaTransformPriority27;
        MensaTransformPriority mensaTransformPriority28 = new MensaTransformPriority("AD_TEXT_LABEL_REPORT", 27, 300);
        AD_TEXT_LABEL_REPORT = mensaTransformPriority28;
        MensaTransformPriority[] mensaTransformPriorityArr = {mensaTransformPriority, mensaTransformPriority2, mensaTransformPriority3, mensaTransformPriority4, mensaTransformPriority5, mensaTransformPriority6, mensaTransformPriority7, mensaTransformPriority8, mensaTransformPriority9, mensaTransformPriority10, mensaTransformPriority11, mensaTransformPriority12, mensaTransformPriority13, mensaTransformPriority14, mensaTransformPriority15, mensaTransformPriority16, mensaTransformPriority17, mensaTransformPriority18, mensaTransformPriority19, mensaTransformPriority20, mensaTransformPriority21, mensaTransformPriority22, mensaTransformPriority23, mensaTransformPriority24, mensaTransformPriority25, mensaTransformPriority26, mensaTransformPriority27, mensaTransformPriority28};
        $VALUES = mensaTransformPriorityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mensaTransformPriorityArr);
    }

    public static MensaTransformPriority valueOf(String str) {
        return (MensaTransformPriority) Enum.valueOf(MensaTransformPriority.class, str);
    }

    public MensaTransformPriority(String str, int i, int i2) {
        this.value = i2;
    }
}

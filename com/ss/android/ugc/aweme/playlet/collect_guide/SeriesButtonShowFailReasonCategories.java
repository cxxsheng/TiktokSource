package com.ss.android.ugc.aweme.playlet.collect_guide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SeriesButtonShowFailReasonCategories {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesButtonShowFailReasonCategories[] $VALUES;
    public static final SeriesButtonShowFailReasonCategories NOT_IN_SHOW_TIME;
    public static final SeriesButtonShowFailReasonCategories NOT_LOGIN;
    public static final SeriesButtonShowFailReasonCategories NOT_SERIES_VIDEO;
    public static final SeriesButtonShowFailReasonCategories NOT_SHOW_WHEN_SHOW_TIME;
    public static final SeriesButtonShowFailReasonCategories OTHER;
    public static final SeriesButtonShowFailReasonCategories SHOW;
    public final int type;

    public static EnumEntries<SeriesButtonShowFailReasonCategories> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SeriesButtonShowFailReasonCategories[] values() {
        return (SeriesButtonShowFailReasonCategories[]) $VALUES.clone();
    }

    static {
        SeriesButtonShowFailReasonCategories seriesButtonShowFailReasonCategories = new SeriesButtonShowFailReasonCategories("SHOW", 0, 0);
        SHOW = seriesButtonShowFailReasonCategories;
        SeriesButtonShowFailReasonCategories seriesButtonShowFailReasonCategories2 = new SeriesButtonShowFailReasonCategories("NOT_LOGIN", 1, 1);
        NOT_LOGIN = seriesButtonShowFailReasonCategories2;
        SeriesButtonShowFailReasonCategories seriesButtonShowFailReasonCategories3 = new SeriesButtonShowFailReasonCategories("NOT_SERIES_VIDEO", 2, 2);
        NOT_SERIES_VIDEO = seriesButtonShowFailReasonCategories3;
        SeriesButtonShowFailReasonCategories seriesButtonShowFailReasonCategories4 = new SeriesButtonShowFailReasonCategories("NOT_SHOW_WHEN_SHOW_TIME", 3, 3);
        NOT_SHOW_WHEN_SHOW_TIME = seriesButtonShowFailReasonCategories4;
        SeriesButtonShowFailReasonCategories seriesButtonShowFailReasonCategories5 = new SeriesButtonShowFailReasonCategories("NOT_IN_SHOW_TIME", 4, 4);
        NOT_IN_SHOW_TIME = seriesButtonShowFailReasonCategories5;
        SeriesButtonShowFailReasonCategories seriesButtonShowFailReasonCategories6 = new SeriesButtonShowFailReasonCategories("OTHER", 5, 5);
        OTHER = seriesButtonShowFailReasonCategories6;
        SeriesButtonShowFailReasonCategories[] seriesButtonShowFailReasonCategoriesArr = {seriesButtonShowFailReasonCategories, seriesButtonShowFailReasonCategories2, seriesButtonShowFailReasonCategories3, seriesButtonShowFailReasonCategories4, seriesButtonShowFailReasonCategories5, seriesButtonShowFailReasonCategories6};
        $VALUES = seriesButtonShowFailReasonCategoriesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesButtonShowFailReasonCategoriesArr);
    }

    public static SeriesButtonShowFailReasonCategories valueOf(String str) {
        return (SeriesButtonShowFailReasonCategories) Enum.valueOf(SeriesButtonShowFailReasonCategories.class, str);
    }

    public SeriesButtonShowFailReasonCategories(String str, int i, int i2) {
        this.type = i2;
    }
}

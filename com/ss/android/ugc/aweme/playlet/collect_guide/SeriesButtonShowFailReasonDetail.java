package com.ss.android.ugc.aweme.playlet.collect_guide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class SeriesButtonShowFailReasonDetail {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesButtonShowFailReasonDetail[] $VALUES;
    public static final SeriesButtonShowFailReasonDetail ADS_PAYMENT_UNLOCK_SHOWING;
    public static final SeriesButtonShowFailReasonDetail LIVE_BOTTOM_EXTEND_SHOWING;
    public static final SeriesButtonShowFailReasonDetail MATCH_BLACKLIST;
    public static final SeriesButtonShowFailReasonDetail MATCH_EXIT_MODE;
    public static final SeriesButtonShowFailReasonDetail MATCH_MAIN_ARCHITECTURE_REVERSE;
    public static final SeriesButtonShowFailReasonDetail MATCH_SHOW_TIME_CONTROL;
    public static final SeriesButtonShowFailReasonDetail SERIES_HAS_COLLECTED;
    public static final SeriesButtonShowFailReasonDetail SERIES_HAS_PAID;
    public static final SeriesButtonShowFailReasonDetail SERIES_IS_FINISH_AND_LAST_EPISODE;
    public static final SeriesButtonShowFailReasonDetail SERIES_NOT_FINISH_AND_RECENTLY_NO_UPDATE;
    public static final SeriesButtonShowFailReasonDetail SHOW;
    public final int type;

    public static EnumEntries<SeriesButtonShowFailReasonDetail> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SeriesButtonShowFailReasonDetail[] values() {
        return (SeriesButtonShowFailReasonDetail[]) $VALUES.clone();
    }

    static {
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail = new SeriesButtonShowFailReasonDetail("SHOW", 0, 0);
        SHOW = seriesButtonShowFailReasonDetail;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail2 = new SeriesButtonShowFailReasonDetail("SERIES_HAS_PAID", 1, 1);
        SERIES_HAS_PAID = seriesButtonShowFailReasonDetail2;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail3 = new SeriesButtonShowFailReasonDetail("SERIES_HAS_COLLECTED", 2, 2);
        SERIES_HAS_COLLECTED = seriesButtonShowFailReasonDetail3;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail4 = new SeriesButtonShowFailReasonDetail("SERIES_IS_FINISH_AND_LAST_EPISODE", 3, 3);
        SERIES_IS_FINISH_AND_LAST_EPISODE = seriesButtonShowFailReasonDetail4;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail5 = new SeriesButtonShowFailReasonDetail("SERIES_NOT_FINISH_AND_RECENTLY_NO_UPDATE", 4, 4);
        SERIES_NOT_FINISH_AND_RECENTLY_NO_UPDATE = seriesButtonShowFailReasonDetail5;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail6 = new SeriesButtonShowFailReasonDetail("MATCH_SHOW_TIME_CONTROL", 5, 5);
        MATCH_SHOW_TIME_CONTROL = seriesButtonShowFailReasonDetail6;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail7 = new SeriesButtonShowFailReasonDetail("MATCH_EXIT_MODE", 6, 6);
        MATCH_EXIT_MODE = seriesButtonShowFailReasonDetail7;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail8 = new SeriesButtonShowFailReasonDetail("MATCH_BLACKLIST", 7, 7);
        MATCH_BLACKLIST = seriesButtonShowFailReasonDetail8;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail9 = new SeriesButtonShowFailReasonDetail("MATCH_MAIN_ARCHITECTURE_REVERSE", 8, 8);
        MATCH_MAIN_ARCHITECTURE_REVERSE = seriesButtonShowFailReasonDetail9;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail10 = new SeriesButtonShowFailReasonDetail("LIVE_BOTTOM_EXTEND_SHOWING", 9, 9);
        LIVE_BOTTOM_EXTEND_SHOWING = seriesButtonShowFailReasonDetail10;
        SeriesButtonShowFailReasonDetail seriesButtonShowFailReasonDetail11 = new SeriesButtonShowFailReasonDetail("ADS_PAYMENT_UNLOCK_SHOWING", 10, 10);
        ADS_PAYMENT_UNLOCK_SHOWING = seriesButtonShowFailReasonDetail11;
        SeriesButtonShowFailReasonDetail[] seriesButtonShowFailReasonDetailArr = {seriesButtonShowFailReasonDetail, seriesButtonShowFailReasonDetail2, seriesButtonShowFailReasonDetail3, seriesButtonShowFailReasonDetail4, seriesButtonShowFailReasonDetail5, seriesButtonShowFailReasonDetail6, seriesButtonShowFailReasonDetail7, seriesButtonShowFailReasonDetail8, seriesButtonShowFailReasonDetail9, seriesButtonShowFailReasonDetail10, seriesButtonShowFailReasonDetail11};
        $VALUES = seriesButtonShowFailReasonDetailArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesButtonShowFailReasonDetailArr);
    }

    public static SeriesButtonShowFailReasonDetail valueOf(String str) {
        return (SeriesButtonShowFailReasonDetail) Enum.valueOf(SeriesButtonShowFailReasonDetail.class, str);
    }

    public SeriesButtonShowFailReasonDetail(String str, int i, int i2) {
        this.type = i2;
    }
}

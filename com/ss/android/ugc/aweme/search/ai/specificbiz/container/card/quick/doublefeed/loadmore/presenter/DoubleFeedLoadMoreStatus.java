package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class DoubleFeedLoadMoreStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DoubleFeedLoadMoreStatus[] $VALUES;
    public static final DoubleFeedLoadMoreStatus LOADING;
    public static final DoubleFeedLoadMoreStatus NORMAL;
    public static final DoubleFeedLoadMoreStatus NO_MORE;

    public static EnumEntries<DoubleFeedLoadMoreStatus> getEntries() {
        return $ENTRIES;
    }

    public static DoubleFeedLoadMoreStatus[] values() {
        return (DoubleFeedLoadMoreStatus[]) $VALUES.clone();
    }

    static {
        DoubleFeedLoadMoreStatus doubleFeedLoadMoreStatus = new DoubleFeedLoadMoreStatus("NORMAL", 0);
        NORMAL = doubleFeedLoadMoreStatus;
        DoubleFeedLoadMoreStatus doubleFeedLoadMoreStatus2 = new DoubleFeedLoadMoreStatus("LOADING", 1);
        LOADING = doubleFeedLoadMoreStatus2;
        DoubleFeedLoadMoreStatus doubleFeedLoadMoreStatus3 = new DoubleFeedLoadMoreStatus("NO_MORE", 2);
        NO_MORE = doubleFeedLoadMoreStatus3;
        DoubleFeedLoadMoreStatus[] doubleFeedLoadMoreStatusArr = {doubleFeedLoadMoreStatus, doubleFeedLoadMoreStatus2, doubleFeedLoadMoreStatus3};
        $VALUES = doubleFeedLoadMoreStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(doubleFeedLoadMoreStatusArr);
    }

    public static DoubleFeedLoadMoreStatus valueOf(String str) {
        return (DoubleFeedLoadMoreStatus) Enum.valueOf(DoubleFeedLoadMoreStatus.class, str);
    }

    public DoubleFeedLoadMoreStatus(String str, int i) {
    }
}

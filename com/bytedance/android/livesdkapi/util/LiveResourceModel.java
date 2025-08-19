package com.bytedance.android.livesdkapi.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class LiveResourceModel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveResourceModel[] $VALUES;
    public static final LiveResourceModel TTLIVE_FEED_EMPTY;
    public static final LiveResourceModel TTLIVE_NO_NETWORK;

    public static EnumEntries<LiveResourceModel> getEntries() {
        return $ENTRIES;
    }

    public static LiveResourceModel[] values() {
        return (LiveResourceModel[]) $VALUES.clone();
    }

    static {
        LiveResourceModel liveResourceModel = new LiveResourceModel("TTLIVE_FEED_EMPTY", 0);
        TTLIVE_FEED_EMPTY = liveResourceModel;
        LiveResourceModel liveResourceModel2 = new LiveResourceModel("TTLIVE_NO_NETWORK", 1);
        TTLIVE_NO_NETWORK = liveResourceModel2;
        LiveResourceModel[] liveResourceModelArr = {liveResourceModel, liveResourceModel2};
        $VALUES = liveResourceModelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveResourceModelArr);
    }

    public static LiveResourceModel valueOf(String str) {
        return (LiveResourceModel) Enum.valueOf(LiveResourceModel.class, str);
    }

    public LiveResourceModel(String str, int i) {
    }
}

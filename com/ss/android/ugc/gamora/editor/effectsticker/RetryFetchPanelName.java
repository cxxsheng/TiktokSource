package com.ss.android.ugc.gamora.editor.effectsticker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class RetryFetchPanelName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RetryFetchPanelName[] $VALUES;
    public static final RetryFetchPanelName MULTI_PHOTO;
    public static final RetryFetchPanelName MULTI_WITH_VIDEO;
    public static final RetryFetchPanelName SLIDE_BAR_EFFECT;
    public static final RetryFetchPanelName SLIDE_BAR_MIX_SORT;
    public final String value;

    public static EnumEntries<RetryFetchPanelName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RetryFetchPanelName[] values() {
        return (RetryFetchPanelName[]) $VALUES.clone();
    }

    static {
        RetryFetchPanelName retryFetchPanelName = new RetryFetchPanelName("SLIDE_BAR_MIX_SORT", 0, "mix_sort");
        SLIDE_BAR_MIX_SORT = retryFetchPanelName;
        RetryFetchPanelName retryFetchPanelName2 = new RetryFetchPanelName("SLIDE_BAR_EFFECT", 1, "effect");
        SLIDE_BAR_EFFECT = retryFetchPanelName2;
        RetryFetchPanelName retryFetchPanelName3 = new RetryFetchPanelName("MULTI_PHOTO", 2, "one_click_filming");
        MULTI_PHOTO = retryFetchPanelName3;
        RetryFetchPanelName retryFetchPanelName4 = new RetryFetchPanelName("MULTI_WITH_VIDEO", 3, "multi_with_video_filming");
        MULTI_WITH_VIDEO = retryFetchPanelName4;
        RetryFetchPanelName[] retryFetchPanelNameArr = {retryFetchPanelName, retryFetchPanelName2, retryFetchPanelName3, retryFetchPanelName4};
        $VALUES = retryFetchPanelNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(retryFetchPanelNameArr);
    }

    public static RetryFetchPanelName valueOf(String str) {
        return (RetryFetchPanelName) Enum.valueOf(RetryFetchPanelName.class, str);
    }

    public RetryFetchPanelName(String str, int i, String str2) {
        this.value = str2;
    }
}

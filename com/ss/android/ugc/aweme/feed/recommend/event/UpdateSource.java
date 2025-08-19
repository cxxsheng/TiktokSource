package com.ss.android.ugc.aweme.feed.recommend.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class UpdateSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateSource[] $VALUES;
    public static final UpdateSource AUTH_CHANGED;
    public static final UpdateSource BIND_PRESENTER;
    public static final UpdateSource DIGG_UPDATE;
    public static final UpdateSource DISAPPEAR;
    public static final UpdateSource ERROR_CLICK;
    public static final UpdateSource FOLLOW_STATUS_CHANGED;
    public static final UpdateSource MARK_FRIEND_CHANGED;
    public static final UpdateSource ON_RESUME;
    public static final UpdateSource SELF_RECOMMEND_CHANGED;
    public static final UpdateSource SUBMIT_POSTSCRIPT;

    public static EnumEntries<UpdateSource> getEntries() {
        return $ENTRIES;
    }

    public static UpdateSource[] values() {
        return (UpdateSource[]) $VALUES.clone();
    }

    static {
        UpdateSource updateSource = new UpdateSource("BIND_PRESENTER", 0);
        BIND_PRESENTER = updateSource;
        UpdateSource updateSource2 = new UpdateSource("ERROR_CLICK", 1);
        ERROR_CLICK = updateSource2;
        UpdateSource updateSource3 = new UpdateSource("DIGG_UPDATE", 2);
        DIGG_UPDATE = updateSource3;
        UpdateSource updateSource4 = new UpdateSource("ON_RESUME", 3);
        ON_RESUME = updateSource4;
        UpdateSource updateSource5 = new UpdateSource("FOLLOW_STATUS_CHANGED", 4);
        FOLLOW_STATUS_CHANGED = updateSource5;
        UpdateSource updateSource6 = new UpdateSource("MARK_FRIEND_CHANGED", 5);
        MARK_FRIEND_CHANGED = updateSource6;
        UpdateSource updateSource7 = new UpdateSource("AUTH_CHANGED", 6);
        AUTH_CHANGED = updateSource7;
        UpdateSource updateSource8 = new UpdateSource("SELF_RECOMMEND_CHANGED", 7);
        SELF_RECOMMEND_CHANGED = updateSource8;
        UpdateSource updateSource9 = new UpdateSource("DISAPPEAR", 8);
        DISAPPEAR = updateSource9;
        UpdateSource updateSource10 = new UpdateSource("SUBMIT_POSTSCRIPT", 9);
        SUBMIT_POSTSCRIPT = updateSource10;
        UpdateSource[] updateSourceArr = {updateSource, updateSource2, updateSource3, updateSource4, updateSource5, updateSource6, updateSource7, updateSource8, updateSource9, updateSource10};
        $VALUES = updateSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateSourceArr);
    }

    public static UpdateSource valueOf(String str) {
        return (UpdateSource) Enum.valueOf(UpdateSource.class, str);
    }

    public UpdateSource(String str, int i) {
    }
}

package com.ss.android.ugc.aweme.favorites.ui.video;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class ActionsOnFavoritesVideos {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionsOnFavoritesVideos[] $VALUES;
    public static final ActionsOnFavoritesVideos ACTION_ADD_VIDEOS;
    public static final ActionsOnFavoritesVideos ACTION_DELETE_FOLDER;
    public static final ActionsOnFavoritesVideos ACTION_MANAGE_IN_BATCH;
    public static final ActionsOnFavoritesVideos ACTION_NORMAL_DISPLAY;
    public static final ActionsOnFavoritesVideos ACTION_RENAME_FOLDER;
    public static final ActionsOnFavoritesVideos ACTION_VIEW_ALL_FAVORITES_VIDEOS;

    public static EnumEntries<ActionsOnFavoritesVideos> getEntries() {
        return $ENTRIES;
    }

    public static ActionsOnFavoritesVideos[] values() {
        return (ActionsOnFavoritesVideos[]) $VALUES.clone();
    }

    static {
        ActionsOnFavoritesVideos actionsOnFavoritesVideos = new ActionsOnFavoritesVideos("ACTION_NORMAL_DISPLAY", 0);
        ACTION_NORMAL_DISPLAY = actionsOnFavoritesVideos;
        ActionsOnFavoritesVideos actionsOnFavoritesVideos2 = new ActionsOnFavoritesVideos("ACTION_DELETE_FOLDER", 1);
        ACTION_DELETE_FOLDER = actionsOnFavoritesVideos2;
        ActionsOnFavoritesVideos actionsOnFavoritesVideos3 = new ActionsOnFavoritesVideos("ACTION_RENAME_FOLDER", 2);
        ACTION_RENAME_FOLDER = actionsOnFavoritesVideos3;
        ActionsOnFavoritesVideos actionsOnFavoritesVideos4 = new ActionsOnFavoritesVideos("ACTION_MANAGE_IN_BATCH", 3);
        ACTION_MANAGE_IN_BATCH = actionsOnFavoritesVideos4;
        ActionsOnFavoritesVideos actionsOnFavoritesVideos5 = new ActionsOnFavoritesVideos("ACTION_ADD_VIDEOS", 4);
        ACTION_ADD_VIDEOS = actionsOnFavoritesVideos5;
        ActionsOnFavoritesVideos actionsOnFavoritesVideos6 = new ActionsOnFavoritesVideos("ACTION_VIEW_ALL_FAVORITES_VIDEOS", 5);
        ACTION_VIEW_ALL_FAVORITES_VIDEOS = actionsOnFavoritesVideos6;
        ActionsOnFavoritesVideos[] actionsOnFavoritesVideosArr = {actionsOnFavoritesVideos, actionsOnFavoritesVideos2, actionsOnFavoritesVideos3, actionsOnFavoritesVideos4, actionsOnFavoritesVideos5, actionsOnFavoritesVideos6};
        $VALUES = actionsOnFavoritesVideosArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionsOnFavoritesVideosArr);
    }

    public static ActionsOnFavoritesVideos valueOf(String str) {
        return (ActionsOnFavoritesVideos) Enum.valueOf(ActionsOnFavoritesVideos.class, str);
    }

    public ActionsOnFavoritesVideos(String str, int i) {
    }
}

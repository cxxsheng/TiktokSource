package com.ss.android.ugc.aweme.favorites.folder.misc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class FavoritesMaintainAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FavoritesMaintainAction[] $VALUES;
    public static final FavoritesMaintainAction CREATE;
    public static final FavoritesMaintainAction MODIFY;
    public static final FavoritesMaintainAction REMOVE;
    public final int value;

    public static EnumEntries<FavoritesMaintainAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static FavoritesMaintainAction[] values() {
        return (FavoritesMaintainAction[]) $VALUES.clone();
    }

    static {
        FavoritesMaintainAction favoritesMaintainAction = new FavoritesMaintainAction("MODIFY", 0, 0);
        MODIFY = favoritesMaintainAction;
        FavoritesMaintainAction favoritesMaintainAction2 = new FavoritesMaintainAction("CREATE", 1, 1);
        CREATE = favoritesMaintainAction2;
        FavoritesMaintainAction favoritesMaintainAction3 = new FavoritesMaintainAction("REMOVE", 2, 2);
        REMOVE = favoritesMaintainAction3;
        FavoritesMaintainAction[] favoritesMaintainActionArr = {favoritesMaintainAction, favoritesMaintainAction2, favoritesMaintainAction3};
        $VALUES = favoritesMaintainActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(favoritesMaintainActionArr);
    }

    public static FavoritesMaintainAction valueOf(String str) {
        return (FavoritesMaintainAction) Enum.valueOf(FavoritesMaintainAction.class, str);
    }

    public FavoritesMaintainAction(String str, int i, int i2) {
        this.value = i2;
    }
}

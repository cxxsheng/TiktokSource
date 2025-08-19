package com.ss.android.ugc.aweme.sticker.repository.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class FavoriteModifyFrom {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FavoriteModifyFrom[] $VALUES;
    public static final FavoriteModifyFrom BOTTOM_GALLERY;
    public static final FavoriteModifyFrom GALLERY;
    public static final FavoriteModifyFrom PANEL;

    public static EnumEntries<FavoriteModifyFrom> getEntries() {
        return $ENTRIES;
    }

    public static FavoriteModifyFrom[] values() {
        return (FavoriteModifyFrom[]) $VALUES.clone();
    }

    static {
        FavoriteModifyFrom favoriteModifyFrom = new FavoriteModifyFrom("PANEL", 0);
        PANEL = favoriteModifyFrom;
        FavoriteModifyFrom favoriteModifyFrom2 = new FavoriteModifyFrom("GALLERY", 1);
        GALLERY = favoriteModifyFrom2;
        FavoriteModifyFrom favoriteModifyFrom3 = new FavoriteModifyFrom("BOTTOM_GALLERY", 2);
        BOTTOM_GALLERY = favoriteModifyFrom3;
        FavoriteModifyFrom[] favoriteModifyFromArr = {favoriteModifyFrom, favoriteModifyFrom2, favoriteModifyFrom3};
        $VALUES = favoriteModifyFromArr;
        $ENTRIES = EnumEntriesKt.enumEntries(favoriteModifyFromArr);
    }

    public static FavoriteModifyFrom valueOf(String str) {
        return (FavoriteModifyFrom) Enum.valueOf(FavoriteModifyFrom.class, str);
    }

    public FavoriteModifyFrom(String str, int i) {
    }
}

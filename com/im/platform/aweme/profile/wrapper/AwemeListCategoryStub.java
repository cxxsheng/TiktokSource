package com.im.platform.aweme.profile.wrapper;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class AwemeListCategoryStub {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeListCategoryStub[] $VALUES;
    public static final AwemeListCategoryStub Collection;
    public static final AwemeListCategoryStub FavoriteMy;
    public static final AwemeListCategoryStub FavoriteOther;
    public static final AwemeListCategoryStub PrivateAweme;
    public static final AwemeListCategoryStub PublishMine;
    public static final AwemeListCategoryStub PublishOther;

    public static EnumEntries<AwemeListCategoryStub> getEntries() {
        return $ENTRIES;
    }

    public static AwemeListCategoryStub[] values() {
        return (AwemeListCategoryStub[]) $VALUES.clone();
    }

    static {
        AwemeListCategoryStub awemeListCategoryStub = new AwemeListCategoryStub("PublishOther", 0);
        PublishOther = awemeListCategoryStub;
        AwemeListCategoryStub awemeListCategoryStub2 = new AwemeListCategoryStub("PublishMine", 1);
        PublishMine = awemeListCategoryStub2;
        AwemeListCategoryStub awemeListCategoryStub3 = new AwemeListCategoryStub("FavoriteOther", 2);
        FavoriteOther = awemeListCategoryStub3;
        AwemeListCategoryStub awemeListCategoryStub4 = new AwemeListCategoryStub("FavoriteMy", 3);
        FavoriteMy = awemeListCategoryStub4;
        AwemeListCategoryStub awemeListCategoryStub5 = new AwemeListCategoryStub("PrivateAweme", 4);
        PrivateAweme = awemeListCategoryStub5;
        AwemeListCategoryStub awemeListCategoryStub6 = new AwemeListCategoryStub("Collection", 5);
        Collection = awemeListCategoryStub6;
        AwemeListCategoryStub[] awemeListCategoryStubArr = {awemeListCategoryStub, awemeListCategoryStub2, awemeListCategoryStub3, awemeListCategoryStub4, awemeListCategoryStub5, awemeListCategoryStub6};
        $VALUES = awemeListCategoryStubArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeListCategoryStubArr);
    }

    public static AwemeListCategoryStub valueOf(String str) {
        return (AwemeListCategoryStub) Enum.valueOf(AwemeListCategoryStub.class, str);
    }

    public AwemeListCategoryStub(String str, int i) {
    }
}

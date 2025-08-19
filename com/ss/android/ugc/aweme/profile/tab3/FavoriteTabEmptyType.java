package com.ss.android.ugc.aweme.profile.tab3;

import X.C19359910hu;
import X.C550880LcJ;
import X.C561810Ltw;
import X.InterfaceC2263141DbJ;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes44.dex */
public final class FavoriteTabEmptyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FavoriteTabEmptyType[] $VALUES;
    public static final FavoriteTabEmptyType EMPTY;
    public static final FavoriteTabEmptyType ERROR;
    public static final FavoriteTabEmptyType LOADING;
    public final Class<? extends InterfaceC2263141DbJ> clazz;
    public final int type;

    public static EnumEntries<FavoriteTabEmptyType> getEntries() {
        return $ENTRIES;
    }

    public final Class<? extends InterfaceC2263141DbJ> getClazz() {
        return this.clazz;
    }

    public final int getType() {
        return this.type;
    }

    public static FavoriteTabEmptyType[] values() {
        return (FavoriteTabEmptyType[]) $VALUES.clone();
    }

    public final InterfaceC2263141DbJ newLabelInstance() throws IllegalAccessException, InstantiationException {
        InterfaceC2263141DbJ interfaceC2263141DbJNewInstance = this.clazz.newInstance();
        Intrinsics.checkNotNullExpressionValue(interfaceC2263141DbJNewInstance, "newInstance(...)");
        return interfaceC2263141DbJNewInstance;
    }

    static {
        FavoriteTabEmptyType favoriteTabEmptyType = new FavoriteTabEmptyType("LOADING", 0, C550880LcJ.class, 1);
        LOADING = favoriteTabEmptyType;
        FavoriteTabEmptyType favoriteTabEmptyType2 = new FavoriteTabEmptyType("ERROR", 1, C561810Ltw.class, 2);
        ERROR = favoriteTabEmptyType2;
        FavoriteTabEmptyType favoriteTabEmptyType3 = new FavoriteTabEmptyType("EMPTY", 2, C19359910hu.class, 3);
        EMPTY = favoriteTabEmptyType3;
        FavoriteTabEmptyType[] favoriteTabEmptyTypeArr = {favoriteTabEmptyType, favoriteTabEmptyType2, favoriteTabEmptyType3};
        $VALUES = favoriteTabEmptyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(favoriteTabEmptyTypeArr);
    }

    public static FavoriteTabEmptyType valueOf(String str) {
        return (FavoriteTabEmptyType) Enum.valueOf(FavoriteTabEmptyType.class, str);
    }

    public FavoriteTabEmptyType(String str, int i, Class cls, int i2) {
        this.type = i2;
        this.clazz = cls;
    }
}

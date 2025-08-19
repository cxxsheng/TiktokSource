package com.bytedance.android.shopping.store.home.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FansClubScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FansClubScene[] $VALUES;
    public static final FansClubScene DEFAULT;
    public static final FansClubScene LIVE;
    public static final FansClubScene Shop;
    public static final FansClubScene Window;

    public static EnumEntries<FansClubScene> getEntries() {
        return $ENTRIES;
    }

    public static FansClubScene[] values() {
        return (FansClubScene[]) $VALUES.clone();
    }

    static {
        FansClubScene fansClubScene = new FansClubScene("DEFAULT", 0);
        DEFAULT = fansClubScene;
        FansClubScene fansClubScene2 = new FansClubScene("LIVE", 1);
        LIVE = fansClubScene2;
        FansClubScene fansClubScene3 = new FansClubScene("Shop", 2);
        Shop = fansClubScene3;
        FansClubScene fansClubScene4 = new FansClubScene("Window", 3);
        Window = fansClubScene4;
        FansClubScene[] fansClubSceneArr = {fansClubScene, fansClubScene2, fansClubScene3, fansClubScene4};
        $VALUES = fansClubSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fansClubSceneArr);
    }

    public static FansClubScene valueOf(String str) {
        return (FansClubScene) Enum.valueOf(FansClubScene.class, str);
    }

    public FansClubScene(String str, int i) {
    }
}

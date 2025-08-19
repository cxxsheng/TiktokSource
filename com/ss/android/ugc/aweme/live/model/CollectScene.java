package com.ss.android.ugc.aweme.live.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CollectScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectScene[] $VALUES;
    public static final CollectScene AutoCollect;
    public static final CollectScene Coupon;
    public static final CollectScene Play;
    public static final CollectScene PopWindow;
    public final int value;

    public static EnumEntries<CollectScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CollectScene[] values() {
        return (CollectScene[]) $VALUES.clone();
    }

    static {
        CollectScene collectScene = new CollectScene("Coupon", 0, 1);
        Coupon = collectScene;
        CollectScene collectScene2 = new CollectScene("AutoCollect", 1, 2);
        AutoCollect = collectScene2;
        CollectScene collectScene3 = new CollectScene("Play", 2, 3);
        Play = collectScene3;
        CollectScene collectScene4 = new CollectScene("PopWindow", 3, 4);
        PopWindow = collectScene4;
        CollectScene[] collectSceneArr = {collectScene, collectScene2, collectScene3, collectScene4};
        $VALUES = collectSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectSceneArr);
    }

    public static CollectScene valueOf(String str) {
        return (CollectScene) Enum.valueOf(CollectScene.class, str);
    }

    public CollectScene(String str, int i, int i2) {
        this.value = i2;
    }
}

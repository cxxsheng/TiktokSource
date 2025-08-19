package com.bytedance.ies.ugc.aweme.novelapi.appwidget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class AwpScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwpScene[] $VALUES;
    public static final AwpScene Book;
    public static final AwpScene BookAndCoin;
    public static final AwpScene Coin;
    public final String awpClassName;
    public final String awpName;
    public final String eventName;
    public final int scene;

    public static EnumEntries<AwpScene> getEntries() {
        return $ENTRIES;
    }

    public final String getAwpClassName() {
        return this.awpClassName;
    }

    public final String getAwpName() {
        return this.awpName;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final int getScene() {
        return this.scene;
    }

    public static AwpScene[] values() {
        return (AwpScene[]) $VALUES.clone();
    }

    static {
        AwpScene awpScene = new AwpScene("BookAndCoin", 0, "book_and_coin", "NovelSdkBookAndCoinAwp", 1, "com.bytedance.ies.ugc.aweme.novelapi.appwidget.NovelSdk2x1Awp");
        BookAndCoin = awpScene;
        AwpScene awpScene2 = new AwpScene("Book", 1, "book", "NovelSdkBookAwp", 2, "com.bytedance.ies.ugc.aweme.novelapi.appwidget.NovelSdk4x1Awp");
        Book = awpScene2;
        AwpScene awpScene3 = new AwpScene("Coin", 2, "coin", "NovelSdkCoinAwp", 3, "com.bytedance.ies.ugc.aweme.novelapi.appwidget.NovelSdk1x1Awp");
        Coin = awpScene3;
        AwpScene[] awpSceneArr = {awpScene, awpScene2, awpScene3};
        $VALUES = awpSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awpSceneArr);
    }

    public static AwpScene valueOf(String str) {
        return (AwpScene) Enum.valueOf(AwpScene.class, str);
    }

    public AwpScene(String str, int i, String str2, String str3, int i2, String str4) {
        this.eventName = str2;
        this.awpName = str3;
        this.scene = i2;
        this.awpClassName = str4;
    }
}

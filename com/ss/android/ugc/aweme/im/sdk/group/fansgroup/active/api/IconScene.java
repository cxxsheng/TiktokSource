package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IconScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconScene[] $VALUES;
    public static final IconScene CHAT;
    public static final IconScene MEMBER_LIST;
    public final int value;

    public static EnumEntries<IconScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static IconScene[] values() {
        return (IconScene[]) $VALUES.clone();
    }

    static {
        IconScene iconScene = new IconScene("CHAT", 0, 1);
        CHAT = iconScene;
        IconScene iconScene2 = new IconScene("MEMBER_LIST", 1, 2);
        MEMBER_LIST = iconScene2;
        IconScene[] iconSceneArr = {iconScene, iconScene2};
        $VALUES = iconSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconSceneArr);
    }

    public static IconScene valueOf(String str) {
        return (IconScene) Enum.valueOf(IconScene.class, str);
    }

    public IconScene(String str, int i, int i2) {
        this.value = i2;
    }
}

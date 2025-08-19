package com.ss.android.ugc.aweme.im.service.model.incentivechat;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class ShareScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareScene[] $VALUES;
    public static final ShareScene GROUP;
    public static final ShareScene NONE;
    public static final ShareScene PRIVATE;
    public final int value;

    public static EnumEntries<ShareScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ShareScene[] values() {
        return (ShareScene[]) $VALUES.clone();
    }

    static {
        ShareScene shareScene = new ShareScene("NONE", 0, 0);
        NONE = shareScene;
        ShareScene shareScene2 = new ShareScene("PRIVATE", 1, 1);
        PRIVATE = shareScene2;
        ShareScene shareScene3 = new ShareScene("GROUP", 2, 2);
        GROUP = shareScene3;
        ShareScene[] shareSceneArr = {shareScene, shareScene2, shareScene3};
        $VALUES = shareSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareSceneArr);
    }

    public static ShareScene valueOf(String str) {
        return (ShareScene) Enum.valueOf(ShareScene.class, str);
    }

    public ShareScene(String str, int i, int i2) {
        this.value = i2;
    }
}

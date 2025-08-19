package com.ss.android.ugc.aweme.im.share.api.abtest;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SharePanelComponentScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SharePanelComponentScene[] $VALUES;
    public static final SharePanelComponentScene LONG_PRESS_COMMENT_PANEL;
    public static final SharePanelComponentScene SELECT_CONTACT_PANEL;
    public final int secne;

    public static EnumEntries<SharePanelComponentScene> getEntries() {
        return $ENTRIES;
    }

    public final int getSecne() {
        return this.secne;
    }

    public static SharePanelComponentScene[] values() {
        return (SharePanelComponentScene[]) $VALUES.clone();
    }

    static {
        SharePanelComponentScene sharePanelComponentScene = new SharePanelComponentScene("LONG_PRESS_COMMENT_PANEL", 0, 1);
        LONG_PRESS_COMMENT_PANEL = sharePanelComponentScene;
        SharePanelComponentScene sharePanelComponentScene2 = new SharePanelComponentScene("SELECT_CONTACT_PANEL", 1, 2);
        SELECT_CONTACT_PANEL = sharePanelComponentScene2;
        SharePanelComponentScene[] sharePanelComponentSceneArr = {sharePanelComponentScene, sharePanelComponentScene2};
        $VALUES = sharePanelComponentSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sharePanelComponentSceneArr);
    }

    public static SharePanelComponentScene valueOf(String str) {
        return (SharePanelComponentScene) Enum.valueOf(SharePanelComponentScene.class, str);
    }

    public SharePanelComponentScene(String str, int i, int i2) {
        this.secne = i2;
    }
}

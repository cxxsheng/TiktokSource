package com.ss.android.ugc.aweme.social.camera.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class QuickStoryPublishScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QuickStoryPublishScene[] $VALUES;
    public static final QuickStoryPublishScene EDIT_BOTTOM_BAR;
    public static final QuickStoryPublishScene NONE;
    public static final QuickStoryPublishScene PREVIEW_PAGE;
    public static final QuickStoryPublishScene PUBLISH_BOTTOM_BAR;

    public static EnumEntries<QuickStoryPublishScene> getEntries() {
        return $ENTRIES;
    }

    public static QuickStoryPublishScene[] values() {
        return (QuickStoryPublishScene[]) $VALUES.clone();
    }

    static {
        QuickStoryPublishScene quickStoryPublishScene = new QuickStoryPublishScene("NONE", 0);
        NONE = quickStoryPublishScene;
        QuickStoryPublishScene quickStoryPublishScene2 = new QuickStoryPublishScene("PUBLISH_BOTTOM_BAR", 1);
        PUBLISH_BOTTOM_BAR = quickStoryPublishScene2;
        QuickStoryPublishScene quickStoryPublishScene3 = new QuickStoryPublishScene("PREVIEW_PAGE", 2);
        PREVIEW_PAGE = quickStoryPublishScene3;
        QuickStoryPublishScene quickStoryPublishScene4 = new QuickStoryPublishScene("EDIT_BOTTOM_BAR", 3);
        EDIT_BOTTOM_BAR = quickStoryPublishScene4;
        QuickStoryPublishScene[] quickStoryPublishSceneArr = {quickStoryPublishScene, quickStoryPublishScene2, quickStoryPublishScene3, quickStoryPublishScene4};
        $VALUES = quickStoryPublishSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(quickStoryPublishSceneArr);
    }

    public static QuickStoryPublishScene valueOf(String str) {
        return (QuickStoryPublishScene) Enum.valueOf(QuickStoryPublishScene.class, str);
    }

    public QuickStoryPublishScene(String str, int i) {
    }
}

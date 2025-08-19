package com.ss.android.ugc.aweme.feed.widget.pageguide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class PreviewLiveTabGuideScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreviewLiveTabGuideScene[] $VALUES;
    public static final PreviewLiveTabGuideScene BOTTOM_BUTTON_STYLE;
    public static final PreviewLiveTabGuideScene DIALOG_WITH_ICON_STYLE;
    public static final PreviewLiveTabGuideScene DIALOG_WITH_TEXT_STYLE;
    public static final PreviewLiveTabGuideScene UNKNOW;
    public final String enterMethod;
    public final String scene;

    public static EnumEntries<PreviewLiveTabGuideScene> getEntries() {
        return $ENTRIES;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getScene() {
        return this.scene;
    }

    public static PreviewLiveTabGuideScene[] values() {
        return (PreviewLiveTabGuideScene[]) $VALUES.clone();
    }

    static {
        PreviewLiveTabGuideScene previewLiveTabGuideScene = new PreviewLiveTabGuideScene("DIALOG_WITH_TEXT_STYLE", 0, "room_exit", "feed_preview");
        DIALOG_WITH_TEXT_STYLE = previewLiveTabGuideScene;
        PreviewLiveTabGuideScene previewLiveTabGuideScene2 = new PreviewLiveTabGuideScene("DIALOG_WITH_ICON_STYLE", 1, "live_cell_watch_dialog", "live_cell_watch_dialog");
        DIALOG_WITH_ICON_STYLE = previewLiveTabGuideScene2;
        PreviewLiveTabGuideScene previewLiveTabGuideScene3 = new PreviewLiveTabGuideScene("BOTTOM_BUTTON_STYLE", 2, "live_cell_watch_button", "live_cell_watch_button");
        BOTTOM_BUTTON_STYLE = previewLiveTabGuideScene3;
        PreviewLiveTabGuideScene previewLiveTabGuideScene4 = new PreviewLiveTabGuideScene("UNKNOW", 3, "", "");
        UNKNOW = previewLiveTabGuideScene4;
        PreviewLiveTabGuideScene[] previewLiveTabGuideSceneArr = {previewLiveTabGuideScene, previewLiveTabGuideScene2, previewLiveTabGuideScene3, previewLiveTabGuideScene4};
        $VALUES = previewLiveTabGuideSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(previewLiveTabGuideSceneArr);
    }

    public static PreviewLiveTabGuideScene valueOf(String str) {
        return (PreviewLiveTabGuideScene) Enum.valueOf(PreviewLiveTabGuideScene.class, str);
    }

    public PreviewLiveTabGuideScene(String str, int i, String str2, String str3) {
        this.scene = str2;
        this.enterMethod = str3;
    }
}

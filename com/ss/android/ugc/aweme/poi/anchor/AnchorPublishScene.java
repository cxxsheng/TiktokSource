package com.ss.android.ugc.aweme.poi.anchor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class AnchorPublishScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnchorPublishScene[] $VALUES;
    public static final AnchorPublishScene GeneralAnchor;
    public static final AnchorPublishScene Poi;
    public static final AnchorPublishScene PoiTask;

    public static EnumEntries<AnchorPublishScene> getEntries() {
        return $ENTRIES;
    }

    public static AnchorPublishScene[] values() {
        return (AnchorPublishScene[]) $VALUES.clone();
    }

    static {
        AnchorPublishScene anchorPublishScene = new AnchorPublishScene("GeneralAnchor", 0);
        GeneralAnchor = anchorPublishScene;
        AnchorPublishScene anchorPublishScene2 = new AnchorPublishScene("Poi", 1);
        Poi = anchorPublishScene2;
        AnchorPublishScene anchorPublishScene3 = new AnchorPublishScene("PoiTask", 2);
        PoiTask = anchorPublishScene3;
        AnchorPublishScene[] anchorPublishSceneArr = {anchorPublishScene, anchorPublishScene2, anchorPublishScene3};
        $VALUES = anchorPublishSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(anchorPublishSceneArr);
    }

    public static AnchorPublishScene valueOf(String str) {
        return (AnchorPublishScene) Enum.valueOf(AnchorPublishScene.class, str);
    }

    public AnchorPublishScene(String str, int i) {
    }
}

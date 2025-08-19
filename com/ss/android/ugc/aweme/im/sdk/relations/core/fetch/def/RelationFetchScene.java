package com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class RelationFetchScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RelationFetchScene[] $VALUES;
    public static final RelationFetchScene COLDUP_DIFF;
    public static final RelationFetchScene COLDUP_FULL;
    public static final RelationFetchScene FONT_DIFF;
    public static final RelationFetchScene LOADER_DIFF;
    public static final RelationFetchScene MISSING_PAGE;
    public static final RelationFetchScene SHARETAB_INFO;
    public static final RelationFetchScene WS_DIFF;
    public final String value;

    public static EnumEntries<RelationFetchScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RelationFetchScene[] values() {
        return (RelationFetchScene[]) $VALUES.clone();
    }

    static {
        RelationFetchScene relationFetchScene = new RelationFetchScene("COLDUP_FULL", 0, "coldup_full");
        COLDUP_FULL = relationFetchScene;
        RelationFetchScene relationFetchScene2 = new RelationFetchScene("COLDUP_DIFF", 1, "coldup");
        COLDUP_DIFF = relationFetchScene2;
        RelationFetchScene relationFetchScene3 = new RelationFetchScene("WS_DIFF", 2, "frontier");
        WS_DIFF = relationFetchScene3;
        RelationFetchScene relationFetchScene4 = new RelationFetchScene("FONT_DIFF", 3, "font");
        FONT_DIFF = relationFetchScene4;
        RelationFetchScene relationFetchScene5 = new RelationFetchScene("LOADER_DIFF", 4, "loader_diff");
        LOADER_DIFF = relationFetchScene5;
        RelationFetchScene relationFetchScene6 = new RelationFetchScene("MISSING_PAGE", 5, "missing_page");
        MISSING_PAGE = relationFetchScene6;
        RelationFetchScene relationFetchScene7 = new RelationFetchScene("SHARETAB_INFO", 6, "sharetab_info");
        SHARETAB_INFO = relationFetchScene7;
        RelationFetchScene[] relationFetchSceneArr = {relationFetchScene, relationFetchScene2, relationFetchScene3, relationFetchScene4, relationFetchScene5, relationFetchScene6, relationFetchScene7};
        $VALUES = relationFetchSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(relationFetchSceneArr);
    }

    public static RelationFetchScene valueOf(String str) {
        return (RelationFetchScene) Enum.valueOf(RelationFetchScene.class, str);
    }

    public RelationFetchScene(String str, int i, String str2) {
        this.value = str2;
    }
}

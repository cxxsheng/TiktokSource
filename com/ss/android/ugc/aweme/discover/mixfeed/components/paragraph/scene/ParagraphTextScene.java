package com.ss.android.ugc.aweme.discover.mixfeed.components.paragraph.scene;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ParagraphTextScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ParagraphTextScene[] $VALUES;
    public static final ParagraphTextScene COMMENT;
    public static final ParagraphTextScene TEXT;
    public static final ParagraphTextScene UNKNOWN;
    public final String usageScene;

    public static EnumEntries<ParagraphTextScene> getEntries() {
        return $ENTRIES;
    }

    public final String getUsageScene() {
        return this.usageScene;
    }

    public static ParagraphTextScene[] values() {
        return (ParagraphTextScene[]) $VALUES.clone();
    }

    static {
        ParagraphTextScene paragraphTextScene = new ParagraphTextScene("UNKNOWN", 0, "unknown");
        UNKNOWN = paragraphTextScene;
        ParagraphTextScene paragraphTextScene2 = new ParagraphTextScene("TEXT", 1, "text");
        TEXT = paragraphTextScene2;
        ParagraphTextScene paragraphTextScene3 = new ParagraphTextScene("COMMENT", 2, UGCMonitor.EVENT_COMMENT);
        COMMENT = paragraphTextScene3;
        ParagraphTextScene[] paragraphTextSceneArr = {paragraphTextScene, paragraphTextScene2, paragraphTextScene3};
        $VALUES = paragraphTextSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(paragraphTextSceneArr);
    }

    public static ParagraphTextScene valueOf(String str) {
        return (ParagraphTextScene) Enum.valueOf(ParagraphTextScene.class, str);
    }

    public ParagraphTextScene(String str, int i, String str2) {
        this.usageScene = str2;
    }
}

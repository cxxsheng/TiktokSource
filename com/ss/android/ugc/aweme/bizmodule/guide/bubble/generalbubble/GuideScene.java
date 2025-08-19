package com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GuideScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideScene[] $VALUES;
    public static final GuideScene SHOW;
    public static final GuideScene TRIGGER;
    public final String value;

    public static EnumEntries<GuideScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static GuideScene[] values() {
        return (GuideScene[]) $VALUES.clone();
    }

    static {
        GuideScene guideScene = new GuideScene("TRIGGER", 0, "trigger");
        TRIGGER = guideScene;
        GuideScene guideScene2 = new GuideScene("SHOW", 1, "show");
        SHOW = guideScene2;
        GuideScene[] guideSceneArr = {guideScene, guideScene2};
        $VALUES = guideSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideSceneArr);
    }

    public static GuideScene valueOf(String str) {
        return (GuideScene) Enum.valueOf(GuideScene.class, str);
    }

    public GuideScene(String str, int i, String str2) {
        this.value = str2;
    }
}

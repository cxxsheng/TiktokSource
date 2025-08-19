package com.ss.android.ugc.aweme.mate.guide;

import X.C11B8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class AddMateBannerScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AddMateBannerScene[] $VALUES;
    public static final AddMateBannerScene SIMPLE_MATE_LIST;
    public static final AddMateBannerScene STORY_TAB;
    public final String id;
    public final C11B8 mobParam;

    public static EnumEntries<AddMateBannerScene> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public final C11B8 getMobParam() {
        return this.mobParam;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.id;
    }

    public static AddMateBannerScene[] values() {
        return (AddMateBannerScene[]) $VALUES.clone();
    }

    static {
        AddMateBannerScene addMateBannerScene = new AddMateBannerScene("STORY_TAB", 0, "story_tab", new C11B8("personal_story_tab", "story_tab_guide_banner"));
        STORY_TAB = addMateBannerScene;
        AddMateBannerScene addMateBannerScene2 = new AddMateBannerScene("SIMPLE_MATE_LIST", 1, "simple_mate_list", new C11B8("friend_panel", "friend_panel_banner"));
        SIMPLE_MATE_LIST = addMateBannerScene2;
        AddMateBannerScene[] addMateBannerSceneArr = {addMateBannerScene, addMateBannerScene2};
        $VALUES = addMateBannerSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(addMateBannerSceneArr);
    }

    public static AddMateBannerScene valueOf(String str) {
        return (AddMateBannerScene) Enum.valueOf(AddMateBannerScene.class, str);
    }

    public AddMateBannerScene(String str, int i, String str2, C11B8 c11b8) {
        this.id = str2;
        this.mobParam = c11b8;
    }
}

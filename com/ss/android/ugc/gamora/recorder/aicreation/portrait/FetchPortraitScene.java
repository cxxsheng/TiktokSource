package com.ss.android.ugc.gamora.recorder.aicreation.portrait;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class FetchPortraitScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FetchPortraitScene[] $VALUES;
    public static final FetchPortraitScene AIProfilePortraitHomepage;
    public static final FetchPortraitScene AiLoraCustomPanel;
    public static final FetchPortraitScene CreatePortrait;
    public static final FetchPortraitScene HotLoadFirst;
    public static final FetchPortraitScene HotOnSelectTab;
    public static final FetchPortraitScene InspireTab;
    public static final FetchPortraitScene LoadingRetry;
    public static final FetchPortraitScene MYOnSelectTab;
    public static final FetchPortraitScene MultiPortrait;
    public static final FetchPortraitScene MyLoadFirst;
    public static final FetchPortraitScene Notice;
    public static final FetchPortraitScene SinglePortrait;
    public final String scene;

    public static EnumEntries<FetchPortraitScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static FetchPortraitScene[] values() {
        return (FetchPortraitScene[]) $VALUES.clone();
    }

    static {
        FetchPortraitScene fetchPortraitScene = new FetchPortraitScene("MyLoadFirst", 0, "my_load_first");
        MyLoadFirst = fetchPortraitScene;
        FetchPortraitScene fetchPortraitScene2 = new FetchPortraitScene("MYOnSelectTab", 1, "on_select_my_tab");
        MYOnSelectTab = fetchPortraitScene2;
        FetchPortraitScene fetchPortraitScene3 = new FetchPortraitScene("InspireTab", 2, "inspire_tab");
        InspireTab = fetchPortraitScene3;
        FetchPortraitScene fetchPortraitScene4 = new FetchPortraitScene("HotLoadFirst", 3, "hot_load_first");
        HotLoadFirst = fetchPortraitScene4;
        FetchPortraitScene fetchPortraitScene5 = new FetchPortraitScene("HotOnSelectTab", 4, "on_select_hot_tab");
        HotOnSelectTab = fetchPortraitScene5;
        FetchPortraitScene fetchPortraitScene6 = new FetchPortraitScene("Notice", 5, "on_click_notice");
        Notice = fetchPortraitScene6;
        FetchPortraitScene fetchPortraitScene7 = new FetchPortraitScene("AiLoraCustomPanel", 6, "ai_lora_custom_panel");
        AiLoraCustomPanel = fetchPortraitScene7;
        FetchPortraitScene fetchPortraitScene8 = new FetchPortraitScene("AIProfilePortraitHomepage", 7, "ai_profile_portrait_homepage");
        AIProfilePortraitHomepage = fetchPortraitScene8;
        FetchPortraitScene fetchPortraitScene9 = new FetchPortraitScene("MultiPortrait", 8, "multi_portrait");
        MultiPortrait = fetchPortraitScene9;
        FetchPortraitScene fetchPortraitScene10 = new FetchPortraitScene("SinglePortrait", 9, "single_portrait");
        SinglePortrait = fetchPortraitScene10;
        FetchPortraitScene fetchPortraitScene11 = new FetchPortraitScene("CreatePortrait", 10, "create_portrait");
        CreatePortrait = fetchPortraitScene11;
        FetchPortraitScene fetchPortraitScene12 = new FetchPortraitScene("LoadingRetry", 11, "loading_retry");
        LoadingRetry = fetchPortraitScene12;
        FetchPortraitScene[] fetchPortraitSceneArr = {fetchPortraitScene, fetchPortraitScene2, fetchPortraitScene3, fetchPortraitScene4, fetchPortraitScene5, fetchPortraitScene6, fetchPortraitScene7, fetchPortraitScene8, fetchPortraitScene9, fetchPortraitScene10, fetchPortraitScene11, fetchPortraitScene12};
        $VALUES = fetchPortraitSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fetchPortraitSceneArr);
    }

    public static FetchPortraitScene valueOf(String str) {
        return (FetchPortraitScene) Enum.valueOf(FetchPortraitScene.class, str);
    }

    public FetchPortraitScene(String str, int i, String str2) {
        this.scene = str2;
    }
}

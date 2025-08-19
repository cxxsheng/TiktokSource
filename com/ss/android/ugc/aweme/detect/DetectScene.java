package com.ss.android.ugc.aweme.detect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class DetectScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DetectScene[] $VALUES;
    public static final DetectScene AIGC_LORA;
    public static final DetectScene AIGC_LORA_REFERENCE;
    public static final DetectScene AIGC_UGC_FUSION;
    public static final DetectScene EDIT_PAGE_SAVE_LOCAL;
    public static final DetectScene IM_SHOOT_TOGETHER;
    public static final DetectScene PROP_TRAY;
    public final DetectType type;
    public final String value;

    public static EnumEntries<DetectScene> getEntries() {
        return $ENTRIES;
    }

    public final DetectType getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public static DetectScene[] values() {
        return (DetectScene[]) $VALUES.clone();
    }

    static {
        DetectScene detectScene = new DetectScene("PROP_TRAY", 0, DetectType.STANDARD_DETECT, "prop_tray");
        PROP_TRAY = detectScene;
        DetectType detectType = DetectType.CUSTOM_DETECT;
        DetectScene detectScene2 = new DetectScene("EDIT_PAGE_SAVE_LOCAL", 1, detectType, "edit_page_save_local");
        EDIT_PAGE_SAVE_LOCAL = detectScene2;
        DetectScene detectScene3 = new DetectScene("AIGC_UGC_FUSION", 2, detectType, "aigc_ugc_fusion");
        AIGC_UGC_FUSION = detectScene3;
        DetectScene detectScene4 = new DetectScene("AIGC_LORA", 3, detectType, "aigc_lora");
        AIGC_LORA = detectScene4;
        DetectScene detectScene5 = new DetectScene("AIGC_LORA_REFERENCE", 4, detectType, "aigc_lora_reference");
        AIGC_LORA_REFERENCE = detectScene5;
        DetectScene detectScene6 = new DetectScene("IM_SHOOT_TOGETHER", 5, detectType, "im_shoot_together");
        IM_SHOOT_TOGETHER = detectScene6;
        DetectScene[] detectSceneArr = {detectScene, detectScene2, detectScene3, detectScene4, detectScene5, detectScene6};
        $VALUES = detectSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(detectSceneArr);
    }

    public static DetectScene valueOf(String str) {
        return (DetectScene) Enum.valueOf(DetectScene.class, str);
    }

    public DetectScene(String str, int i, DetectType detectType, String str2) {
        this.type = detectType;
        this.value = str2;
    }
}

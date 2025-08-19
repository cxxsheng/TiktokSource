package com.ss.android.ugc.aweme.hotsoon.core.api.account.switcher;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class HtsAccountSwitchEntranceScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HtsAccountSwitchEntranceScene[] $VALUES;
    public static final HtsAccountSwitchEntranceScene ICON;
    public static final HtsAccountSwitchEntranceScene POP_VIEW_BUBBLE;
    public static final HtsAccountSwitchEntranceScene POP_VIEW_DIALOG;

    public static EnumEntries<HtsAccountSwitchEntranceScene> getEntries() {
        return $ENTRIES;
    }

    public static HtsAccountSwitchEntranceScene[] values() {
        return (HtsAccountSwitchEntranceScene[]) $VALUES.clone();
    }

    static {
        HtsAccountSwitchEntranceScene htsAccountSwitchEntranceScene = new HtsAccountSwitchEntranceScene("POP_VIEW_DIALOG", 0);
        POP_VIEW_DIALOG = htsAccountSwitchEntranceScene;
        HtsAccountSwitchEntranceScene htsAccountSwitchEntranceScene2 = new HtsAccountSwitchEntranceScene("POP_VIEW_BUBBLE", 1);
        POP_VIEW_BUBBLE = htsAccountSwitchEntranceScene2;
        HtsAccountSwitchEntranceScene htsAccountSwitchEntranceScene3 = new HtsAccountSwitchEntranceScene("ICON", 2);
        ICON = htsAccountSwitchEntranceScene3;
        HtsAccountSwitchEntranceScene[] htsAccountSwitchEntranceSceneArr = {htsAccountSwitchEntranceScene, htsAccountSwitchEntranceScene2, htsAccountSwitchEntranceScene3};
        $VALUES = htsAccountSwitchEntranceSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(htsAccountSwitchEntranceSceneArr);
    }

    public static HtsAccountSwitchEntranceScene valueOf(String str) {
        return (HtsAccountSwitchEntranceScene) Enum.valueOf(HtsAccountSwitchEntranceScene.class, str);
    }

    public HtsAccountSwitchEntranceScene(String str, int i) {
    }
}

package com.ss.android.ugc.aweme.sidebar.banner;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ComponentShowOrHideScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ComponentShowOrHideScene[] $VALUES;
    public static final ComponentShowOrHideScene BANNER;
    public static final ComponentShowOrHideScene SIDEBAR;

    public static EnumEntries<ComponentShowOrHideScene> getEntries() {
        return $ENTRIES;
    }

    public static ComponentShowOrHideScene[] values() {
        return (ComponentShowOrHideScene[]) $VALUES.clone();
    }

    static {
        ComponentShowOrHideScene componentShowOrHideScene = new ComponentShowOrHideScene("SIDEBAR", 0);
        SIDEBAR = componentShowOrHideScene;
        ComponentShowOrHideScene componentShowOrHideScene2 = new ComponentShowOrHideScene("BANNER", 1);
        BANNER = componentShowOrHideScene2;
        ComponentShowOrHideScene[] componentShowOrHideSceneArr = {componentShowOrHideScene, componentShowOrHideScene2};
        $VALUES = componentShowOrHideSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(componentShowOrHideSceneArr);
    }

    public static ComponentShowOrHideScene valueOf(String str) {
        return (ComponentShowOrHideScene) Enum.valueOf(ComponentShowOrHideScene.class, str);
    }

    public ComponentShowOrHideScene(String str, int i) {
    }
}

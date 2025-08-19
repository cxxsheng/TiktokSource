package com.ss.android.ugc.aweme.xtab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class XTabProcessScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ XTabProcessScene[] $VALUES;
    public static final XTabProcessScene CLICK_AGREE_PRIVACY;
    public static final XTabProcessScene COMBINE_REQUEST;
    public static final XTabProcessScene NORMAL;

    public static EnumEntries<XTabProcessScene> getEntries() {
        return $ENTRIES;
    }

    public static XTabProcessScene[] values() {
        return (XTabProcessScene[]) $VALUES.clone();
    }

    static {
        XTabProcessScene xTabProcessScene = new XTabProcessScene("NORMAL", 0);
        NORMAL = xTabProcessScene;
        XTabProcessScene xTabProcessScene2 = new XTabProcessScene("CLICK_AGREE_PRIVACY", 1);
        CLICK_AGREE_PRIVACY = xTabProcessScene2;
        XTabProcessScene xTabProcessScene3 = new XTabProcessScene("COMBINE_REQUEST", 2);
        COMBINE_REQUEST = xTabProcessScene3;
        XTabProcessScene[] xTabProcessSceneArr = {xTabProcessScene, xTabProcessScene2, xTabProcessScene3};
        $VALUES = xTabProcessSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(xTabProcessSceneArr);
    }

    public static XTabProcessScene valueOf(String str) {
        return (XTabProcessScene) Enum.valueOf(XTabProcessScene.class, str);
    }

    public XTabProcessScene(String str, int i) {
    }
}

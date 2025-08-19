package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C1357890lKa;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class POIScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ POIScene[] $VALUES;
    public static final C1357890lKa Companion;
    public static final POIScene NO_LOCATION;
    public static final POIScene SPECIAL_LOCATION;
    public final String scene;

    public static EnumEntries<POIScene> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public static POIScene[] values() {
        return (POIScene[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0lKa] */
    static {
        POIScene pOIScene = new POIScene("SPECIAL_LOCATION", 0, "first");
        SPECIAL_LOCATION = pOIScene;
        POIScene pOIScene2 = new POIScene("NO_LOCATION", 1, "second");
        NO_LOCATION = pOIScene2;
        POIScene[] pOISceneArr = {pOIScene, pOIScene2};
        $VALUES = pOISceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pOISceneArr);
        Companion = new Object() { // from class: X.0lKa
        };
    }

    public static POIScene valueOf(String str) {
        return (POIScene) Enum.valueOf(POIScene.class, str);
    }

    public POIScene(String str, int i, String str2) {
        this.scene = str2;
    }
}

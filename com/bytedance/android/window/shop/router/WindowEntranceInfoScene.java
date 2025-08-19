package com.bytedance.android.window.shop.router;

import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class WindowEntranceInfoScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowEntranceInfoScene[] $VALUES;
    public static final WindowEntranceInfoScene ADD_TO_CART;
    public static final WindowEntranceInfoScene ENTER_PRODUCT_DETAIL;
    public static final WindowEntranceInfoScene ENTER_REPLAY;
    public static final WindowEntranceInfoScene PRODUCT_GENERIC;
    public static final WindowEntranceInfoScene SCHEMA_PARSE;
    public static final WindowEntranceInfoScene SECONDARY_ENTER_WINDOW;
    public final EntranceInfoScene entranceInfoScene;

    public static EnumEntries<WindowEntranceInfoScene> getEntries() {
        return $ENTRIES;
    }

    public final EntranceInfoScene getEntranceInfoScene() {
        return this.entranceInfoScene;
    }

    public static WindowEntranceInfoScene[] values() {
        return (WindowEntranceInfoScene[]) $VALUES.clone();
    }

    static {
        WindowEntranceInfoScene windowEntranceInfoScene = new WindowEntranceInfoScene(0, new EntranceInfoScene("window", "schemaParse"), "SCHEMA_PARSE");
        SCHEMA_PARSE = windowEntranceInfoScene;
        WindowEntranceInfoScene windowEntranceInfoScene2 = new WindowEntranceInfoScene(1, new EntranceInfoScene("window", "addToCart"), "ADD_TO_CART");
        ADD_TO_CART = windowEntranceInfoScene2;
        WindowEntranceInfoScene windowEntranceInfoScene3 = new WindowEntranceInfoScene(2, new EntranceInfoScene("window", "enterReplay"), "ENTER_REPLAY");
        ENTER_REPLAY = windowEntranceInfoScene3;
        WindowEntranceInfoScene windowEntranceInfoScene4 = new WindowEntranceInfoScene(3, new EntranceInfoScene("window", "productGeneric"), "PRODUCT_GENERIC");
        PRODUCT_GENERIC = windowEntranceInfoScene4;
        WindowEntranceInfoScene windowEntranceInfoScene5 = new WindowEntranceInfoScene(4, new EntranceInfoScene("window", "enterProductDetail"), "ENTER_PRODUCT_DETAIL");
        ENTER_PRODUCT_DETAIL = windowEntranceInfoScene5;
        WindowEntranceInfoScene windowEntranceInfoScene6 = new WindowEntranceInfoScene(5, new EntranceInfoScene("window", "secondaryEnterWindow"), "SECONDARY_ENTER_WINDOW");
        SECONDARY_ENTER_WINDOW = windowEntranceInfoScene6;
        WindowEntranceInfoScene[] windowEntranceInfoSceneArr = {windowEntranceInfoScene, windowEntranceInfoScene2, windowEntranceInfoScene3, windowEntranceInfoScene4, windowEntranceInfoScene5, windowEntranceInfoScene6};
        $VALUES = windowEntranceInfoSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowEntranceInfoSceneArr);
    }

    public static WindowEntranceInfoScene valueOf(String str) {
        return (WindowEntranceInfoScene) Enum.valueOf(WindowEntranceInfoScene.class, str);
    }

    public WindowEntranceInfoScene(int i, EntranceInfoScene entranceInfoScene, String str) {
        this.entranceInfoScene = entranceInfoScene;
    }
}

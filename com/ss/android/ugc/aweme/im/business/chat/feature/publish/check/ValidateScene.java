package com.ss.android.ugc.aweme.im.business.chat.feature.publish.check;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ValidateScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ValidateScene[] $VALUES;
    public static final ValidateScene MSG_PUBLISH;
    public static final ValidateScene UNKNOWN;
    public final int value;

    public static EnumEntries<ValidateScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ValidateScene[] values() {
        return (ValidateScene[]) $VALUES.clone();
    }

    static {
        ValidateScene validateScene = new ValidateScene("UNKNOWN", 0, 0);
        UNKNOWN = validateScene;
        ValidateScene validateScene2 = new ValidateScene("MSG_PUBLISH", 1, 1);
        MSG_PUBLISH = validateScene2;
        ValidateScene[] validateSceneArr = {validateScene, validateScene2};
        $VALUES = validateSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(validateSceneArr);
    }

    public static ValidateScene valueOf(String str) {
        return (ValidateScene) Enum.valueOf(ValidateScene.class, str);
    }

    public ValidateScene(String str, int i, int i2) {
        this.value = i2;
    }
}

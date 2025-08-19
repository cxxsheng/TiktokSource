package com.ss.ugc.aweme.creation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class AIScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AIScene[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final AIScene THIRD_PARTY_APP_CREATE_TO_MANAGE_PORTRAIT;
    public final int value;

    public static EnumEntries<AIScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AIScene[] values() {
        return (AIScene[]) $VALUES.clone();
    }

    static {
        AIScene aIScene = new AIScene("THIRD_PARTY_APP_CREATE_TO_MANAGE_PORTRAIT", 0, 1);
        THIRD_PARTY_APP_CREATE_TO_MANAGE_PORTRAIT = aIScene;
        AIScene[] aISceneArr = {aIScene};
        $VALUES = aISceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aISceneArr);
    }

    public static AIScene valueOf(String str) {
        return (AIScene) Enum.valueOf(AIScene.class, str);
    }

    public AIScene(String str, int i, int i2) {
        this.value = i2;
    }
}

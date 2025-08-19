package com.ss.ugc.aweme.creation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class InitialScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InitialScene[] $VALUES;

    @SerializedName("6")
    public static final InitialScene INITIALSCENE_AIGC;

    @SerializedName("2")
    public static final InitialScene INITIALSCENE_ALBUM;

    @SerializedName(ProfileManager.VERSION)
    public static final InitialScene INITIALSCENE_CAMERA;

    @SerializedName("8")
    public static final InitialScene INITIALSCENE_CUSTOM;

    @SerializedName("3")
    public static final InitialScene INITIALSCENE_EDITOR;

    @SerializedName("0")
    public static final InitialScene INITIALSCENE_INVALID;

    @SerializedName("7")
    public static final InitialScene INITIALSCENE_ORIGINTEXT;

    @SerializedName("4")
    public static final InitialScene INITIALSCENE_PUBLISH;

    @SerializedName("5")
    public static final InitialScene INITIALSCENE_SILENTLY;
    public final int value;

    public static EnumEntries<InitialScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static InitialScene[] values() {
        return (InitialScene[]) $VALUES.clone();
    }

    static {
        InitialScene initialScene = new InitialScene("INITIALSCENE_INVALID", 0, 0);
        INITIALSCENE_INVALID = initialScene;
        InitialScene initialScene2 = new InitialScene("INITIALSCENE_CAMERA", 1, 1);
        INITIALSCENE_CAMERA = initialScene2;
        InitialScene initialScene3 = new InitialScene("INITIALSCENE_ALBUM", 2, 2);
        INITIALSCENE_ALBUM = initialScene3;
        InitialScene initialScene4 = new InitialScene("INITIALSCENE_EDITOR", 3, 3);
        INITIALSCENE_EDITOR = initialScene4;
        InitialScene initialScene5 = new InitialScene("INITIALSCENE_PUBLISH", 4, 4);
        INITIALSCENE_PUBLISH = initialScene5;
        InitialScene initialScene6 = new InitialScene("INITIALSCENE_SILENTLY", 5, 5);
        INITIALSCENE_SILENTLY = initialScene6;
        InitialScene initialScene7 = new InitialScene("INITIALSCENE_AIGC", 6, 6);
        INITIALSCENE_AIGC = initialScene7;
        InitialScene initialScene8 = new InitialScene("INITIALSCENE_ORIGINTEXT", 7, 7);
        INITIALSCENE_ORIGINTEXT = initialScene8;
        InitialScene initialScene9 = new InitialScene("INITIALSCENE_CUSTOM", 8, 8);
        INITIALSCENE_CUSTOM = initialScene9;
        InitialScene[] initialSceneArr = {initialScene, initialScene2, initialScene3, initialScene4, initialScene5, initialScene6, initialScene7, initialScene8, initialScene9};
        $VALUES = initialSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(initialSceneArr);
    }

    public static InitialScene valueOf(String str) {
        return (InitialScene) Enum.valueOf(InitialScene.class, str);
    }

    public InitialScene(String str, int i, int i2) {
        this.value = i2;
    }
}

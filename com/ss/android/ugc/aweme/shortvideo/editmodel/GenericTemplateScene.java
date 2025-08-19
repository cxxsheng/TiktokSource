package com.ss.android.ugc.aweme.shortvideo.editmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class GenericTemplateScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GenericTemplateScene[] $VALUES;
    public static final GenericTemplateScene Follow;
    public static final GenericTemplateScene MultiToMulti;
    public static final GenericTemplateScene MultiToOne;
    public static final GenericTemplateScene Single;
    public final int index;

    public static EnumEntries<GenericTemplateScene> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public static GenericTemplateScene[] values() {
        return (GenericTemplateScene[]) $VALUES.clone();
    }

    static {
        GenericTemplateScene genericTemplateScene = new GenericTemplateScene("Single", 0, 0);
        Single = genericTemplateScene;
        GenericTemplateScene genericTemplateScene2 = new GenericTemplateScene("MultiToOne", 1, 1);
        MultiToOne = genericTemplateScene2;
        GenericTemplateScene genericTemplateScene3 = new GenericTemplateScene("MultiToMulti", 2, 2);
        MultiToMulti = genericTemplateScene3;
        GenericTemplateScene genericTemplateScene4 = new GenericTemplateScene("Follow", 3, 3);
        Follow = genericTemplateScene4;
        GenericTemplateScene[] genericTemplateSceneArr = {genericTemplateScene, genericTemplateScene2, genericTemplateScene3, genericTemplateScene4};
        $VALUES = genericTemplateSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(genericTemplateSceneArr);
    }

    public static GenericTemplateScene valueOf(String str) {
        return (GenericTemplateScene) Enum.valueOf(GenericTemplateScene.class, str);
    }

    public GenericTemplateScene(String str, int i, int i2) {
        this.index = i2;
    }
}

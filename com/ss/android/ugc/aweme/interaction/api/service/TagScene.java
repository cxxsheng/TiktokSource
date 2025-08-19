package com.ss.android.ugc.aweme.interaction.api.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TagScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagScene[] $VALUES;
    public static final TagScene RECOMMEND;
    public final String value = "familiar_recommend";

    public static EnumEntries<TagScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static TagScene[] values() {
        return (TagScene[]) $VALUES.clone();
    }

    static {
        TagScene tagScene = new TagScene();
        RECOMMEND = tagScene;
        TagScene[] tagSceneArr = {tagScene};
        $VALUES = tagSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagSceneArr);
    }

    public static TagScene valueOf(String str) {
        return (TagScene) Enum.valueOf(TagScene.class, str);
    }
}

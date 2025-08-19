package com.ss.android.ugc.aweme.inspire.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class InspirationDetailScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InspirationDetailScene[] $VALUES;
    public static final InspirationDetailScene InspirationDetailSceneLoraPhotoWall;
    public final int type = 1;

    public static EnumEntries<InspirationDetailScene> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static InspirationDetailScene[] values() {
        return (InspirationDetailScene[]) $VALUES.clone();
    }

    static {
        InspirationDetailScene inspirationDetailScene = new InspirationDetailScene();
        InspirationDetailSceneLoraPhotoWall = inspirationDetailScene;
        InspirationDetailScene[] inspirationDetailSceneArr = {inspirationDetailScene};
        $VALUES = inspirationDetailSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inspirationDetailSceneArr);
    }

    public static InspirationDetailScene valueOf(String str) {
        return (InspirationDetailScene) Enum.valueOf(InspirationDetailScene.class, str);
    }
}

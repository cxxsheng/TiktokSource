package com.ss.android.ugc.aweme.localize.storage.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class LocalizeDataNetScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LocalizeDataNetScene[] $VALUES;
    public static final LocalizeDataNetScene FullSync;
    public static final LocalizeDataNetScene Get;
    public static final LocalizeDataNetScene IncreaseSync;
    public static final LocalizeDataNetScene None;

    public static EnumEntries<LocalizeDataNetScene> getEntries() {
        return $ENTRIES;
    }

    public static LocalizeDataNetScene[] values() {
        return (LocalizeDataNetScene[]) $VALUES.clone();
    }

    static {
        LocalizeDataNetScene localizeDataNetScene = new LocalizeDataNetScene("None", 0);
        None = localizeDataNetScene;
        LocalizeDataNetScene localizeDataNetScene2 = new LocalizeDataNetScene("FullSync", 1);
        FullSync = localizeDataNetScene2;
        LocalizeDataNetScene localizeDataNetScene3 = new LocalizeDataNetScene("IncreaseSync", 2);
        IncreaseSync = localizeDataNetScene3;
        LocalizeDataNetScene localizeDataNetScene4 = new LocalizeDataNetScene("Get", 3);
        Get = localizeDataNetScene4;
        LocalizeDataNetScene[] localizeDataNetSceneArr = {localizeDataNetScene, localizeDataNetScene2, localizeDataNetScene3, localizeDataNetScene4};
        $VALUES = localizeDataNetSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(localizeDataNetSceneArr);
    }

    public static LocalizeDataNetScene valueOf(String str) {
        return (LocalizeDataNetScene) Enum.valueOf(LocalizeDataNetScene.class, str);
    }

    public LocalizeDataNetScene(String str, int i) {
    }
}

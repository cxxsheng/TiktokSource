package com.ss.android.ugc.aweme.virgo.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class VirgoModel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VirgoModel[] $VALUES;
    public static final VirgoModel Character;
    public static final VirgoModel Strategy;
    public static final VirgoModel Tasker;

    public static EnumEntries<VirgoModel> getEntries() {
        return $ENTRIES;
    }

    public static VirgoModel[] values() {
        return (VirgoModel[]) $VALUES.clone();
    }

    static {
        VirgoModel virgoModel = new VirgoModel("Character", 0);
        Character = virgoModel;
        VirgoModel virgoModel2 = new VirgoModel("Strategy", 1);
        Strategy = virgoModel2;
        VirgoModel virgoModel3 = new VirgoModel("Tasker", 2);
        Tasker = virgoModel3;
        VirgoModel[] virgoModelArr = {virgoModel, virgoModel2, virgoModel3};
        $VALUES = virgoModelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(virgoModelArr);
    }

    public static VirgoModel valueOf(String str) {
        return (VirgoModel) Enum.valueOf(VirgoModel.class, str);
    }

    public VirgoModel(String str, int i) {
    }
}

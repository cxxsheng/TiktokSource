package com.bytedance.android.takeout.store.model;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class StoreStateModel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StoreStateModel[] $VALUES;
    public static final StoreStateModel STORE_CLOSE;
    public static final StoreStateModel STORE_NOT_ALLOW_SERVICE;
    public static final StoreStateModel UNDEFINE;
    public final String value;

    public static EnumEntries<StoreStateModel> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static StoreStateModel[] values() {
        return (StoreStateModel[]) $VALUES.clone();
    }

    static {
        StoreStateModel storeStateModel = new StoreStateModel("UNDEFINE", 0, "0");
        UNDEFINE = storeStateModel;
        StoreStateModel storeStateModel2 = new StoreStateModel("STORE_CLOSE", 1, ProfileManager.VERSION);
        STORE_CLOSE = storeStateModel2;
        StoreStateModel storeStateModel3 = new StoreStateModel("STORE_NOT_ALLOW_SERVICE", 2, "2");
        STORE_NOT_ALLOW_SERVICE = storeStateModel3;
        StoreStateModel[] storeStateModelArr = {storeStateModel, storeStateModel2, storeStateModel3};
        $VALUES = storeStateModelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(storeStateModelArr);
    }

    public static StoreStateModel valueOf(String str) {
        return (StoreStateModel) Enum.valueOf(StoreStateModel.class, str);
    }

    public StoreStateModel(String str, int i, String str2) {
        this.value = str2;
    }
}

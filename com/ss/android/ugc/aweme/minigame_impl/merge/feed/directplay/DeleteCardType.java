package com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class DeleteCardType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeleteCardType[] $VALUES;
    public static final DeleteCardType EMPTY_INSTANCE;
    public static final DeleteCardType GAME_PROCESS_RELEASED;
    public static final DeleteCardType LOADED_FAILED;
    public static final DeleteCardType LOADED_TIMEOUT;
    public static final DeleteCardType LOAD_MORE;
    public static final DeleteCardType NO_INTERESTED;
    public static final DeleteCardType REFRESH;
    public static final DeleteCardType SCENE_UNLOAD;
    public static final DeleteCardType X_FREQUENCY_CONTROL;
    public final String type;

    public static EnumEntries<DeleteCardType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static DeleteCardType[] values() {
        return (DeleteCardType[]) $VALUES.clone();
    }

    static {
        DeleteCardType deleteCardType = new DeleteCardType("LOAD_MORE", 0, ProfileManager.VERSION);
        LOAD_MORE = deleteCardType;
        DeleteCardType deleteCardType2 = new DeleteCardType("REFRESH", 1, "2");
        REFRESH = deleteCardType2;
        DeleteCardType deleteCardType3 = new DeleteCardType("SCENE_UNLOAD", 2, "3");
        SCENE_UNLOAD = deleteCardType3;
        DeleteCardType deleteCardType4 = new DeleteCardType("LOADED_FAILED", 3, "4");
        LOADED_FAILED = deleteCardType4;
        DeleteCardType deleteCardType5 = new DeleteCardType("X_FREQUENCY_CONTROL", 4, "5");
        X_FREQUENCY_CONTROL = deleteCardType5;
        DeleteCardType deleteCardType6 = new DeleteCardType("NO_INTERESTED", 5, "6");
        NO_INTERESTED = deleteCardType6;
        DeleteCardType deleteCardType7 = new DeleteCardType("GAME_PROCESS_RELEASED", 6, "7");
        GAME_PROCESS_RELEASED = deleteCardType7;
        DeleteCardType deleteCardType8 = new DeleteCardType("EMPTY_INSTANCE", 7, "8");
        EMPTY_INSTANCE = deleteCardType8;
        DeleteCardType deleteCardType9 = new DeleteCardType("LOADED_TIMEOUT", 8, GeckoXAdapter.DEFAULT_BUCKET_ID);
        LOADED_TIMEOUT = deleteCardType9;
        DeleteCardType[] deleteCardTypeArr = {deleteCardType, deleteCardType2, deleteCardType3, deleteCardType4, deleteCardType5, deleteCardType6, deleteCardType7, deleteCardType8, deleteCardType9};
        $VALUES = deleteCardTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deleteCardTypeArr);
    }

    public static DeleteCardType valueOf(String str) {
        return (DeleteCardType) Enum.valueOf(DeleteCardType.class, str);
    }

    public DeleteCardType(String str, int i, String str2) {
        this.type = str2;
    }
}

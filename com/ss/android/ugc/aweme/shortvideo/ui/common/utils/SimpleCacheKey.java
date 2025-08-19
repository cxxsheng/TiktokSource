package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SimpleCacheKey {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SimpleCacheKey[] $VALUES;
    public static final SimpleCacheKey BIND_BEAUTY_ME_OPEN_ID;
    public static final SimpleCacheKey BIND_BEAUTY_ME_USER_ID;
    public static final SimpleCacheKey ULIKE_PRE_USER_SELECT_SYNC_STATE;
    public static final SimpleCacheKey VIDEO_SYNC_EXTEND_ITEM_FIRST_CLICK_BEAUTY_ME;
    public static final SimpleCacheKey VIDEO_SYNC_EXTEND_ITEM_FIRST_CLICK_XIGUA;
    public final String uniqueName;

    public static EnumEntries<SimpleCacheKey> getEntries() {
        return $ENTRIES;
    }

    public final String getUniqueName() {
        return this.uniqueName;
    }

    public static SimpleCacheKey[] values() {
        return (SimpleCacheKey[]) $VALUES.clone();
    }

    static {
        SimpleCacheKey simpleCacheKey = new SimpleCacheKey("BIND_BEAUTY_ME_USER_ID", 0, "bind_beauty_me_user_id");
        BIND_BEAUTY_ME_USER_ID = simpleCacheKey;
        SimpleCacheKey simpleCacheKey2 = new SimpleCacheKey("BIND_BEAUTY_ME_OPEN_ID", 1, "bind_beauty_me_open_id");
        BIND_BEAUTY_ME_OPEN_ID = simpleCacheKey2;
        SimpleCacheKey simpleCacheKey3 = new SimpleCacheKey("VIDEO_SYNC_EXTEND_ITEM_FIRST_CLICK_BEAUTY_ME", 2, "video_sync_extend_item_first_click_beauty_me");
        VIDEO_SYNC_EXTEND_ITEM_FIRST_CLICK_BEAUTY_ME = simpleCacheKey3;
        SimpleCacheKey simpleCacheKey4 = new SimpleCacheKey("VIDEO_SYNC_EXTEND_ITEM_FIRST_CLICK_XIGUA", 3, "video_sync_extend_item_first_click_xigua");
        VIDEO_SYNC_EXTEND_ITEM_FIRST_CLICK_XIGUA = simpleCacheKey4;
        SimpleCacheKey simpleCacheKey5 = new SimpleCacheKey("ULIKE_PRE_USER_SELECT_SYNC_STATE", 4, "ulike_pre_user_select_sync_state");
        ULIKE_PRE_USER_SELECT_SYNC_STATE = simpleCacheKey5;
        SimpleCacheKey[] simpleCacheKeyArr = {simpleCacheKey, simpleCacheKey2, simpleCacheKey3, simpleCacheKey4, simpleCacheKey5};
        $VALUES = simpleCacheKeyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(simpleCacheKeyArr);
    }

    public static SimpleCacheKey valueOf(String str) {
        return (SimpleCacheKey) Enum.valueOf(SimpleCacheKey.class, str);
    }

    public SimpleCacheKey(String str, int i, String str2) {
        this.uniqueName = str2;
    }
}

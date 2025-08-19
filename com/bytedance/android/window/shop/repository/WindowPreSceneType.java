package com.bytedance.android.window.shop.repository;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class WindowPreSceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowPreSceneType[] $VALUES;
    public static final WindowPreSceneType VIDEO_TRAILER;
    public final String type = ProfileManager.VERSION;

    public static EnumEntries<WindowPreSceneType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static WindowPreSceneType[] values() {
        return (WindowPreSceneType[]) $VALUES.clone();
    }

    static {
        WindowPreSceneType windowPreSceneType = new WindowPreSceneType();
        VIDEO_TRAILER = windowPreSceneType;
        WindowPreSceneType[] windowPreSceneTypeArr = {windowPreSceneType};
        $VALUES = windowPreSceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowPreSceneTypeArr);
    }

    public static WindowPreSceneType valueOf(String str) {
        return (WindowPreSceneType) Enum.valueOf(WindowPreSceneType.class, str);
    }
}

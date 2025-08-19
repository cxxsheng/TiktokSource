package com.ss.android.ugc.aweme.profile;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class PostSerialType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PostSerialType[] $VALUES;
    public static final PostSerialType GRID_LAYOUT;
    public static final PostSerialType SERVER_ERROR;
    public static final PostSerialType STAGGER_LAYOUT;
    public static final PostSerialType UNSETTED;
    public static final PostSerialType UNSUPPORTED;
    public final int serverCode;

    public static EnumEntries<PostSerialType> getEntries() {
        return $ENTRIES;
    }

    public final int getServerCode() {
        return this.serverCode;
    }

    public static PostSerialType[] values() {
        return (PostSerialType[]) $VALUES.clone();
    }

    public final boolean isStaggerLayoutSupported() {
        if (this != UNSETTED && this != STAGGER_LAYOUT && this != GRID_LAYOUT) {
            return false;
        }
        return true;
    }

    static {
        PostSerialType postSerialType = new PostSerialType("SERVER_ERROR", 0, -2);
        SERVER_ERROR = postSerialType;
        PostSerialType postSerialType2 = new PostSerialType("UNSUPPORTED", 1, 0);
        UNSUPPORTED = postSerialType2;
        PostSerialType postSerialType3 = new PostSerialType("STAGGER_LAYOUT", 2, 1);
        STAGGER_LAYOUT = postSerialType3;
        PostSerialType postSerialType4 = new PostSerialType("GRID_LAYOUT", 3, 2);
        GRID_LAYOUT = postSerialType4;
        PostSerialType postSerialType5 = new PostSerialType("UNSETTED", 4, 3);
        UNSETTED = postSerialType5;
        PostSerialType[] postSerialTypeArr = {postSerialType, postSerialType2, postSerialType3, postSerialType4, postSerialType5};
        $VALUES = postSerialTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(postSerialTypeArr);
    }

    public static PostSerialType valueOf(String str) {
        return (PostSerialType) Enum.valueOf(PostSerialType.class, str);
    }

    public PostSerialType(String str, int i, int i2) {
        this.serverCode = i2;
    }
}

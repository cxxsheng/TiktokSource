package com.bytedance.dux.avatar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class DuxAvatarQueueShape {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DuxAvatarQueueShape[] $VALUES;
    public static final DuxAvatarQueueShape Group;
    public static final DuxAvatarQueueShape Queue;

    public static EnumEntries<DuxAvatarQueueShape> getEntries() {
        return $ENTRIES;
    }

    public static DuxAvatarQueueShape[] values() {
        return (DuxAvatarQueueShape[]) $VALUES.clone();
    }

    static {
        DuxAvatarQueueShape duxAvatarQueueShape = new DuxAvatarQueueShape("Queue", 0);
        Queue = duxAvatarQueueShape;
        DuxAvatarQueueShape duxAvatarQueueShape2 = new DuxAvatarQueueShape("Group", 1);
        Group = duxAvatarQueueShape2;
        DuxAvatarQueueShape[] duxAvatarQueueShapeArr = {duxAvatarQueueShape, duxAvatarQueueShape2};
        $VALUES = duxAvatarQueueShapeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(duxAvatarQueueShapeArr);
    }

    public static DuxAvatarQueueShape valueOf(String str) {
        return (DuxAvatarQueueShape) Enum.valueOf(DuxAvatarQueueShape.class, str);
    }

    public DuxAvatarQueueShape(String str, int i) {
    }
}

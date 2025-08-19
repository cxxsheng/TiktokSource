package com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes29.dex */
public abstract class UpdateInfo {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class UpdateType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateType[] $VALUES;
        public static final UpdateType CHANGE;
        public static final UpdateType INSERT;
        public static final UpdateType MOVE;
        public static final UpdateType REMOVE;

        public static EnumEntries<UpdateType> getEntries() {
            return $ENTRIES;
        }

        public static UpdateType[] values() {
            return (UpdateType[]) $VALUES.clone();
        }

        static {
            UpdateType updateType = new UpdateType("CHANGE", 0);
            CHANGE = updateType;
            UpdateType updateType2 = new UpdateType("INSERT", 1);
            INSERT = updateType2;
            UpdateType updateType3 = new UpdateType("MOVE", 2);
            MOVE = updateType3;
            UpdateType updateType4 = new UpdateType("REMOVE", 3);
            REMOVE = updateType4;
            UpdateType[] updateTypeArr = {updateType, updateType2, updateType3, updateType4};
            $VALUES = updateTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateTypeArr);
        }

        public static UpdateType valueOf(String str) {
            return (UpdateType) Enum.valueOf(UpdateType.class, str);
        }

        public UpdateType(String str, int i) {
        }
    }
}

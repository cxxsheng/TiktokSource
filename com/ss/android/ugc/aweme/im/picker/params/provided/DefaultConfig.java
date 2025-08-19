package com.ss.android.ugc.aweme.im.picker.params.provided;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes6.dex */
public final class DefaultConfig {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HeadEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HeadEnum[] $VALUES;
        public static final HeadEnum DEFAULT;
        public static final HeadEnum FRIEND;
        public static final HeadEnum RECENT;
        public final String headId;

        public static EnumEntries<HeadEnum> getEntries() {
            return $ENTRIES;
        }

        public final String getHeadId() {
            return this.headId;
        }

        public static HeadEnum[] values() {
            return (HeadEnum[]) $VALUES.clone();
        }

        static {
            HeadEnum headEnum = new HeadEnum("RECENT", 0, "最近聊天");
            RECENT = headEnum;
            HeadEnum headEnum2 = new HeadEnum("FRIEND", 1, "互关朋友");
            FRIEND = headEnum2;
            HeadEnum headEnum3 = new HeadEnum("DEFAULT", 2, "#");
            DEFAULT = headEnum3;
            HeadEnum[] headEnumArr = {headEnum, headEnum2, headEnum3};
            $VALUES = headEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(headEnumArr);
        }

        public static HeadEnum valueOf(String str) {
            return (HeadEnum) Enum.valueOf(HeadEnum.class, str);
        }

        public HeadEnum(String str, int i, String str2) {
            this.headId = str2;
        }
    }
}

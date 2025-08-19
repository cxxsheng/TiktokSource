package com.ss.android.ugc.aweme.im.group.impl.common.picker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes6.dex */
public final class GroupMemberContactPickerHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HeadRoleEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HeadRoleEnum[] $VALUES;
        public static final HeadRoleEnum MANAGER;
        public static final HeadRoleEnum ORDINARY;
        public static final HeadRoleEnum OWNER;
        public final String headId;

        public static EnumEntries<HeadRoleEnum> getEntries() {
            return $ENTRIES;
        }

        public final String getHeadId() {
            return this.headId;
        }

        public static HeadRoleEnum[] values() {
            return (HeadRoleEnum[]) $VALUES.clone();
        }

        static {
            HeadRoleEnum headRoleEnum = new HeadRoleEnum("OWNER", 0, "群主");
            OWNER = headRoleEnum;
            HeadRoleEnum headRoleEnum2 = new HeadRoleEnum("MANAGER", 1, "管理员");
            MANAGER = headRoleEnum2;
            HeadRoleEnum headRoleEnum3 = new HeadRoleEnum("ORDINARY", 2, "群成员");
            ORDINARY = headRoleEnum3;
            HeadRoleEnum[] headRoleEnumArr = {headRoleEnum, headRoleEnum2, headRoleEnum3};
            $VALUES = headRoleEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(headRoleEnumArr);
        }

        public static HeadRoleEnum valueOf(String str) {
            return (HeadRoleEnum) Enum.valueOf(HeadRoleEnum.class, str);
        }

        public HeadRoleEnum(String str, int i, String str2) {
            this.headId = str2;
        }
    }
}

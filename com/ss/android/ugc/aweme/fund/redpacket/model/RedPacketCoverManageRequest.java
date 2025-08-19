package com.ss.android.ugc.aweme.fund.redpacket.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RedPacketCoverManageRequest {
    public final String LIZ;
    public final int LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class OptType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OptType[] $VALUES;
        public static final OptType CHANGE_STATUS;
        public static final OptType DELETE;
        public static final OptType DETAILS;
        public static final OptType RECEIVE;
        public final int status;

        public static EnumEntries<OptType> getEntries() {
            return $ENTRIES;
        }

        public final int getStatus() {
            return this.status;
        }

        public static OptType[] values() {
            return (OptType[]) $VALUES.clone();
        }

        static {
            OptType optType = new OptType("DETAILS", 0, 1);
            DETAILS = optType;
            OptType optType2 = new OptType("RECEIVE", 1, 2);
            RECEIVE = optType2;
            OptType optType3 = new OptType("DELETE", 2, 3);
            DELETE = optType3;
            OptType optType4 = new OptType("CHANGE_STATUS", 3, 4);
            CHANGE_STATUS = optType4;
            OptType[] optTypeArr = {optType, optType2, optType3, optType4};
            $VALUES = optTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(optTypeArr);
        }

        public static OptType valueOf(String str) {
            return (OptType) Enum.valueOf(OptType.class, str);
        }

        public OptType(String str, int i, int i2) {
            this.status = i2;
        }
    }

    public RedPacketCoverManageRequest(String coverId, int i) {
        Intrinsics.checkNotNullParameter(coverId, "coverId");
        this.LIZ = coverId;
        this.LIZIZ = i;
    }
}

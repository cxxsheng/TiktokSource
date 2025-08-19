package com.ss.android.ugc.aweme.poi.anchor.common.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class EntranceNoticeInfo {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final Type LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EntranceNoticeInfo)) {
            return false;
        }
        EntranceNoticeInfo entranceNoticeInfo = (EntranceNoticeInfo) obj;
        return this.LIZ == entranceNoticeInfo.LIZ && Intrinsics.areEqual(this.LIZIZ, entranceNoticeInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, entranceNoticeInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, entranceNoticeInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, entranceNoticeInfo.LJ) && Intrinsics.areEqual(this.LJFF, entranceNoticeInfo.LJFF) && Intrinsics.areEqual(this.LJI, entranceNoticeInfo.LJI) && Intrinsics.areEqual(this.LJII, entranceNoticeInfo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, entranceNoticeInfo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, entranceNoticeInfo.LJIIIZ) && this.LJIIJ == entranceNoticeInfo.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "EntranceNoticeInfo(type=" + this.LIZ + ", violationTime=" + this.LIZIZ + ", reason=" + this.LIZJ + ", punishment=" + this.LIZLLL + ", punishmentId=" + this.LJ + ", appealDeadTime=" + this.LJFF + ", schema=" + this.LJI + ", detailSchema=" + this.LJII + ", beginTime=" + this.LJIIIIZZ + ", endTime=" + this.LJIIIZ + ", source=" + this.LJIIJ + ')';
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type CpsRestrict;
        public static final Type Default;
        public static final Type GovernNotice;
        public final int value;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("Default", 0, 0);
            Default = type;
            Type type2 = new Type("GovernNotice", 1, 1);
            GovernNotice = type2;
            Type type3 = new Type("CpsRestrict", 2, 2);
            CpsRestrict = type3;
            Type[] typeArr = {type, type2, type3};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public EntranceNoticeInfo() {
        this(Type.Default, "", "", "", "", "", "", "", "", "", 0);
    }

    public EntranceNoticeInfo(Type type, String violationTime, String reason, String punishment, String punishmentId, String appealDeadTime, String schema, String detailSchema, String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(violationTime, "violationTime");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(punishment, "punishment");
        Intrinsics.checkNotNullParameter(punishmentId, "punishmentId");
        Intrinsics.checkNotNullParameter(appealDeadTime, "appealDeadTime");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(detailSchema, "detailSchema");
        this.LIZ = type;
        this.LIZIZ = violationTime;
        this.LIZJ = reason;
        this.LIZLLL = punishment;
        this.LJ = punishmentId;
        this.LJFF = appealDeadTime;
        this.LJI = schema;
        this.LJII = detailSchema;
        this.LJIIIIZZ = str;
        this.LJIIIZ = str2;
        this.LJIIJ = i;
    }
}

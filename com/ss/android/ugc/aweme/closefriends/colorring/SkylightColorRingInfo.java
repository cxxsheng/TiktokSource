package com.ss.android.ugc.aweme.closefriends.colorring;

import X.C1853130yDM;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes31.dex */
public final class SkylightColorRingInfo extends C1853130yDM {
    public final String LIZLLL;
    public final Integer LJ;
    public final Boolean LJFF;
    public final Boolean LJI;
    public final Boolean LJII;
    public final boolean LJIIIIZZ;

    public SkylightColorRingInfo() {
        this(null, null, null, null, null, null, false, NitaOptAB.OPEN_ALL);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TopWindowType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TopWindowType[] $VALUES;
        public static final TopWindowType CloseFriend;
        public static final TopWindowType DEFAULT;
        public static final TopWindowType PastMemory;
        public static final TopWindowType PromoteInfo;
        public static final TopWindowType SelfInvisibleAvatar;
        public static final TopWindowType UserVirtual;
        public final int type;

        public static EnumEntries<TopWindowType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static TopWindowType[] values() {
            return (TopWindowType[]) $VALUES.clone();
        }

        static {
            TopWindowType topWindowType = new TopWindowType("DEFAULT", 0, -1);
            DEFAULT = topWindowType;
            TopWindowType topWindowType2 = new TopWindowType("PromoteInfo", 1, 1);
            PromoteInfo = topWindowType2;
            TopWindowType topWindowType3 = new TopWindowType("CloseFriend", 2, 2);
            CloseFriend = topWindowType3;
            TopWindowType topWindowType4 = new TopWindowType("UserVirtual", 3, 5);
            UserVirtual = topWindowType4;
            TopWindowType topWindowType5 = new TopWindowType("PastMemory", 4, 11);
            PastMemory = topWindowType5;
            TopWindowType topWindowType6 = new TopWindowType("SelfInvisibleAvatar", 5, 15);
            SelfInvisibleAvatar = topWindowType6;
            TopWindowType[] topWindowTypeArr = {topWindowType, topWindowType2, topWindowType3, topWindowType4, topWindowType5, topWindowType6};
            $VALUES = topWindowTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(topWindowTypeArr);
        }

        public static TopWindowType valueOf(String str) {
            return (TopWindowType) Enum.valueOf(TopWindowType.class, str);
        }

        public TopWindowType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    @Override // X.C1853130yDM
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightColorRingInfo {uid = ");
        sb.append(this.LIZ);
        sb.append(", lottieAnim = ");
        sb.append(this.LIZLLL);
        sb.append(", topWindowType = ");
        sb.append(this.LJ);
        sb.append(", }");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SkylightColorRingInfo(String str, Integer num, Boolean bool, Boolean bool2, Boolean bool3, String str2, boolean z, int i) {
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? -1 : num;
        bool = (i & 4) != 0 ? Boolean.FALSE : bool;
        bool2 = (i & 8) != 0 ? Boolean.FALSE : bool2;
        bool3 = (i & 16) != 0 ? Boolean.FALSE : bool3;
        str2 = (i & 32) != 0 ? "" : str2;
        z = (i & 64) != 0 ? false : z;
        super(str2, 6);
        this.LIZLLL = str;
        this.LJ = num;
        this.LJFF = bool;
        this.LJI = bool2;
        this.LJII = bool3;
        this.LJIIIIZZ = z;
    }
}

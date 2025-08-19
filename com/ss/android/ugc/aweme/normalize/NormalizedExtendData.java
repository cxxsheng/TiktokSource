package com.ss.android.ugc.aweme.normalize;

import X.C1132900fTh;
import X.C1133130fU4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class NormalizedExtendData {
    public final C1133130fU4 LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public Map<String, String> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public NormalizedExtendData() {
        this(null, 0 == true ? 1 : 0, 0L, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NormalizedExtendData)) {
            return false;
        }
        NormalizedExtendData normalizedExtendData = (NormalizedExtendData) obj;
        return Intrinsics.areEqual(this.LIZ, normalizedExtendData.LIZ) && Intrinsics.areEqual(this.LIZIZ, normalizedExtendData.LIZIZ) && this.LIZJ == normalizedExtendData.LIZJ && this.LIZLLL == normalizedExtendData.LIZLLL && Intrinsics.areEqual(this.LJ, normalizedExtendData.LJ) && Intrinsics.areEqual(this.LJFF, normalizedExtendData.LJFF);
    }

    public final int hashCode() {
        C1133130fU4 c1133130fU4 = this.LIZ;
        int iHashCode = (((c1133130fU4 == null ? 0 : c1133130fU4.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        long j = this.LIZJ;
        int iHashCode2 = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalizedExtendData(pendantExtendData=");
        sb.append(this.LIZ);
        sb.append(", bizType=");
        sb.append(this.LIZIZ);
        sb.append(", showMills=");
        sb.append(this.LIZJ);
        sb.append(", priority=");
        sb.append(this.LIZLLL);
        sb.append(", extendType=");
        sb.append(this.LJ);
        sb.append(", logExtra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ExtendType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExtendType[] $VALUES;
        public static final ExtendType BUBBLE;
        public static final ExtendType GUIDE;
        public static final ExtendType NORMAL;
        public static final ExtendType PERMANENT;
        public final String type;

        public static EnumEntries<ExtendType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static ExtendType[] values() {
            return (ExtendType[]) $VALUES.clone();
        }

        static {
            ExtendType extendType = new ExtendType("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
            NORMAL = extendType;
            ExtendType extendType2 = new ExtendType("GUIDE", 1, "guide");
            GUIDE = extendType2;
            ExtendType extendType3 = new ExtendType("BUBBLE", 2, "bubble");
            BUBBLE = extendType3;
            ExtendType extendType4 = new ExtendType("PERMANENT", 3, "permanent");
            PERMANENT = extendType4;
            ExtendType[] extendTypeArr = {extendType, extendType2, extendType3, extendType4};
            $VALUES = extendTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(extendTypeArr);
        }

        public static ExtendType valueOf(String str) {
            return (ExtendType) Enum.valueOf(ExtendType.class, str);
        }

        public ExtendType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    public final boolean LIZ() {
        return Intrinsics.areEqual(this.LJ, ExtendType.BUBBLE.getType());
    }

    public final boolean LIZIZ() {
        return Intrinsics.areEqual(this.LJ, ExtendType.GUIDE.getType());
    }

    public final boolean LIZLLL() {
        return Intrinsics.areEqual(this.LJ, ExtendType.PERMANENT.getType());
    }

    public final boolean LIZJ(NormalizedExtendData normalizedExtendData) {
        if (normalizedExtendData != null) {
            if (LIZ()) {
                if (LIZ()) {
                    if (this.LIZLLL <= normalizedExtendData.LIZLLL) {
                        return false;
                    }
                } else {
                    LIZLLL();
                    return true;
                }
            } else {
                if (LIZLLL()) {
                    if (!LIZ() && LIZLLL() && this.LIZLLL > normalizedExtendData.LIZLLL) {
                        return true;
                    }
                    return false;
                }
                if (!LIZ()) {
                    if (LIZLLL() || this.LIZLLL > normalizedExtendData.LIZLLL) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    public final boolean LJ(String str, String str2, String str3) {
        C1133130fU4 c1133130fU4;
        if (str.length() != 0 && Intrinsics.areEqual(str, this.LIZIZ) && (c1133130fU4 = this.LIZ) != null) {
            C1132900fTh c1132900fTh = c1133130fU4.LIZ;
            if (c1132900fTh != null && c1132900fTh.LIZJ(str2, str3)) {
                return true;
            }
            C1132900fTh c1132900fTh2 = c1133130fU4.LIZIZ;
            if (c1132900fTh2 != null && c1132900fTh2.LIZJ(str2, str3)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public NormalizedExtendData(C1133130fU4 c1133130fU4, String bizType, long j, int i, String extendType, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        Intrinsics.checkNotNullParameter(extendType, "extendType");
        this.LIZ = c1133130fU4;
        this.LIZIZ = bizType;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = extendType;
        this.LJFF = map;
    }

    public /* synthetic */ NormalizedExtendData(C1133130fU4 c1133130fU4, String str, long j, int i, String str2, Map map, int i2) {
        this((i2 & 1) != 0 ? null : c1133130fU4, (i2 & 2) != 0 ? "default" : str, (i2 & 4) != 0 ? PageSessionHandleDelay.DEFAULT : j, (i2 & 8) != 0 ? 0 : i, (i2 & 16) != 0 ? ExtendType.NORMAL.getType() : str2, (i2 & 32) == 0 ? map : null);
    }
}

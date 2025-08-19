package com.ss.android.ugc.aweme.model.pendant_template;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class DylitePendantIcon {

    @SerializedName("icon_url")
    public final String LIZ;

    @SerializedName("icon_width")
    public final int LIZIZ;

    @SerializedName("icon_height")
    public final int LIZJ;

    @SerializedName("icon_margin_left")
    public final int LIZLLL;

    @SerializedName("icon_gravity")
    public final String LJ;

    @SerializedName("default_icon")
    public Integer LJFF;

    @SerializedName("default_icon_color")
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DylitePendantIcon)) {
            return false;
        }
        DylitePendantIcon dylitePendantIcon = (DylitePendantIcon) obj;
        return Intrinsics.areEqual(this.LIZ, dylitePendantIcon.LIZ) && this.LIZIZ == dylitePendantIcon.LIZIZ && this.LIZJ == dylitePendantIcon.LIZJ && this.LIZLLL == dylitePendantIcon.LIZLLL && Intrinsics.areEqual(this.LJ, dylitePendantIcon.LJ) && Intrinsics.areEqual(this.LJFF, dylitePendantIcon.LJFF) && Intrinsics.areEqual(this.LJI, dylitePendantIcon.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJI;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DylitePendantIcon(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", iconWidth=");
        sb.append(this.LIZIZ);
        sb.append(", iconHeight=");
        sb.append(this.LIZJ);
        sb.append(", iconMarginLeft=");
        sb.append(this.LIZLLL);
        sb.append(", iconGravity=");
        sb.append(this.LJ);
        sb.append(", defaultIcon=");
        sb.append(this.LJFF);
        sb.append(", defaultIconColor=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class IconGravity {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IconGravity[] $VALUES;
        public static final IconGravity END;
        public static final IconGravity START;
        public final String gravity;

        public static EnumEntries<IconGravity> getEntries() {
            return $ENTRIES;
        }

        public final String getGravity() {
            return this.gravity;
        }

        public static IconGravity[] values() {
            return (IconGravity[]) $VALUES.clone();
        }

        static {
            IconGravity iconGravity = new IconGravity("START", 0, "start");
            START = iconGravity;
            IconGravity iconGravity2 = new IconGravity("END", 1, "end");
            END = iconGravity2;
            IconGravity[] iconGravityArr = {iconGravity, iconGravity2};
            $VALUES = iconGravityArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iconGravityArr);
        }

        public static IconGravity valueOf(String str) {
            return (IconGravity) Enum.valueOf(IconGravity.class, str);
        }

        public IconGravity(String str, int i, String str2) {
            this.gravity = str2;
        }
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public DylitePendantIcon() {
        this(null, 0, 0, 0, null, null, null);
    }

    public DylitePendantIcon(String str, int i, int i2, int i3, String str2, Integer num, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str2;
        this.LJFF = num;
        this.LJI = str3;
    }
}

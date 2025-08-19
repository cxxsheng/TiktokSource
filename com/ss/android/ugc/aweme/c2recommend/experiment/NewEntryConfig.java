package com.ss.android.ugc.aweme.c2recommend.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NewEntryConfig {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("new_entry")
    public final int LIZIZ;

    @SerializedName("switch_button")
    public final int LIZJ;

    @SerializedName("has_anim")
    public final int LIZLLL;

    @SerializedName("anim_opt_type")
    public final int LJ;

    @SerializedName("entry_detail")
    public final Map<String, Object> LJFF;

    @SerializedName("button_detail")
    public final Map<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewEntryConfig)) {
            return false;
        }
        NewEntryConfig newEntryConfig = (NewEntryConfig) obj;
        return this.LIZ == newEntryConfig.LIZ && this.LIZIZ == newEntryConfig.LIZIZ && this.LIZJ == newEntryConfig.LIZJ && this.LIZLLL == newEntryConfig.LIZLLL && this.LJ == newEntryConfig.LJ && Intrinsics.areEqual(this.LJFF, newEntryConfig.LJFF) && Intrinsics.areEqual(this.LJI, newEntryConfig.LJI);
    }

    public final int hashCode() {
        int i = ((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        Map<String, Object> map = this.LJFF;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJI;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewEntryConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", newEntry=");
        sb.append(this.LIZIZ);
        sb.append(", switchButton=");
        sb.append(this.LIZJ);
        sb.append(", hasAnim=");
        sb.append(this.LIZLLL);
        sb.append(", animOptType=");
        sb.append(this.LJ);
        sb.append(", entryDetail=");
        sb.append(this.LJFF);
        sb.append(", buttonDetail=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJI;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final Map<String, Object> LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZJ;
    }

    /* loaded from: classes11.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class EntryType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ EntryType[] $VALUES;
            public static final EntryType ICON_AND_TEXT;
            public static final EntryType ONLY_ICON;

            public static EnumEntries<EntryType> getEntries() {
                return $ENTRIES;
            }

            public static EntryType[] values() {
                return (EntryType[]) $VALUES.clone();
            }

            static {
                EntryType entryType = new EntryType("ICON_AND_TEXT", 0);
                ICON_AND_TEXT = entryType;
                EntryType entryType2 = new EntryType("ONLY_ICON", 1);
                ONLY_ICON = entryType2;
                EntryType[] entryTypeArr = {entryType, entryType2};
                $VALUES = entryTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(entryTypeArr);
            }

            public static EntryType valueOf(String str) {
                return (EntryType) Enum.valueOf(EntryType.class, str);
            }

            public EntryType(String str, int i) {
            }
        }
    }

    public NewEntryConfig() {
        this(0, 1, 1, 1, 0, MapsKt__MapsKt.mapOf(TuplesKt.to("icon", ""), TuplesKt.to("text", "双列"), TuplesKt.to("background", "#26161823"), TuplesKt.to("radius", Float.valueOf(10.0f)), TuplesKt.to("type", Integer.valueOf(Companion.EntryType.ICON_AND_TEXT.ordinal()))), MapsKt__MapsKt.mapOf(TuplesKt.to("icon_mid", ""), TuplesKt.to("icon_right", ""), TuplesKt.to("text", "切换模式"), TuplesKt.to("disable_fold", ProfileManager.VERSION)));
    }

    public NewEntryConfig(int i, int i2, int i3, int i4, int i5, Map<String, ? extends Object> map, Map<String, String> map2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = map;
        this.LJI = map2;
    }
}

package com.ss.android.ugc.aweme.anchor.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorTab {

    @SerializedName("id")
    public String LIZ;

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName("url")
    public String LIZJ;

    @SerializedName("type")
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorTab)) {
            return false;
        }
        AnchorTab anchorTab = (AnchorTab) obj;
        return Intrinsics.areEqual(this.LIZ, anchorTab.LIZ) && Intrinsics.areEqual(this.LIZIZ, anchorTab.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anchorTab.LIZJ) && this.LIZLLL == anchorTab.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorTab(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes33.dex */
    public static final class TabType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabType[] $VALUES;
        public static final TabType MiniApp;
        public static final TabType TalentPromote;
        public final int type;

        public static EnumEntries<TabType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static TabType[] values() {
            return (TabType[]) $VALUES.clone();
        }

        static {
            TabType tabType = new TabType("MiniApp", 0, 1);
            MiniApp = tabType;
            TabType tabType2 = new TabType("TalentPromote", 1, 2);
            TalentPromote = tabType2;
            TabType[] tabTypeArr = {tabType, tabType2};
            $VALUES = tabTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabTypeArr);
        }

        public static TabType valueOf(String str) {
            return (TabType) Enum.valueOf(TabType.class, str);
        }

        public TabType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public AnchorTab() {
        this(null, null, null, 0);
    }

    public AnchorTab(String str, String str2, String str3, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
    }
}

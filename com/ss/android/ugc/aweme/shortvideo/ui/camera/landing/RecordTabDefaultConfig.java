package com.ss.android.ugc.aweme.shortvideo.ui.camera.landing;

import X.C083O;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class RecordTabDefaultConfig implements Serializable {

    @SerializedName("tab_dot_show")
    public final String tabDotShow;

    @SerializedName("tab_landing")
    public final RecordTabLandingStrategy tabLanding;

    @SerializedName("tab_list")
    public final RecordTabBaseStrategy tabList;

    @SerializedName("tab_name")
    public final Map<String, String> tabName;

    @SerializedName("tab_sort")
    public final RecordTabBaseStrategy tabSort;

    public RecordTabDefaultConfig() {
        this(null, null, null, null, null, 31, null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.tabList, this.tabLanding, this.tabSort, this.tabName, this.tabDotShow};
    }

    public final RecordTabDefaultConfig copy(RecordTabBaseStrategy tabList, RecordTabLandingStrategy tabLanding, RecordTabBaseStrategy tabSort, Map<String, String> tabName, String tabDotShow) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(tabLanding, "tabLanding");
        Intrinsics.checkNotNullParameter(tabSort, "tabSort");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabDotShow, "tabDotShow");
        return new RecordTabDefaultConfig(tabList, tabLanding, tabSort, tabName, tabDotShow);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecordTabDefaultConfig) {
            return CheckNpe.checkEqual(((RecordTabDefaultConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecordTabDefaultConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public final String getTabDotShow() {
        return this.tabDotShow;
    }

    public final RecordTabLandingStrategy getTabLanding() {
        return this.tabLanding;
    }

    public final RecordTabBaseStrategy getTabList() {
        return this.tabList;
    }

    public final Map<String, String> getTabName() {
        return this.tabName;
    }

    public final RecordTabBaseStrategy getTabSort() {
        return this.tabSort;
    }

    public RecordTabDefaultConfig(RecordTabBaseStrategy tabList, RecordTabLandingStrategy tabLanding, RecordTabBaseStrategy tabSort, Map<String, String> tabName, String tabDotShow) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(tabLanding, "tabLanding");
        Intrinsics.checkNotNullParameter(tabSort, "tabSort");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(tabDotShow, "tabDotShow");
        this.tabList = tabList;
        this.tabLanding = tabLanding;
        this.tabSort = tabSort;
        this.tabName = tabName;
        this.tabDotShow = tabDotShow;
    }

    public RecordTabDefaultConfig(RecordTabBaseStrategy recordTabBaseStrategy, RecordTabLandingStrategy recordTabLandingStrategy, RecordTabBaseStrategy recordTabBaseStrategy2, Map map, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? C083O.LIZ : recordTabBaseStrategy, (i & 2) != 0 ? new RecordTabLandingStrategy("", MapsKt__MapsKt.emptyMap()) : recordTabLandingStrategy, (i & 4) != 0 ? C083O.LIZ : recordTabBaseStrategy2, (i & 8) != 0 ? MapsKt__MapsKt.emptyMap() : map, (i & 16) != 0 ? "" : str);
    }
}

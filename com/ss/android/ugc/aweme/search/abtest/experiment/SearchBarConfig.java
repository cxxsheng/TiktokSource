package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C1167700gNp;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes20.dex */
public final class SearchBarConfig implements Serializable {
    public static final C1167700gNp Companion = new Object() { // from class: X.0gNp
    };

    @SerializedName("bg_res")
    public final int bgRes;

    @SerializedName("height")
    public final int height;

    @SerializedName("show_clear_icon")
    public final boolean showClearIcon;

    @SerializedName("show_divider")
    public final boolean showDivider;

    @SerializedName("show_scan_icon")
    public final boolean showScanIcon;

    @SerializedName("show_search_icon")
    public final boolean showSearchIcon;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.bgRes), Integer.valueOf(this.height), Boolean.valueOf(this.showSearchIcon), Boolean.valueOf(this.showScanIcon), Boolean.valueOf(this.showClearIcon), Boolean.valueOf(this.showDivider)};
    }

    public final SearchBarConfig copy(int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        return new SearchBarConfig(i, i2, z, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchBarConfig) {
            return CheckNpe.checkEqual(((SearchBarConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchBarConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final int getBgRes() {
        return this.bgRes;
    }

    public final int getHeight() {
        return this.height;
    }

    public final boolean getShowClearIcon() {
        return this.showClearIcon;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public final boolean getShowScanIcon() {
        return this.showScanIcon;
    }

    public final boolean getShowSearchIcon() {
        return this.showSearchIcon;
    }

    public SearchBarConfig() {
        this(0, 40, true, true, false, false);
    }

    public SearchBarConfig(int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.bgRes = i;
        this.height = i2;
        this.showSearchIcon = z;
        this.showScanIcon = z2;
        this.showClearIcon = z3;
        this.showDivider = z4;
    }
}

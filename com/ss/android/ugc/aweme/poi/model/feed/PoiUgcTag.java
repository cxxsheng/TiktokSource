package com.ss.android.ugc.aweme.poi.model.feed;

import X.C1914610zoW;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcTag implements Serializable {
    public static final C1914610zoW Companion = new Object() { // from class: X.0zoW
    };
    public static final long serialVersionUID = 1;

    @SerializedName("count")
    public int count;

    @SerializedName("display_text")
    public final String displayText;

    @SerializedName("filter_by")
    public final int filterBy;

    @SerializedName("option_type")
    public final int optionType;

    @SerializedName("sort_by")
    public final int sortBy;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.optionType), this.displayText, Integer.valueOf(this.sortBy), Integer.valueOf(this.filterBy), Integer.valueOf(this.count)};
    }

    public final PoiUgcTag copy(int i, String displayText, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        return new PoiUgcTag(i, displayText, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiUgcTag) {
            return CheckNpe.checkEqual(((PoiUgcTag) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiUgcTag:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getCount() {
        return this.count;
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final int getFilterBy() {
        return this.filterBy;
    }

    public final int getOptionType() {
        return this.optionType;
    }

    public final int getSortBy() {
        return this.sortBy;
    }

    public PoiUgcTag() {
        this(0, "", 0, 0, 0);
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public PoiUgcTag(int i, String displayText, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(displayText, "displayText");
        this.optionType = i;
        this.displayText = displayText;
        this.sortBy = i2;
        this.filterBy = i3;
        this.count = i4;
    }
}

package com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes15.dex */
public final class SearchTriggerLineConfig implements Serializable {

    @SerializedName("screen_padding")
    public final int screenPadding;

    @SerializedName("top_line_margin")
    public final int topLineMargin;

    @SerializedName("top_padding")
    public final int topPadding;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.topLineMargin), Integer.valueOf(this.topPadding), Integer.valueOf(this.screenPadding)};
    }

    public final SearchTriggerLineConfig copy(int i, int i2, int i3) {
        return new SearchTriggerLineConfig(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchTriggerLineConfig) {
            return CheckNpe.checkEqual(((SearchTriggerLineConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchTriggerLineConfig:%s,%s,%s", LIZ());
    }

    public final int getScreenPadding() {
        return this.screenPadding;
    }

    public final int getTopLineMargin() {
        return this.topLineMargin;
    }

    public final int getTopPadding() {
        return this.topPadding;
    }

    public SearchTriggerLineConfig(int i, int i2, int i3) {
        this.topLineMargin = i;
        this.topPadding = i2;
        this.screenPadding = i3;
    }
}

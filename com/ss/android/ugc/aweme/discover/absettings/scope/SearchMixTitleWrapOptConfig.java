package com.ss.android.ugc.aweme.discover.absettings.scope;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class SearchMixTitleWrapOptConfig {

    @SerializedName("is_formatting_optimized")
    public final int isFormattingOptimized;

    @SerializedName("is_truncation_optimized")
    public final int isTruncationOptimized;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.isFormattingOptimized), Integer.valueOf(this.isTruncationOptimized)};
    }

    public final SearchMixTitleWrapOptConfig copy(int i, int i2) {
        return new SearchMixTitleWrapOptConfig(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchMixTitleWrapOptConfig) {
            return CheckNpe.checkEqual(((SearchMixTitleWrapOptConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchMixTitleWrapOptConfig:%s,%s", getObjects());
    }

    public final int isFormattingOptimized() {
        return this.isFormattingOptimized;
    }

    public final int isTruncationOptimized() {
        return this.isTruncationOptimized;
    }

    public SearchMixTitleWrapOptConfig() {
        this(0, 0);
    }

    public SearchMixTitleWrapOptConfig(int i, int i2) {
        this.isFormattingOptimized = i;
        this.isTruncationOptimized = i2;
    }
}

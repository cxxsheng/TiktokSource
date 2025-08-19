package com.ss.android.ugc.aweme.poi.model.feed;

import X.C16D2;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes38.dex */
public final class RankConfig implements Serializable {
    public static final int INNER_STORE_LIST_THEME_DEFAULT = 0;

    @SerializedName("inner_store_list_theme")
    public final int innerStoreListTheme;
    public static final C16D2 Companion = new Object() { // from class: X.16D2
    };
    public static final int INNER_STORE_LIST_THEME_NEW = 1;
    public static final int INNER_STORE_LIST_THEME_NEW_ONLY_TOP = 2;
    public static final int ONLY_RANK_TOP_NUMBER = 10;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.innerStoreListTheme)};
    }

    public final RankConfig copy(int i) {
        return new RankConfig(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RankConfig) {
            return CheckNpe.checkEqual(((RankConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RankConfig:%s", LIZ());
    }

    public final int getInnerStoreListTheme() {
        return this.innerStoreListTheme;
    }

    public RankConfig() {
        this(INNER_STORE_LIST_THEME_DEFAULT);
    }

    public RankConfig(int i) {
        this.innerStoreListTheme = i;
    }
}

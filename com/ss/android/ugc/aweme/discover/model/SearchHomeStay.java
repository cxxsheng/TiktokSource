package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SearchHomeStay implements Serializable {

    @SerializedName("hotel")
    public final HomeStay homeStay;

    public final SearchHomeStay copy(HomeStay homeStay) {
        return new SearchHomeStay(homeStay);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SearchHomeStay) && Intrinsics.areEqual(this.homeStay, ((SearchHomeStay) obj).homeStay);
    }

    public int hashCode() {
        HomeStay homeStay = this.homeStay;
        if (homeStay == null) {
            return 0;
        }
        return homeStay.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchHomeStay(homeStay=");
        sb.append(this.homeStay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HomeStay getHomeStay() {
        return this.homeStay;
    }

    public SearchHomeStay() {
        this(null);
    }

    public SearchHomeStay(HomeStay homeStay) {
        this.homeStay = homeStay;
    }
}

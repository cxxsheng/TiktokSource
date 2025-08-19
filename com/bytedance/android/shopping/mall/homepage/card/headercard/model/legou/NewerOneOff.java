package com.bytedance.android.shopping.mall.homepage.card.headercard.model.legou;

import X.C01PK;
import X.C366001Nn;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NewerOneOff {

    @SerializedName("newer_one_off")
    public final C01PK newerOneOffItem;
    public final C366001Nn theme;

    public final NewerOneOff copy(C01PK c01pk, C366001Nn c366001Nn) {
        return new NewerOneOff(c01pk, c366001Nn);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewerOneOff)) {
            return false;
        }
        NewerOneOff newerOneOff = (NewerOneOff) obj;
        return Intrinsics.areEqual(this.newerOneOffItem, newerOneOff.newerOneOffItem) && Intrinsics.areEqual(this.theme, newerOneOff.theme);
    }

    public int hashCode() {
        C01PK c01pk = this.newerOneOffItem;
        int iHashCode = (c01pk == null ? 0 : c01pk.hashCode()) * 31;
        C366001Nn c366001Nn = this.theme;
        return iHashCode + (c366001Nn != null ? c366001Nn.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewerOneOff(newerOneOffItem=");
        sb.append(this.newerOneOffItem);
        sb.append(", theme=");
        sb.append(this.theme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01PK getNewerOneOffItem() {
        return this.newerOneOffItem;
    }

    public final C366001Nn getTheme() {
        return this.theme;
    }

    public NewerOneOff() {
        this(null, null);
    }

    public NewerOneOff(C01PK c01pk, C366001Nn c366001Nn) {
        this.newerOneOffItem = c01pk;
        this.theme = c366001Nn;
    }
}

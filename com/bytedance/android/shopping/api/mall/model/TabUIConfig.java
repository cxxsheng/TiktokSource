package com.bytedance.android.shopping.api.mall.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class TabUIConfig {

    @SerializedName("margin_left")
    public final int marginLeft;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.marginLeft)};
    }

    public final TabUIConfig copy(int i) {
        return new TabUIConfig(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TabUIConfig) {
            return CheckNpe.checkEqual(((TabUIConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TabUIConfig:%s", getObjects());
    }

    public final int getMarginLeft() {
        return this.marginLeft;
    }

    public TabUIConfig() {
        this(0);
    }

    public TabUIConfig(int i) {
        this.marginLeft = i;
    }
}

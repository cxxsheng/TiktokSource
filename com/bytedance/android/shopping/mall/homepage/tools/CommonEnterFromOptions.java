package com.bytedance.android.shopping.mall.homepage.tools;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class CommonEnterFromOptions {
    public final boolean addPreviousPage;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.addPreviousPage)};
    }

    public final CommonEnterFromOptions copy(boolean z) {
        return new CommonEnterFromOptions(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonEnterFromOptions) {
            return CheckNpe.checkEqual(((CommonEnterFromOptions) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonEnterFromOptions:%s", getObjects());
    }

    public final boolean getAddPreviousPage() {
        return this.addPreviousPage;
    }

    public CommonEnterFromOptions() {
        this(false);
    }

    public CommonEnterFromOptions(boolean z) {
        this.addPreviousPage = z;
    }
}

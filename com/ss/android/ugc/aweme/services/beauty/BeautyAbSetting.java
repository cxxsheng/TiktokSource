package com.ss.android.ugc.aweme.services.beauty;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class BeautyAbSetting {
    public final int abGroup;
    public final boolean isDataSync;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.isDataSync), Integer.valueOf(this.abGroup)};
    }

    public final BeautyAbSetting copy(boolean z, int i) {
        return new BeautyAbSetting(z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BeautyAbSetting) {
            return CheckNpe.checkEqual(((BeautyAbSetting) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BeautyAbSetting:%s,%s", getObjects());
    }

    public final int getAbGroup() {
        return this.abGroup;
    }

    public final boolean isDataSync() {
        return this.isDataSync;
    }

    public BeautyAbSetting() {
        this(false, 0);
    }

    public BeautyAbSetting(boolean z, int i) {
        this.isDataSync = z;
        this.abGroup = i;
    }
}

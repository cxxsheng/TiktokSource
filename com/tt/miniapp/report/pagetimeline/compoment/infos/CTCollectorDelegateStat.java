package com.tt.miniapp.report.pagetimeline.compoment.infos;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes43.dex */
public final class CTCollectorDelegateStat {
    public int count;
    public final JSONArray failList;
    public final String name;
    public int successCount;

    private Object[] getObjects() {
        return new Object[]{this.name, Integer.valueOf(this.count), Integer.valueOf(this.successCount), this.failList};
    }

    public final CTCollectorDelegateStat copy(String name, int i, int i2, JSONArray failList) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(failList, "failList");
        return new CTCollectorDelegateStat(name, i, i2, failList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CTCollectorDelegateStat) {
            return CheckNpe.checkEqual(((CTCollectorDelegateStat) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CTCollectorDelegateStat:%s,%s,%s,%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public final JSONArray getFailList() {
        return this.failList;
    }

    public final String getName() {
        return this.name;
    }

    public final int getSuccessCount() {
        return this.successCount;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setSuccessCount(int i) {
        this.successCount = i;
    }

    public CTCollectorDelegateStat(String name, int i, int i2, JSONArray failList) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(failList, "failList");
        this.name = name;
        this.count = i;
        this.successCount = i2;
        this.failList = failList;
    }
}

package com.ss.android.ugc.aweme.discover.mob;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class Tab {
    public final String tab_name;
    public final int tab_rank;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.tab_rank), this.tab_name};
    }

    public final Tab copy(int i, String tab_name) {
        Intrinsics.checkNotNullParameter(tab_name, "tab_name");
        return new Tab(i, tab_name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Tab) {
            return CheckNpe.checkEqual(((Tab) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Tab:%s,%s", getObjects());
    }

    public final String getTab_name() {
        return this.tab_name;
    }

    public final int getTab_rank() {
        return this.tab_rank;
    }

    public Tab(int i, String tab_name) {
        Intrinsics.checkNotNullParameter(tab_name, "tab_name");
        this.tab_rank = i;
        this.tab_name = tab_name;
    }
}

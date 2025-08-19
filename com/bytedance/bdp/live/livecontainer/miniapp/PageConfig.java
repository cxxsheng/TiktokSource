package com.bytedance.bdp.live.livecontainer.miniapp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes36.dex */
public final class PageConfig {

    @SerializedName("needSnapshot")
    public final boolean needSnapshot;

    @SerializedName("pageStatus")
    public final PageStatus pageStatus;

    private Object[] getObjects() {
        return new Object[]{this.pageStatus, Boolean.valueOf(this.needSnapshot)};
    }

    public final PageConfig copy(PageStatus pageStatus, boolean z) {
        return new PageConfig(pageStatus, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PageConfig) {
            return CheckNpe.checkEqual(((PageConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PageConfig:%s,%s", getObjects());
    }

    public final boolean getNeedSnapshot() {
        return this.needSnapshot;
    }

    public final PageStatus getPageStatus() {
        return this.pageStatus;
    }

    public PageConfig(PageStatus pageStatus, boolean z) {
        this.pageStatus = pageStatus;
        this.needSnapshot = z;
    }
}

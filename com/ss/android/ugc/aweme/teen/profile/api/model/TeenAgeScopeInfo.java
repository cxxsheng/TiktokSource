package com.ss.android.ugc.aweme.teen.profile.api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes22.dex */
public final class TeenAgeScopeInfo implements Serializable {

    @SerializedName("age_scope")
    public final int ageScope;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.ageScope)};
    }

    public final TeenAgeScopeInfo copy(int i) {
        return new TeenAgeScopeInfo(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TeenAgeScopeInfo) {
            return CheckNpe.checkEqual(((TeenAgeScopeInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TeenAgeScopeInfo:%s", getObjects());
    }

    public final int getAgeScope() {
        return this.ageScope;
    }

    public TeenAgeScopeInfo() {
        this(0);
    }

    public TeenAgeScopeInfo(int i) {
        this.ageScope = i;
    }
}

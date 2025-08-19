package com.ss.android.ugc.aweme.ai.recreate;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class AiSearchRecreateParam implements Serializable {

    @SerializedName("page_hash_code")
    public int pageHashCode;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.pageHashCode)};
    }

    public final AiSearchRecreateParam copy(int i) {
        return new AiSearchRecreateParam(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AiSearchRecreateParam) {
            return CheckNpe.checkEqual(((AiSearchRecreateParam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AiSearchRecreateParam:%s", LIZ());
    }

    public final int getPageHashCode() {
        return this.pageHashCode;
    }

    public AiSearchRecreateParam() {
        this(0);
    }

    public final void setPageHashCode(int i) {
        this.pageHashCode = i;
    }

    public AiSearchRecreateParam(int i) {
        this.pageHashCode = i;
    }
}

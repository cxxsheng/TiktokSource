package com.bytedance.bdp.live.livecontainer.miniapp;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Objects;

/* loaded from: classes.dex */
public final class PageParams {

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String LIZ;

    @SerializedName("query")
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PageParams) {
            return CheckNpe.checkEqual(((PageParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageParams:%s,%s", LIZ());
    }

    public final String getPath() {
        return this.LIZ;
    }

    public final String getQuery() {
        return this.LIZIZ;
    }

    public PageParams(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}

package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Data {

    @SerializedName("afr_data")
    public final List<AfrData> afrData;

    @SerializedName("key")
    public final String key;

    private Object[] getObjects() {
        return new Object[]{this.afrData, this.key};
    }

    public final Data copy(List<AfrData> afrData, String key) {
        Intrinsics.checkNotNullParameter(afrData, "afrData");
        Intrinsics.checkNotNullParameter(key, "key");
        return new Data(afrData, key);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Data) {
            return CheckNpe.checkEqual(((Data) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Data:%s,%s", getObjects());
    }

    public final List<AfrData> getAfrData() {
        return this.afrData;
    }

    public final String getKey() {
        return this.key;
    }

    public Data(List<AfrData> afrData, String key) {
        Intrinsics.checkNotNullParameter(afrData, "afrData");
        Intrinsics.checkNotNullParameter(key, "key");
        this.afrData = afrData;
        this.key = key;
    }
}

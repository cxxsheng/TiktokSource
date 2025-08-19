package com.ss.android.ugc.aweme.shortvideo.aigc.model.ret;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class SplitRequestParams {

    @SerializedName("max_entity")
    public final int maxEntity;

    @SerializedName("return_format")
    public final int returnFormat;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.maxEntity), Integer.valueOf(this.returnFormat)};
    }

    public final SplitRequestParams copy(int i, int i2) {
        return new SplitRequestParams(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SplitRequestParams) {
            return CheckNpe.checkEqual(((SplitRequestParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SplitRequestParams:%s,%s", getObjects());
    }

    public final int getMaxEntity() {
        return this.maxEntity;
    }

    public final int getReturnFormat() {
        return this.returnFormat;
    }

    public SplitRequestParams() {
        this(20, 0);
    }

    public SplitRequestParams(int i, int i2) {
        this.maxEntity = i;
        this.returnFormat = i2;
    }
}

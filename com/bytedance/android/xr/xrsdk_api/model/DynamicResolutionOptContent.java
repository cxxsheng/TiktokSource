package com.bytedance.android.xr.xrsdk_api.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DynamicResolutionOptContent {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("option_type")
    public final int optionType;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.optionType), this.extra};
    }

    public final DynamicResolutionOptContent copy(int i, String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new DynamicResolutionOptContent(i, extra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DynamicResolutionOptContent) {
            return CheckNpe.checkEqual(((DynamicResolutionOptContent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DynamicResolutionOptContent:%s,%s", getObjects());
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getOptionType() {
        return this.optionType;
    }

    public DynamicResolutionOptContent() {
        this(DynamicResolutionOptType.INVALID.getOptInt(), "");
    }

    public DynamicResolutionOptContent(int i, String extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.optionType = i;
        this.extra = extra;
    }
}

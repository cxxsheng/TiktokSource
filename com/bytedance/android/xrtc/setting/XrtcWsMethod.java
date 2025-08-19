package com.bytedance.android.xrtc.setting;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class XrtcWsMethod {

    @SerializedName("method")
    public final int method;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public final String path;

    @SerializedName("service")
    public final int service;

    private Object[] getObjects() {
        return new Object[]{this.path, Integer.valueOf(this.service), Integer.valueOf(this.method)};
    }

    public final XrtcWsMethod copy(String path, int i, int i2) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new XrtcWsMethod(path, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrtcWsMethod) {
            return CheckNpe.checkEqual(((XrtcWsMethod) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrtcWsMethod:%s,%s,%s", getObjects());
    }

    public final int getMethod() {
        return this.method;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getService() {
        return this.service;
    }

    public XrtcWsMethod() {
        this("", 1016, -1);
    }

    public XrtcWsMethod(String path, int i, int i2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.service = i;
        this.method = i2;
    }
}

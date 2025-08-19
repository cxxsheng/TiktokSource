package com.bytedance.android.xr.xrsdk_api.model;

import X.C319000CVr;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ExternalInitInfo {
    public static final C319000CVr Companion = new Object() { // from class: X.0CVr
    };
    public String eapp_external_info;
    public int eapp_id;

    public final ExternalInitInfo copy(int i, String str) {
        return new ExternalInitInfo(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExternalInitInfo)) {
            return false;
        }
        ExternalInitInfo externalInitInfo = (ExternalInitInfo) obj;
        return this.eapp_id == externalInitInfo.eapp_id && Intrinsics.areEqual(this.eapp_external_info, externalInitInfo.eapp_external_info);
    }

    public int hashCode() {
        int i = this.eapp_id * 31;
        String str = this.eapp_external_info;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExternalInitInfo(eapp_id=");
        sb.append(this.eapp_id);
        sb.append(", eapp_external_info=");
        sb.append(this.eapp_external_info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEapp_external_info() {
        return this.eapp_external_info;
    }

    public final int getEapp_id() {
        return this.eapp_id;
    }

    public ExternalInitInfo() {
        this(-1, "");
    }

    public final void setEapp_external_info(String str) {
        this.eapp_external_info = str;
    }

    public final void setEapp_id(int i) {
        this.eapp_id = i;
    }

    public ExternalInitInfo(int i, String str) {
        this.eapp_id = i;
        this.eapp_external_info = str;
    }
}

package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UI implements Serializable {

    @SerializedName("container_type")
    public final String containerType;

    @SerializedName("resource_addr")
    public final String resourceAddress;

    public final UI copy(String str, String str2) {
        return new UI(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UI)) {
            return false;
        }
        UI ui = (UI) obj;
        return Intrinsics.areEqual(this.containerType, ui.containerType) && Intrinsics.areEqual(this.resourceAddress, ui.resourceAddress);
    }

    public int hashCode() {
        String str = this.containerType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.resourceAddress;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UI(containerType=");
        sb.append(this.containerType);
        sb.append(", resourceAddress=");
        sb.append(this.resourceAddress);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContainerType() {
        return this.containerType;
    }

    public final String getResourceAddress() {
        return this.resourceAddress;
    }

    public UI() {
        this("native", null);
    }

    public UI(String str, String str2) {
        this.containerType = str;
        this.resourceAddress = str2;
    }
}

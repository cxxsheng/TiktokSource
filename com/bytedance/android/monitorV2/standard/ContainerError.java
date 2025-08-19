package com.bytedance.android.monitorV2.standard;

import com.bytedance.android.monitorV2.entity.ContainerInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ContainerError {
    public final String biz;
    public final int errCode;
    public final String errorMsg;
    public final String virtualAid;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.errCode), this.errorMsg, this.virtualAid, this.biz};
    }

    @Deprecated(message = "Deprecated...")
    public static /* synthetic */ void getVirtualAid$annotations() {
    }

    public final ContainerError copy(int i, String errorMsg, String virtualAid, String biz) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(virtualAid, "virtualAid");
        Intrinsics.checkNotNullParameter(biz, "biz");
        return new ContainerError(i, errorMsg, virtualAid, biz);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ContainerError) {
            return CheckNpe.checkEqual(((ContainerError) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ContainerError:%s,%s,%s,%s", getObjects());
    }

    public final String getBiz() {
        return this.biz;
    }

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getVirtualAid() {
        return this.virtualAid;
    }

    public final ContainerInfo toContainerInfo() {
        return new ContainerInfo((Map<String, ? extends Object>) MapsKt__MapsKt.mapOf(TuplesKt.to("container_load_error_code", Integer.valueOf(this.errCode)), TuplesKt.to("container_load_error_msg", this.errorMsg)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContainerError(int i, String errorMsg) {
        this(i, errorMsg, "", "");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ContainerError(int i, String errorMsg, String virtualAid) {
        this(i, errorMsg, virtualAid, "");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(virtualAid, "virtualAid");
    }

    public ContainerError(int i, String errorMsg, String virtualAid, String biz) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(virtualAid, "virtualAid");
        Intrinsics.checkNotNullParameter(biz, "biz");
        this.errCode = i;
        this.errorMsg = errorMsg;
        this.virtualAid = virtualAid;
        this.biz = biz;
    }
}

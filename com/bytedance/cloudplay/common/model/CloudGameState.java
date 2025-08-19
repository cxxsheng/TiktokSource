package com.bytedance.cloudplay.common.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameState {
    public String businessParams;
    public String clientRtcUserId;
    public String codecType;
    public String core;
    public final String initLogId;
    public boolean isArchiveGame;
    public boolean isPodReconnect;
    public String mergeStreamToken;
    public boolean needClientLaunchAuth;
    public String planId;
    public String podDc;
    public String podDeviceModel;
    public String podGpuInfo;
    public String podId;
    public String podRtcUserId;
    public String productId;
    public String roomId;
    public int supplierSdkType;

    private Object[] getObjects() {
        return new Object[]{this.initLogId};
    }

    public final CloudGameState copy(String initLogId) {
        Intrinsics.checkNotNullParameter(initLogId, "initLogId");
        return new CloudGameState(initLogId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloudGameState) {
            return CheckNpe.checkEqual(((CloudGameState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CloudGameState:%s", getObjects());
    }

    public final String getBusinessParams() {
        return this.businessParams;
    }

    public final String getClientRtcUserId() {
        return this.clientRtcUserId;
    }

    public final String getCodecType() {
        return this.codecType;
    }

    public final String getCore() {
        return this.core;
    }

    public final String getInitLogId() {
        return this.initLogId;
    }

    public final String getMergeStreamToken() {
        return this.mergeStreamToken;
    }

    public final boolean getNeedClientLaunchAuth() {
        return this.needClientLaunchAuth;
    }

    public final String getPlanId() {
        return this.planId;
    }

    public final String getPodDc() {
        return this.podDc;
    }

    public final String getPodDeviceModel() {
        return this.podDeviceModel;
    }

    public final String getPodGpuInfo() {
        return this.podGpuInfo;
    }

    public final String getPodId() {
        return this.podId;
    }

    public final String getPodRtcUserId() {
        return this.podRtcUserId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final int getSupplierSdkType() {
        return this.supplierSdkType;
    }

    public final boolean isArchiveGame() {
        return this.isArchiveGame;
    }

    public final boolean isPodReconnect() {
        return this.isPodReconnect;
    }

    public final void setArchiveGame(boolean z) {
        this.isArchiveGame = z;
    }

    public final void setNeedClientLaunchAuth(boolean z) {
        this.needClientLaunchAuth = z;
    }

    public final void setPlanId(String str) {
        this.planId = str;
    }

    public final void setPodDc(String str) {
        this.podDc = str;
    }

    public final void setPodDeviceModel(String str) {
        this.podDeviceModel = str;
    }

    public final void setPodGpuInfo(String str) {
        this.podGpuInfo = str;
    }

    public final void setPodId(String str) {
        this.podId = str;
    }

    public final void setPodReconnect(boolean z) {
        this.isPodReconnect = z;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setSupplierSdkType(int i) {
        this.supplierSdkType = i;
    }

    public final void setBusinessParams(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.businessParams = str;
    }

    public final void setClientRtcUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clientRtcUserId = str;
    }

    public final void setCodecType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.codecType = str;
    }

    public final void setCore(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.core = str;
    }

    public final void setMergeStreamToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mergeStreamToken = str;
    }

    public final void setPodRtcUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.podRtcUserId = str;
    }

    public final void setRoomId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.roomId = str;
    }

    public CloudGameState(String initLogId) {
        Intrinsics.checkNotNullParameter(initLogId, "initLogId");
        this.initLogId = initLogId;
        this.codecType = "";
        this.core = "";
        this.roomId = "";
        this.businessParams = "";
        this.mergeStreamToken = "";
        this.clientRtcUserId = "";
        this.podRtcUserId = "";
    }
}

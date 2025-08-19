package com.bytedance.android.xr.business.sync.model;

import X.C01MR;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class BasicInfoSyncData {
    public final String appId;
    public final String did;
    public final String os;
    public final String uid;
    public final String version_code;
    public final C01MR voipBizData;

    private Object[] getObjects() {
        return new Object[]{this.version_code, this.uid, this.did, this.appId, this.os, this.voipBizData};
    }

    public final BasicInfoSyncData copy(String version_code, String uid, String did, String appId, String os, C01MR voipBizData) {
        Intrinsics.checkNotNullParameter(version_code, "version_code");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(voipBizData, "voipBizData");
        return new BasicInfoSyncData(version_code, uid, did, appId, os, voipBizData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BasicInfoSyncData) {
            return CheckNpe.checkEqual(((BasicInfoSyncData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BasicInfoSyncData:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getDid() {
        return this.did;
    }

    public final String getOs() {
        return this.os;
    }

    public final String getUid() {
        return this.uid;
    }

    public final String getVersion_code() {
        return this.version_code;
    }

    public final C01MR getVoipBizData() {
        return this.voipBizData;
    }

    public BasicInfoSyncData(String version_code, String uid, String did, String appId, String os, C01MR voipBizData) {
        Intrinsics.checkNotNullParameter(version_code, "version_code");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(os, "os");
        Intrinsics.checkNotNullParameter(voipBizData, "voipBizData");
        this.version_code = version_code;
        this.uid = uid;
        this.did = did;
        this.appId = appId;
        this.os = os;
        this.voipBizData = voipBizData;
    }
}

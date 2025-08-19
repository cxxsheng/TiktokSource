package com.bytedance.android.xr.business.model;

import com.bytedance.android.xr.business.sync.model.BasicInfoSyncData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrParticipantInfoExt {
    public final BasicInfoSyncData basicInfo;
    public final String basicInfoStr;

    private Object[] getObjects() {
        return new Object[]{this.basicInfo, this.basicInfoStr};
    }

    public final XrParticipantInfoExt copy(BasicInfoSyncData basicInfo, String basicInfoStr) {
        Intrinsics.checkNotNullParameter(basicInfo, "basicInfo");
        Intrinsics.checkNotNullParameter(basicInfoStr, "basicInfoStr");
        return new XrParticipantInfoExt(basicInfo, basicInfoStr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrParticipantInfoExt) {
            return CheckNpe.checkEqual(((XrParticipantInfoExt) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrParticipantInfoExt:%s,%s", getObjects());
    }

    public final BasicInfoSyncData getBasicInfo() {
        return this.basicInfo;
    }

    public final String getBasicInfoStr() {
        return this.basicInfoStr;
    }

    public XrParticipantInfoExt(BasicInfoSyncData basicInfo, String basicInfoStr) {
        Intrinsics.checkNotNullParameter(basicInfo, "basicInfo");
        Intrinsics.checkNotNullParameter(basicInfoStr, "basicInfoStr");
        this.basicInfo = basicInfo;
        this.basicInfoStr = basicInfoStr;
    }
}

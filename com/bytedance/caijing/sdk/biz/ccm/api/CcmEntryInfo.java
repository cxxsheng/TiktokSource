package com.bytedance.caijing.sdk.biz.ccm.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CcmEntryInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String bizScene;
    public final String cityCode;
    public final String cityName;
    public final String mainStatus;
    public final String subStatus;

    public final Object[] LIZ() {
        return new Object[]{this.mainStatus, this.subStatus, this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.cityCode, this.cityName, this.bizScene};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CcmEntryInfo) {
            return CheckNpe.checkEqual(((CcmEntryInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CcmEntryInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getBizScene() {
        return this.bizScene;
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final String getCityName() {
        return this.cityName;
    }

    public final String getCodeNo() {
        return this.LIZLLL;
    }

    public final String getMainStatus() {
        return this.mainStatus;
    }

    public final String getPageFrom() {
        return this.LIZIZ;
    }

    public final String getSource() {
        return this.LIZJ;
    }

    public final String getSubStatus() {
        return this.subStatus;
    }

    public final String getTrafficId() {
        return this.LIZ;
    }

    public CcmEntryInfo(String mainStatus, String subStatus, String trafficId, String pageFrom, String source, String codeNo, String cityCode, String cityName, String bizScene) {
        Intrinsics.checkNotNullParameter(mainStatus, "mainStatus");
        Intrinsics.checkNotNullParameter(subStatus, "subStatus");
        Intrinsics.checkNotNullParameter(trafficId, "trafficId");
        Intrinsics.checkNotNullParameter(pageFrom, "pageFrom");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(codeNo, "codeNo");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        Intrinsics.checkNotNullParameter(cityName, "cityName");
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        this.mainStatus = mainStatus;
        this.subStatus = subStatus;
        this.LIZ = trafficId;
        this.LIZIZ = pageFrom;
        this.LIZJ = source;
        this.LIZLLL = codeNo;
        this.cityCode = cityCode;
        this.cityName = cityName;
        this.bizScene = bizScene;
    }
}

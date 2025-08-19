package com.ss.android.ugc.aweme.services.coverchoose;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CoverEventInfo {
    public final String coverShape;
    public final String detectResult;
    public final String lowQualityDetail;
    public final int lowQualityNum;

    private Object[] getObjects() {
        return new Object[]{this.coverShape, this.detectResult, Integer.valueOf(this.lowQualityNum), this.lowQualityDetail};
    }

    public final CoverEventInfo copy(String coverShape, String detectResult, int i, String lowQualityDetail) {
        Intrinsics.checkNotNullParameter(coverShape, "coverShape");
        Intrinsics.checkNotNullParameter(detectResult, "detectResult");
        Intrinsics.checkNotNullParameter(lowQualityDetail, "lowQualityDetail");
        return new CoverEventInfo(coverShape, detectResult, i, lowQualityDetail);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CoverEventInfo) {
            return CheckNpe.checkEqual(((CoverEventInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CoverEventInfo:%s,%s,%s,%s", getObjects());
    }

    public final String getCoverShape() {
        return this.coverShape;
    }

    public final String getDetectResult() {
        return this.detectResult;
    }

    public final String getLowQualityDetail() {
        return this.lowQualityDetail;
    }

    public final int getLowQualityNum() {
        return this.lowQualityNum;
    }

    public CoverEventInfo() {
        this("", "", -1, "");
    }

    public CoverEventInfo(String coverShape, String detectResult, int i, String lowQualityDetail) {
        Intrinsics.checkNotNullParameter(coverShape, "coverShape");
        Intrinsics.checkNotNullParameter(detectResult, "detectResult");
        Intrinsics.checkNotNullParameter(lowQualityDetail, "lowQualityDetail");
        this.coverShape = coverShape;
        this.detectResult = detectResult;
        this.lowQualityNum = i;
        this.lowQualityDetail = lowQualityDetail;
    }
}

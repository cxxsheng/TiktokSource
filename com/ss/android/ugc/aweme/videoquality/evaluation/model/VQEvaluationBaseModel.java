package com.ss.android.ugc.aweme.videoquality.evaluation.model;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class VQEvaluationBaseModel implements Serializable {
    public final String contentType;
    public final String enterFrom;
    public final String shootWay;

    public final Object[] LIZ() {
        return new Object[]{this.enterFrom, this.shootWay, this.contentType};
    }

    public final VQEvaluationBaseModel copy(String enterFrom, String shootWay, String contentType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        return new VQEvaluationBaseModel(enterFrom, shootWay, contentType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VQEvaluationBaseModel) {
            return CheckNpe.checkEqual(((VQEvaluationBaseModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VQEvaluationBaseModel:%s,%s,%s", LIZ());
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public VQEvaluationBaseModel() {
        this("adb", "video_quality_evaluation", UGCMonitor.TYPE_VIDEO);
    }

    public VQEvaluationBaseModel(String enterFrom, String shootWay, String contentType) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.enterFrom = enterFrom;
        this.shootWay = shootWay;
        this.contentType = contentType;
    }
}

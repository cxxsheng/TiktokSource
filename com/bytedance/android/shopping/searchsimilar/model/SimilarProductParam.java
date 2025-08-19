package com.bytedance.android.shopping.searchsimilar.model;

import X.C0DO0;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SimilarProductParam implements Serializable {
    public static final C0DO0 Companion = new Object() { // from class: X.0DO0
    };
    public final String authorId;
    public final String awemeId;
    public final String enterFrom;
    public String monitorName;
    public final Integer totalPanelHeight;

    public final SimilarProductParam copy(String str, String str2, String str3, Integer num, String monitorName) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        return new SimilarProductParam(str, str2, str3, num, monitorName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarProductParam)) {
            return false;
        }
        SimilarProductParam similarProductParam = (SimilarProductParam) obj;
        return Intrinsics.areEqual(this.awemeId, similarProductParam.awemeId) && Intrinsics.areEqual(this.enterFrom, similarProductParam.enterFrom) && Intrinsics.areEqual(this.authorId, similarProductParam.authorId) && Intrinsics.areEqual(this.totalPanelHeight, similarProductParam.totalPanelHeight) && Intrinsics.areEqual(this.monitorName, similarProductParam.monitorName);
    }

    public int hashCode() {
        String str = this.awemeId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterFrom;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.totalPanelHeight;
        return ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + this.monitorName.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimilarProductParam(awemeId=");
        sb.append(this.awemeId);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", authorId=");
        sb.append(this.authorId);
        sb.append(", totalPanelHeight=");
        sb.append(this.totalPanelHeight);
        sb.append(", monitorName=");
        sb.append(this.monitorName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getMonitorName() {
        return this.monitorName;
    }

    public final Integer getTotalPanelHeight() {
        return this.totalPanelHeight;
    }

    public SimilarProductParam() {
        this(null, null, null, null, "");
    }

    public final void setMonitorName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.monitorName = str;
    }

    public SimilarProductParam(String str, String str2, String str3, Integer num, String monitorName) {
        Intrinsics.checkNotNullParameter(monitorName, "monitorName");
        this.awemeId = str;
        this.enterFrom = str2;
        this.authorId = str3;
        this.totalPanelHeight = num;
        this.monitorName = monitorName;
    }
}

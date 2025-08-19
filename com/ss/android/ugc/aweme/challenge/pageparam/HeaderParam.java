package com.ss.android.ugc.aweme.challenge.pageparam;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.challenge.model.ChallengeDetailParam;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HeaderParam implements Serializable {
    public ButtonType buttonType;
    public final ChallengeDetailParam detailParam;
    public String enterFrom;
    public FilterType filterType;
    public String processId;
    public boolean useNewDescStyle;

    public final HeaderParam copy(ButtonType buttonType, FilterType filterType, boolean z, String str, String str2, ChallengeDetailParam detailParam) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Intrinsics.checkNotNullParameter(detailParam, "detailParam");
        return new HeaderParam(buttonType, filterType, z, str, str2, detailParam);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderParam)) {
            return false;
        }
        HeaderParam headerParam = (HeaderParam) obj;
        return this.buttonType == headerParam.buttonType && this.filterType == headerParam.filterType && this.useNewDescStyle == headerParam.useNewDescStyle && Intrinsics.areEqual(this.enterFrom, headerParam.enterFrom) && Intrinsics.areEqual(this.processId, headerParam.processId) && Intrinsics.areEqual(this.detailParam, headerParam.detailParam);
    }

    public int hashCode() {
        int iHashCode = ((((this.buttonType.hashCode() * 31) + this.filterType.hashCode()) * 31) + (this.useNewDescStyle ? 1231 : 1237)) * 31;
        String str = this.enterFrom;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.processId;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.detailParam.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderParam(buttonType=");
        sb.append(this.buttonType);
        sb.append(", filterType=");
        sb.append(this.filterType);
        sb.append(", useNewDescStyle=");
        sb.append(this.useNewDescStyle);
        sb.append(", enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", processId=");
        sb.append(this.processId);
        sb.append(", detailParam=");
        sb.append(this.detailParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ButtonType getButtonType() {
        return this.buttonType;
    }

    public final ChallengeDetailParam getDetailParam() {
        return this.detailParam;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final FilterType getFilterType() {
        return this.filterType;
    }

    public final String getProcessId() {
        return this.processId;
    }

    public final boolean getUseNewDescStyle() {
        return this.useNewDescStyle;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setProcessId(String str) {
        this.processId = str;
    }

    public final void setUseNewDescStyle(boolean z) {
        this.useNewDescStyle = z;
    }

    public final void setButtonType(ButtonType buttonType) {
        Intrinsics.checkNotNullParameter(buttonType, "<set-?>");
        this.buttonType = buttonType;
    }

    public final void setFilterType(FilterType filterType) {
        Intrinsics.checkNotNullParameter(filterType, "<set-?>");
        this.filterType = filterType;
    }

    public HeaderParam(ButtonType buttonType, FilterType filterType, boolean z, String str, String str2, ChallengeDetailParam detailParam) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Intrinsics.checkNotNullParameter(detailParam, "detailParam");
        this.buttonType = buttonType;
        this.filterType = filterType;
        this.useNewDescStyle = z;
        this.enterFrom = str;
        this.processId = str2;
        this.detailParam = detailParam;
    }
}

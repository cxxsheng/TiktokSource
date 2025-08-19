package com.ss.android.ugc.aweme.port.in.imagetemplate;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ImageTemplateRecommendData {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Long LIZJ;

    public ImageTemplateRecommendData() {
        this(false, null, null, 7, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageTemplateRecommendData)) {
            return false;
        }
        ImageTemplateRecommendData imageTemplateRecommendData = (ImageTemplateRecommendData) obj;
        return this.LIZ == imageTemplateRecommendData.LIZ && Intrinsics.areEqual(this.LIZIZ, imageTemplateRecommendData.LIZIZ) && Intrinsics.areEqual(this.LIZJ, imageTemplateRecommendData.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageTemplateRecommendData(success=");
        sb.append(this.LIZ);
        sb.append(", result=");
        sb.append(this.LIZIZ);
        sb.append(", startTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getResult() {
        return this.LIZIZ;
    }

    public final Long getStartTime() {
        return this.LIZJ;
    }

    public final boolean getSuccess() {
        return this.LIZ;
    }

    public ImageTemplateRecommendData(boolean z, String str, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
        z = (i & 1) != 0 ? false : z;
        str = (i & 2) != 0 ? "bj_recommend" : str;
        l = (i & 4) != 0 ? 0L : l;
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = l;
    }
}

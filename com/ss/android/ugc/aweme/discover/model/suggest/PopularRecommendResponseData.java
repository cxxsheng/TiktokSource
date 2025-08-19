package com.ss.android.ugc.aweme.discover.model.suggest;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class PopularRecommendResponseData {
    public final String emptyReason;
    public final String logId;
    public final TypeWords typeWords;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PopularRecommendResponseData)) {
            return false;
        }
        PopularRecommendResponseData popularRecommendResponseData = (PopularRecommendResponseData) obj;
        return Intrinsics.areEqual(this.typeWords, popularRecommendResponseData.typeWords) && Intrinsics.areEqual(this.logId, popularRecommendResponseData.logId) && Intrinsics.areEqual(this.emptyReason, popularRecommendResponseData.emptyReason);
    }

    public final int hashCode() {
        TypeWords typeWords = this.typeWords;
        int iHashCode = (typeWords == null ? 0 : typeWords.hashCode()) * 31;
        String str = this.logId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.emptyReason;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopularRecommendResponseData(typeWords=");
        sb.append(this.typeWords);
        sb.append(", logId=");
        sb.append(this.logId);
        sb.append(", emptyReason=");
        sb.append(this.emptyReason);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.emptyReason;
    }

    public final String LIZIZ() {
        return this.logId;
    }

    public final TypeWords LIZJ() {
        return this.typeWords;
    }

    public PopularRecommendResponseData() {
        this(null, null, null);
    }

    public PopularRecommendResponseData(TypeWords typeWords, String str, String str2) {
        this.typeWords = typeWords;
        this.logId = str;
        this.emptyReason = str2;
    }
}

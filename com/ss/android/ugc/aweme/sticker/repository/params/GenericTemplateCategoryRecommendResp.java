package com.ss.android.ugc.aweme.sticker.repository.params;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GenericTemplateCategoryRecommendResp {
    public final DataInfosConfig data;
    public final String message;
    public final int status_code;

    public final GenericTemplateCategoryRecommendResp copy(String str, int i, DataInfosConfig dataInfosConfig) {
        return new GenericTemplateCategoryRecommendResp(str, i, dataInfosConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericTemplateCategoryRecommendResp)) {
            return false;
        }
        GenericTemplateCategoryRecommendResp genericTemplateCategoryRecommendResp = (GenericTemplateCategoryRecommendResp) obj;
        return Intrinsics.areEqual(this.message, genericTemplateCategoryRecommendResp.message) && this.status_code == genericTemplateCategoryRecommendResp.status_code && Intrinsics.areEqual(this.data, genericTemplateCategoryRecommendResp.data);
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.status_code) * 31;
        DataInfosConfig dataInfosConfig = this.data;
        return iHashCode + (dataInfosConfig != null ? dataInfosConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateCategoryRecommendResp(message=");
        sb.append(this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final DataInfosConfig getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public GenericTemplateCategoryRecommendResp() {
        this(null, 0, null);
    }

    public GenericTemplateCategoryRecommendResp(String str, int i, DataInfosConfig dataInfosConfig) {
        this.message = str;
        this.status_code = i;
        this.data = dataInfosConfig;
    }
}

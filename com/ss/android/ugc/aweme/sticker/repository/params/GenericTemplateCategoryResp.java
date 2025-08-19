package com.ss.android.ugc.aweme.sticker.repository.params;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GenericTemplateCategoryResp {
    public final List<GenericTemplateCategoryData> data;
    public final String message;
    public final int status_code;

    public final GenericTemplateCategoryResp copy(String str, int i, List<GenericTemplateCategoryData> list) {
        return new GenericTemplateCategoryResp(str, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericTemplateCategoryResp)) {
            return false;
        }
        GenericTemplateCategoryResp genericTemplateCategoryResp = (GenericTemplateCategoryResp) obj;
        return Intrinsics.areEqual(this.message, genericTemplateCategoryResp.message) && this.status_code == genericTemplateCategoryResp.status_code && Intrinsics.areEqual(this.data, genericTemplateCategoryResp.data);
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.status_code) * 31;
        List<GenericTemplateCategoryData> list = this.data;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateCategoryResp(message=");
        sb.append(this.message);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<GenericTemplateCategoryData> getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public GenericTemplateCategoryResp() {
        this(null, 0, null);
    }

    public GenericTemplateCategoryResp(String str, int i, List<GenericTemplateCategoryData> list) {
        this.message = str;
        this.status_code = i;
        this.data = list;
    }
}

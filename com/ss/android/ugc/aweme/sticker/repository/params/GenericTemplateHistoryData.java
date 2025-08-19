package com.ss.android.ugc.aweme.sticker.repository.params;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GenericTemplateHistoryData {
    public final List<CKGenericTemplateModel> loki_template_list;
    public final int status_code;
    public final String status_msg;

    public final GenericTemplateHistoryData copy(String str, int i, List<CKGenericTemplateModel> list) {
        return new GenericTemplateHistoryData(str, i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericTemplateHistoryData)) {
            return false;
        }
        GenericTemplateHistoryData genericTemplateHistoryData = (GenericTemplateHistoryData) obj;
        return Intrinsics.areEqual(this.status_msg, genericTemplateHistoryData.status_msg) && this.status_code == genericTemplateHistoryData.status_code && Intrinsics.areEqual(this.loki_template_list, genericTemplateHistoryData.loki_template_list);
    }

    public int hashCode() {
        String str = this.status_msg;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.status_code) * 31;
        List<CKGenericTemplateModel> list = this.loki_template_list;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateHistoryData(status_msg=");
        sb.append(this.status_msg);
        sb.append(", status_code=");
        sb.append(this.status_code);
        sb.append(", loki_template_list=");
        sb.append(this.loki_template_list);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CKGenericTemplateModel> getLoki_template_list() {
        return this.loki_template_list;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final String getStatus_msg() {
        return this.status_msg;
    }

    public GenericTemplateHistoryData() {
        this(null, 0, null);
    }

    public GenericTemplateHistoryData(String str, int i, List<CKGenericTemplateModel> list) {
        this.status_msg = str;
        this.status_code = i;
        this.loki_template_list = list;
    }
}

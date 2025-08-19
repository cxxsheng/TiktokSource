package com.ss.android.ugc.aweme.sticker.repository.params;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DataInfos {
    public final long cursor;
    public final boolean has_next;
    public final List<CKGenericTemplateModel> template_list;

    public final DataInfos copy(long j, boolean z, List<CKGenericTemplateModel> list) {
        return new DataInfos(j, z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataInfos)) {
            return false;
        }
        DataInfos dataInfos = (DataInfos) obj;
        return this.cursor == dataInfos.cursor && this.has_next == dataInfos.has_next && Intrinsics.areEqual(this.template_list, dataInfos.template_list);
    }

    public int hashCode() {
        long j = this.cursor;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + (this.has_next ? 1231 : 1237)) * 31;
        List<CKGenericTemplateModel> list = this.template_list;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataInfos(cursor=");
        sb.append(this.cursor);
        sb.append(", has_next=");
        sb.append(this.has_next);
        sb.append(", template_list=");
        sb.append(this.template_list);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final boolean getHas_next() {
        return this.has_next;
    }

    public final List<CKGenericTemplateModel> getTemplate_list() {
        return this.template_list;
    }

    public DataInfos() {
        this(0L, false, null);
    }

    public DataInfos(long j, boolean z, List<CKGenericTemplateModel> list) {
        this.cursor = j;
        this.has_next = z;
        this.template_list = list;
    }
}

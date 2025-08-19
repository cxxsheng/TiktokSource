package com.bytedance.android.window.shop.innerflow.repo;

import X.C0NY6;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECWindowInnerFlowComponentDTO extends CommerceBaseResponse {

    @SerializedName("modules")
    public final List<C0NY6> components;

    public final ECWindowInnerFlowComponentDTO copy(List<C0NY6> list) {
        return new ECWindowInnerFlowComponentDTO(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECWindowInnerFlowComponentDTO) && Intrinsics.areEqual(this.components, ((ECWindowInnerFlowComponentDTO) obj).components);
    }

    public int hashCode() {
        List<C0NY6> list = this.components;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECWindowInnerFlowComponentDTO(components=");
        sb.append(this.components);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0NY6> getComponents() {
        return this.components;
    }

    public ECWindowInnerFlowComponentDTO() {
        this(null);
    }

    public ECWindowInnerFlowComponentDTO(List<C0NY6> list) {
        this.components = list;
    }
}

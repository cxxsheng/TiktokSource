package defpackage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class EffectExtra {

    @SerializedName("depend_resource_list")
    public final List<EffectResource> depend_resource_list;

    public final EffectExtra copy(List<EffectResource> list) {
        return new EffectExtra(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EffectExtra) && Intrinsics.areEqual(this.depend_resource_list, ((EffectExtra) obj).depend_resource_list);
    }

    public int hashCode() {
        List<EffectResource> list = this.depend_resource_list;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectExtra(depend_resource_list=");
        sb.append(this.depend_resource_list);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<EffectResource> getDepend_resource_list() {
        return this.depend_resource_list;
    }

    public EffectExtra(List<EffectResource> list) {
        this.depend_resource_list = list;
    }
}

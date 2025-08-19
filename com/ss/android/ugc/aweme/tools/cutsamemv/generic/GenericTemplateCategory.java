package com.ss.android.ugc.aweme.tools.cutsamemv.generic;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GenericTemplateCategory {
    public final String icon_uri;
    public final long id;
    public final boolean is_default;
    public final int is_enterprise;
    public final String name;

    public final GenericTemplateCategory copy(long j, String str, String str2, boolean z, int i) {
        return new GenericTemplateCategory(j, str, str2, z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenericTemplateCategory)) {
            return false;
        }
        GenericTemplateCategory genericTemplateCategory = (GenericTemplateCategory) obj;
        return this.id == genericTemplateCategory.id && Intrinsics.areEqual(this.name, genericTemplateCategory.name) && Intrinsics.areEqual(this.icon_uri, genericTemplateCategory.icon_uri) && this.is_default == genericTemplateCategory.is_default && this.is_enterprise == genericTemplateCategory.is_enterprise;
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.name;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.icon_uri;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.is_default ? 1231 : 1237)) * 31) + this.is_enterprise;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplateCategory(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", icon_uri=");
        sb.append(this.icon_uri);
        sb.append(", is_default=");
        sb.append(this.is_default);
        sb.append(", is_enterprise=");
        sb.append(this.is_enterprise);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getIcon_uri() {
        return this.icon_uri;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean is_default() {
        return this.is_default;
    }

    public final int is_enterprise() {
        return this.is_enterprise;
    }

    public GenericTemplateCategory() {
        this(0L, null, null, false, 0);
    }

    public GenericTemplateCategory(long j, String str, String str2, boolean z, int i) {
        this.id = j;
        this.name = str;
        this.icon_uri = str2;
        this.is_default = z;
        this.is_enterprise = i;
    }
}

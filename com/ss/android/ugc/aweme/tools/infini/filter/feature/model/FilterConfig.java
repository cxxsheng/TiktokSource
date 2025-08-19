package com.ss.android.ugc.aweme.tools.infini.filter.feature.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FilterConfig {
    public List<FilterConfigItem> items;
    public String resource;

    public final FilterConfig copy(String str, List<FilterConfigItem> list) {
        return new FilterConfig(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterConfig)) {
            return false;
        }
        FilterConfig filterConfig = (FilterConfig) obj;
        return Intrinsics.areEqual(this.resource, filterConfig.resource) && Intrinsics.areEqual(this.items, filterConfig.items);
    }

    public int hashCode() {
        String str = this.resource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<FilterConfigItem> list = this.items;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterConfig(resource=");
        sb.append(this.resource);
        sb.append(", items=");
        sb.append(this.items);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* loaded from: classes24.dex */
    public static final class FilterConfigItem {
        public int max;
        public int min;
        public String name;
        public String tag;
        public int value;

        private Object[] getObjects() {
            return new Object[]{Integer.valueOf(this.min), Integer.valueOf(this.max), Integer.valueOf(this.value), this.tag, this.name};
        }

        public final FilterConfigItem copy(int i, int i2, int i3, String tag, String name) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(name, "name");
            return new FilterConfigItem(i, i2, i3, tag, name);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof FilterConfigItem) {
                return CheckNpe.checkEqual(((FilterConfigItem) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("FilterConfig$FilterConfigItem:%s,%s,%s,%s,%s", getObjects());
        }

        public final int getMax() {
            return this.max;
        }

        public final int getMin() {
            return this.min;
        }

        public final String getName() {
            return this.name;
        }

        public final String getTag() {
            return this.tag;
        }

        public final int getValue() {
            return this.value;
        }

        public FilterConfigItem() {
            this(0, 0, 0, "", "");
        }

        public final void setMax(int i) {
            this.max = i;
        }

        public final void setMin(int i) {
            this.min = i;
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public final void setName(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.name = str;
        }

        public final void setTag(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.tag = str;
        }

        public FilterConfigItem(int i, int i2, int i3, String tag, String name) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(name, "name");
            this.min = i;
            this.max = i2;
            this.value = i3;
            this.tag = tag;
            this.name = name;
        }
    }

    public final List<FilterConfigItem> getItems() {
        return this.items;
    }

    public final String getResource() {
        return this.resource;
    }

    public FilterConfig() {
        this(null, null);
    }

    public final void setItems(List<FilterConfigItem> list) {
        this.items = list;
    }

    public final void setResource(String str) {
        this.resource = str;
    }

    public FilterConfig(String str, List<FilterConfigItem> list) {
        this.resource = str;
        this.items = list;
    }
}

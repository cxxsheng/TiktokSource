package com.ss.android.ugc.aweme.beauty;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ComposerBeautyExtraBeautify {
    public List<ItemsBean> items;
    public String resource;

    public static final class ItemsBean {
        public boolean doubleDirection;
        public int max;
        public int min;
        public String name;
        public String tag;
        public int value;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.doubleDirection), Integer.valueOf(this.min), Integer.valueOf(this.max), Integer.valueOf(this.value), this.tag, this.name};
        }

        public final ItemsBean copy(boolean z, int i, int i2, int i3, String tag, String name) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(name, "name");
            return new ItemsBean(z, i, i2, i3, tag, name);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ItemsBean) {
                return CheckNpe.checkEqual(((ItemsBean) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ComposerBeautyExtraBeautify$ItemsBean:%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final boolean getDoubleDirection() {
            return this.doubleDirection;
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

        public ItemsBean() {
            this(false, 0, 0, 0, "", "");
        }

        public final void setDoubleDirection(boolean z) {
            this.doubleDirection = z;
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

        public ItemsBean(boolean z, int i, int i2, int i3, String tag, String name) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(name, "name");
            this.doubleDirection = z;
            this.min = i;
            this.max = i2;
            this.value = i3;
            this.tag = tag;
            this.name = name;
        }
    }

    public final List<ItemsBean> getItems() {
        return this.items;
    }

    public final String getResource() {
        return this.resource;
    }

    public ComposerBeautyExtraBeautify() {
        this(null, null);
    }

    public final void setItems(List<ItemsBean> list) {
        this.items = list;
    }

    public final void setResource(String str) {
        this.resource = str;
    }

    public ComposerBeautyExtraBeautify(String str, List<ItemsBean> list) {
        this.resource = str;
        this.items = list;
    }
}

package com.bytedance.android.shopping.mall.homepage.card.headercard.channel.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Impression {

    @SerializedName("component_id")
    public final String componentId;

    @SerializedName("impression_list")
    public final List<ImpressionItem> impressionList;

    public final Impression copy(String str, List<ImpressionItem> list) {
        return new Impression(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Impression)) {
            return false;
        }
        Impression impression = (Impression) obj;
        return Intrinsics.areEqual(this.componentId, impression.componentId) && Intrinsics.areEqual(this.impressionList, impression.impressionList);
    }

    public int hashCode() {
        String str = this.componentId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ImpressionItem> list = this.impressionList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Impression(componentId=");
        sb.append(this.componentId);
        sb.append(", impressionList=");
        sb.append(this.impressionList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class ImpressionItem {

        @SerializedName("id")
        public final String id;

        @SerializedName("type")
        public final Integer type;

        public final ImpressionItem copy(String str, Integer num) {
            return new ImpressionItem(str, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ImpressionItem)) {
                return false;
            }
            ImpressionItem impressionItem = (ImpressionItem) obj;
            return Intrinsics.areEqual(this.id, impressionItem.id) && Intrinsics.areEqual(this.type, impressionItem.type);
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Integer num = this.type;
            return iHashCode + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ImpressionItem(id=");
            sb.append(this.id);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getId() {
            return this.id;
        }

        public final Integer getType() {
            return this.type;
        }

        public ImpressionItem() {
            this(null, null);
        }

        public ImpressionItem(String str, Integer num) {
            this.id = str;
            this.type = num;
        }
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final List<ImpressionItem> getImpressionList() {
        return this.impressionList;
    }

    public Impression() {
        this(null, null);
    }

    public Impression(String str, List<ImpressionItem> list) {
        this.componentId = str;
        this.impressionList = list;
    }
}

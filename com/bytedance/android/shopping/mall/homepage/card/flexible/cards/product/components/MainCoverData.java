package com.bytedance.android.shopping.mall.homepage.card.flexible.cards.product.components;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MainCoverData {

    @SerializedName("biz_tag")
    public String bizTag;

    @SerializedName("cover_common")
    public final CoverCommon coverCommon;

    @SerializedName("event_names")
    public List<String> eventNames;

    @SerializedName("scene_tag")
    public String sceneTag;

    @SerializedName("schema")
    public Schema schema;

    public final MainCoverData copy(CoverCommon coverCommon, Schema schema, String str, String str2, List<String> list) {
        return new MainCoverData(coverCommon, schema, str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MainCoverData)) {
            return false;
        }
        MainCoverData mainCoverData = (MainCoverData) obj;
        return Intrinsics.areEqual(this.coverCommon, mainCoverData.coverCommon) && Intrinsics.areEqual(this.schema, mainCoverData.schema) && Intrinsics.areEqual(this.bizTag, mainCoverData.bizTag) && Intrinsics.areEqual(this.sceneTag, mainCoverData.sceneTag) && Intrinsics.areEqual(this.eventNames, mainCoverData.eventNames);
    }

    public int hashCode() {
        CoverCommon coverCommon = this.coverCommon;
        int iHashCode = (coverCommon == null ? 0 : coverCommon.hashCode()) * 31;
        Schema schema = this.schema;
        int iHashCode2 = (iHashCode + (schema == null ? 0 : schema.hashCode())) * 31;
        String str = this.bizTag;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sceneTag;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.eventNames;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainCoverData(coverCommon=");
        sb.append(this.coverCommon);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", bizTag=");
        sb.append(this.bizTag);
        sb.append(", sceneTag=");
        sb.append(this.sceneTag);
        sb.append(", eventNames=");
        sb.append(this.eventNames);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBizTag() {
        return this.bizTag;
    }

    public final CoverCommon getCoverCommon() {
        return this.coverCommon;
    }

    public final List<String> getEventNames() {
        return this.eventNames;
    }

    public final String getSceneTag() {
        return this.sceneTag;
    }

    public final Schema getSchema() {
        return this.schema;
    }

    public MainCoverData() {
        this(null, null, null, null, null);
    }

    public final void setBizTag(String str) {
        this.bizTag = str;
    }

    public final void setEventNames(List<String> list) {
        this.eventNames = list;
    }

    public final void setSceneTag(String str) {
        this.sceneTag = str;
    }

    public final void setSchema(Schema schema) {
        this.schema = schema;
    }

    public MainCoverData(CoverCommon coverCommon, Schema schema, String str, String str2, List<String> list) {
        this.coverCommon = coverCommon;
        this.schema = schema;
        this.bizTag = str;
        this.sceneTag = str2;
        this.eventNames = list;
    }
}

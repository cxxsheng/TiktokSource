package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PoiAnchorCommentStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiAnchorCommentStruct> CREATOR = new C445510HSg(PoiAnchorCommentStruct.class);

    @SerializedName("anchor_content_json")
    public final String anchorContentJson;

    @SerializedName("btm_stand_data")
    public final String btmStandData;

    @SerializedName("icon")
    public final com.ss.android.ugc.aweme.share.command.UrlStruct commentIconUrl;

    @SerializedName("icon_dark")
    public final com.ss.android.ugc.aweme.share.command.UrlStruct darkIconUrl;

    @SerializedName("descs")
    public final List<String> desc;

    @SerializedName("gray_label")
    public final String grayLabel;

    @SerializedName("log_extra")
    public final Map<String, String> logExtra;

    @SerializedName("poi_anchor")
    public final PoiAnchorStruct poiAnchor;

    @SerializedName("schema")
    public final PoiSchema schema;

    public final PoiAnchorCommentStruct copy(List<String> list, String str, PoiAnchorStruct poiAnchorStruct, PoiSchema poiSchema, String str2, Map<String, String> map, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, String str3, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct2) {
        return new PoiAnchorCommentStruct(list, str, poiAnchorStruct, poiSchema, str2, map, urlStruct, str3, urlStruct2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiAnchorCommentStruct)) {
            return false;
        }
        PoiAnchorCommentStruct poiAnchorCommentStruct = (PoiAnchorCommentStruct) obj;
        return Intrinsics.areEqual(this.desc, poiAnchorCommentStruct.desc) && Intrinsics.areEqual(this.grayLabel, poiAnchorCommentStruct.grayLabel) && Intrinsics.areEqual(this.poiAnchor, poiAnchorCommentStruct.poiAnchor) && Intrinsics.areEqual(this.schema, poiAnchorCommentStruct.schema) && Intrinsics.areEqual(this.anchorContentJson, poiAnchorCommentStruct.anchorContentJson) && Intrinsics.areEqual(this.logExtra, poiAnchorCommentStruct.logExtra) && Intrinsics.areEqual(this.commentIconUrl, poiAnchorCommentStruct.commentIconUrl) && Intrinsics.areEqual(this.btmStandData, poiAnchorCommentStruct.btmStandData) && Intrinsics.areEqual(this.darkIconUrl, poiAnchorCommentStruct.darkIconUrl);
    }

    public int hashCode() {
        List<String> list = this.desc;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.grayLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PoiAnchorStruct poiAnchorStruct = this.poiAnchor;
        int iHashCode3 = (iHashCode2 + (poiAnchorStruct == null ? 0 : poiAnchorStruct.hashCode())) * 31;
        PoiSchema poiSchema = this.schema;
        int iHashCode4 = (iHashCode3 + (poiSchema == null ? 0 : poiSchema.hashCode())) * 31;
        String str2 = this.anchorContentJson;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.logExtra;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct = this.commentIconUrl;
        int iHashCode7 = (iHashCode6 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        String str3 = this.btmStandData;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct2 = this.darkIconUrl;
        return iHashCode8 + (urlStruct2 != null ? urlStruct2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiAnchorCommentStruct(desc=");
        sb.append(this.desc);
        sb.append(", grayLabel=");
        sb.append(this.grayLabel);
        sb.append(", poiAnchor=");
        sb.append(this.poiAnchor);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", anchorContentJson=");
        sb.append(this.anchorContentJson);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", commentIconUrl=");
        sb.append(this.commentIconUrl);
        sb.append(", btmStandData=");
        sb.append(this.btmStandData);
        sb.append(", darkIconUrl=");
        sb.append(this.darkIconUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.desc);
        parcel.writeString(this.grayLabel);
        parcel.writeParcelable(this.poiAnchor, i);
        parcel.writeParcelable(this.schema, i);
        parcel.writeString(this.anchorContentJson);
        parcel.writeMap(this.logExtra);
        parcel.writeParcelable(this.commentIconUrl, i);
        parcel.writeString(this.btmStandData);
        parcel.writeParcelable(this.darkIconUrl, i);
    }

    public final String getAnchorContentJson() {
        return this.anchorContentJson;
    }

    public final String getBtmStandData() {
        return this.btmStandData;
    }

    public final com.ss.android.ugc.aweme.share.command.UrlStruct getCommentIconUrl() {
        return this.commentIconUrl;
    }

    public final com.ss.android.ugc.aweme.share.command.UrlStruct getDarkIconUrl() {
        return this.darkIconUrl;
    }

    public final List<String> getDesc() {
        return this.desc;
    }

    public final String getGrayLabel() {
        return this.grayLabel;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final PoiAnchorStruct getPoiAnchor() {
        return this.poiAnchor;
    }

    public final PoiSchema getSchema() {
        return this.schema;
    }

    public PoiAnchorCommentStruct() {
        this(null, "", null, null, "", null, null, null, null);
    }

    public PoiAnchorCommentStruct(Parcel parcel) {
        this(null, "", null, null, "", null, null, null, null);
        this.desc = parcel.createStringArrayList();
        this.grayLabel = parcel.readString();
        this.poiAnchor = (PoiAnchorStruct) parcel.readParcelable(PoiAnchorStruct.class.getClassLoader());
        this.schema = (PoiSchema) parcel.readParcelable(PoiSchema.class.getClassLoader());
        this.anchorContentJson = parcel.readString();
        this.logExtra = parcel.readHashMap(PoiAnchorCommentStruct.class.getClassLoader());
        this.commentIconUrl = (com.ss.android.ugc.aweme.share.command.UrlStruct) parcel.readParcelable(com.ss.android.ugc.aweme.share.command.UrlStruct.class.getClassLoader());
        this.btmStandData = parcel.readString();
        this.darkIconUrl = (com.ss.android.ugc.aweme.share.command.UrlStruct) parcel.readParcelable(com.ss.android.ugc.aweme.share.command.UrlStruct.class.getClassLoader());
    }

    public PoiAnchorCommentStruct(List<String> list, String str, PoiAnchorStruct poiAnchorStruct, PoiSchema poiSchema, String str2, Map<String, String> map, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct, String str3, com.ss.android.ugc.aweme.share.command.UrlStruct urlStruct2) {
        this.desc = list;
        this.grayLabel = str;
        this.poiAnchor = poiAnchorStruct;
        this.schema = poiSchema;
        this.anchorContentJson = str2;
        this.logExtra = map;
        this.commentIconUrl = urlStruct;
        this.btmStandData = str3;
        this.darkIconUrl = urlStruct2;
    }
}

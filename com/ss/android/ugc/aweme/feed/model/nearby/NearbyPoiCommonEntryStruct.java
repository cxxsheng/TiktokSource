package com.ss.android.ugc.aweme.feed.model.nearby;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NearbyPoiCommonEntryStruct implements Serializable {

    @SerializedName("schema_type")
    public final int schemaType;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName("text")
    public final String text;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_effect")
    public final int titleEffect;

    public final NearbyPoiCommonEntryStruct copy(int i, String str, String str2, String str3, int i2) {
        return new NearbyPoiCommonEntryStruct(i, str, str2, str3, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyPoiCommonEntryStruct)) {
            return false;
        }
        NearbyPoiCommonEntryStruct nearbyPoiCommonEntryStruct = (NearbyPoiCommonEntryStruct) obj;
        return this.schemaType == nearbyPoiCommonEntryStruct.schemaType && Intrinsics.areEqual(this.schemaUrl, nearbyPoiCommonEntryStruct.schemaUrl) && Intrinsics.areEqual(this.text, nearbyPoiCommonEntryStruct.text) && Intrinsics.areEqual(this.title, nearbyPoiCommonEntryStruct.title) && this.titleEffect == nearbyPoiCommonEntryStruct.titleEffect;
    }

    public int hashCode() {
        int i = this.schemaType * 31;
        String str = this.schemaUrl;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.titleEffect;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPoiCommonEntryStruct(schemaType=");
        sb.append(this.schemaType);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", titleEffect=");
        sb.append(this.titleEffect);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTitleEffect() {
        return this.titleEffect;
    }

    public NearbyPoiCommonEntryStruct() {
        this(0, "", "", "", 0);
    }

    public NearbyPoiCommonEntryStruct(int i, String str, String str2, String str3, int i2) {
        this.schemaType = i;
        this.schemaUrl = str;
        this.text = str2;
        this.title = str3;
        this.titleEffect = i2;
    }
}

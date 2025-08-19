package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiCommonEntryStruct implements Serializable {

    @SerializedName("schema_type")
    public final int schemaType;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final PoiCommonEntryStruct copy(int i, String str, String str2) {
        return new PoiCommonEntryStruct(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCommonEntryStruct)) {
            return false;
        }
        PoiCommonEntryStruct poiCommonEntryStruct = (PoiCommonEntryStruct) obj;
        return this.schemaType == poiCommonEntryStruct.schemaType && Intrinsics.areEqual(this.schemaUrl, poiCommonEntryStruct.schemaUrl) && Intrinsics.areEqual(this.title, poiCommonEntryStruct.title);
    }

    public int hashCode() {
        int i = this.schemaType * 31;
        String str = this.schemaUrl;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCommonEntryStruct(schemaType=");
        sb.append(this.schemaType);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public PoiCommonEntryStruct() {
        this(0, null, null);
    }

    public PoiCommonEntryStruct(int i, String str, String str2) {
        this.schemaType = i;
        this.schemaUrl = str;
        this.title = str2;
    }
}

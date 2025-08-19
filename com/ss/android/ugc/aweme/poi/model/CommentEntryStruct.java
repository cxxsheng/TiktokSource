package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CommentEntryStruct implements Serializable {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String schemaTitle;

    @SerializedName("schema_type")
    public final int schemaType;

    @SerializedName("schema_url")
    public final String schemaUrl;

    public final CommentEntryStruct copy(int i, String str, String str2) {
        return new CommentEntryStruct(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentEntryStruct)) {
            return false;
        }
        CommentEntryStruct commentEntryStruct = (CommentEntryStruct) obj;
        return this.schemaType == commentEntryStruct.schemaType && Intrinsics.areEqual(this.schemaUrl, commentEntryStruct.schemaUrl) && Intrinsics.areEqual(this.schemaTitle, commentEntryStruct.schemaTitle);
    }

    public int hashCode() {
        int i = this.schemaType * 31;
        String str = this.schemaUrl;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.schemaTitle;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentEntryStruct(schemaType=");
        sb.append(this.schemaType);
        sb.append(", schemaUrl=");
        sb.append(this.schemaUrl);
        sb.append(", schemaTitle=");
        sb.append(this.schemaTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchemaTitle() {
        return this.schemaTitle;
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public CommentEntryStruct() {
        this(0, null, null);
    }

    public CommentEntryStruct(int i, String str, String str2) {
        this.schemaType = i;
        this.schemaUrl = str;
        this.schemaTitle = str2;
    }
}

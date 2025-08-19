package com.bytedance.android.shopping.mall.homepage.tools;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class OpenSchemaParams {
    public final String addEcomSceneId;
    public final String addSpecialEcomSceneId;
    public final long clickTime;
    public final String currentEcomSceneId;
    public final String entranceInfo;
    public final String schema;
    public final EcomSceneIdUrlType type;

    public final OpenSchemaParams copy(String schema, long j, String str, String str2, EcomSceneIdUrlType type, String str3, String str4) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(type, "type");
        return new OpenSchemaParams(schema, j, str, str2, type, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenSchemaParams)) {
            return false;
        }
        OpenSchemaParams openSchemaParams = (OpenSchemaParams) obj;
        return Intrinsics.areEqual(this.schema, openSchemaParams.schema) && this.clickTime == openSchemaParams.clickTime && Intrinsics.areEqual(this.entranceInfo, openSchemaParams.entranceInfo) && Intrinsics.areEqual(this.currentEcomSceneId, openSchemaParams.currentEcomSceneId) && this.type == openSchemaParams.type && Intrinsics.areEqual(this.addEcomSceneId, openSchemaParams.addEcomSceneId) && Intrinsics.areEqual(this.addSpecialEcomSceneId, openSchemaParams.addSpecialEcomSceneId);
    }

    public int hashCode() {
        int iHashCode = this.schema.hashCode() * 31;
        long j = this.clickTime;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.entranceInfo;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.currentEcomSceneId;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31;
        String str3 = this.addEcomSceneId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addSpecialEcomSceneId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenSchemaParams(schema=");
        sb.append(this.schema);
        sb.append(", clickTime=");
        sb.append(this.clickTime);
        sb.append(", entranceInfo=");
        sb.append(this.entranceInfo);
        sb.append(", currentEcomSceneId=");
        sb.append(this.currentEcomSceneId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", addEcomSceneId=");
        sb.append(this.addEcomSceneId);
        sb.append(", addSpecialEcomSceneId=");
        sb.append(this.addSpecialEcomSceneId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAddEcomSceneId() {
        return this.addEcomSceneId;
    }

    public final String getAddSpecialEcomSceneId() {
        return this.addSpecialEcomSceneId;
    }

    public final long getClickTime() {
        return this.clickTime;
    }

    public final String getCurrentEcomSceneId() {
        return this.currentEcomSceneId;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final EcomSceneIdUrlType getType() {
        return this.type;
    }

    public OpenSchemaParams(String schema, long j, String str, String str2, EcomSceneIdUrlType type, String str3, String str4) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(type, "type");
        this.schema = schema;
        this.clickTime = j;
        this.entranceInfo = str;
        this.currentEcomSceneId = str2;
        this.type = type;
        this.addEcomSceneId = str3;
        this.addSpecialEcomSceneId = str4;
    }
}

package com.ss.android.ugc.aweme.poi.collect.net;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PoiCollectSceneInfoStruct implements Serializable {

    @SerializedName("schema")
    public final String schema;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("pend_task_counter")
    public final int taskCounter;

    public final PoiCollectSceneInfoStruct copy(int i, int i2, String str) {
        return new PoiCollectSceneInfoStruct(i, i2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiCollectSceneInfoStruct)) {
            return false;
        }
        PoiCollectSceneInfoStruct poiCollectSceneInfoStruct = (PoiCollectSceneInfoStruct) obj;
        return this.statusCode == poiCollectSceneInfoStruct.statusCode && this.taskCounter == poiCollectSceneInfoStruct.taskCounter && Intrinsics.areEqual(this.schema, poiCollectSceneInfoStruct.schema);
    }

    public int hashCode() {
        int i = ((this.statusCode * 31) + this.taskCounter) * 31;
        String str = this.schema;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiCollectSceneInfoStruct(statusCode=");
        sb.append(this.statusCode);
        sb.append(", taskCounter=");
        sb.append(this.taskCounter);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final int getTaskCounter() {
        return this.taskCounter;
    }

    public PoiCollectSceneInfoStruct() {
        this(0, 0, null);
    }

    public PoiCollectSceneInfoStruct(int i, int i2, String str) {
        this.statusCode = i;
        this.taskCounter = i2;
        this.schema = str;
    }
}

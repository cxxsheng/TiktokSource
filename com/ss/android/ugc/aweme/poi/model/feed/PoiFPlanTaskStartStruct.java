package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PoiFPlanTaskStartStruct extends BaseResponse implements Serializable {

    @SerializedName("task_seconds")
    public final int taskSeconds;

    @SerializedName("token")
    public final String token;

    public final PoiFPlanTaskStartStruct copy(String str, int i) {
        return new PoiFPlanTaskStartStruct(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFPlanTaskStartStruct)) {
            return false;
        }
        PoiFPlanTaskStartStruct poiFPlanTaskStartStruct = (PoiFPlanTaskStartStruct) obj;
        return Intrinsics.areEqual(this.token, poiFPlanTaskStartStruct.token) && this.taskSeconds == poiFPlanTaskStartStruct.taskSeconds;
    }

    public int hashCode() {
        String str = this.token;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.taskSeconds;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFPlanTaskStartStruct(token=");
        sb.append(this.token);
        sb.append(", taskSeconds=");
        sb.append(this.taskSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getTaskSeconds() {
        return this.taskSeconds;
    }

    public final String getToken() {
        return this.token;
    }

    public PoiFPlanTaskStartStruct() {
        this("", 0);
    }

    public PoiFPlanTaskStartStruct(String str, int i) {
        this.token = str;
        this.taskSeconds = i;
    }
}

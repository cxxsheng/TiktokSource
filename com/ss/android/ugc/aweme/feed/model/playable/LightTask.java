package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LightTask implements Serializable, Parcelable {
    public static final Parcelable.Creator<LightTask> CREATOR = new C445510HSg(LightTask.class);

    @SerializedName("mask_lynx")
    public final String popupUrl;

    @SerializedName("task_id")
    public final String taskId;

    public final LightTask copy(String str, String str2) {
        return new LightTask(str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LightTask)) {
            return false;
        }
        LightTask lightTask = (LightTask) obj;
        return Intrinsics.areEqual(this.taskId, lightTask.taskId) && Intrinsics.areEqual(this.popupUrl, lightTask.popupUrl);
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.popupUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LightTask(taskId=");
        sb.append(this.taskId);
        sb.append(", popupUrl=");
        sb.append(this.popupUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.taskId);
        parcel.writeString(this.popupUrl);
    }

    public final String getPopupUrl() {
        return this.popupUrl;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public LightTask() {
        this(null, null);
    }

    public LightTask(Parcel parcel) {
        this(null, null);
        this.taskId = parcel.readString();
        this.popupUrl = parcel.readString();
    }

    public LightTask(String str, String str2) {
        this.taskId = str;
        this.popupUrl = str2;
    }
}

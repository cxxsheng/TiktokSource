package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class NationalTask implements Serializable, Parcelable {
    public static final Parcelable.Creator<NationalTask> CREATOR = new C445510HSg(NationalTask.class);

    @SerializedName("national_task_jump_schema")
    public final String openSchema;

    public final NationalTask copy(String str) {
        return new NationalTask(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NationalTask) && Intrinsics.areEqual(this.openSchema, ((NationalTask) obj).openSchema);
    }

    public int hashCode() {
        String str = this.openSchema;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NationalTask(openSchema=");
        sb.append(this.openSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.openSchema);
    }

    public final String getOpenSchema() {
        return this.openSchema;
    }

    public NationalTask() {
        this("");
    }

    public NationalTask(String str) {
        this.openSchema = str;
    }

    public NationalTask(Parcel parcel) {
        this("");
        this.openSchema = parcel.readString();
    }
}

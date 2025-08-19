package com.bytedance.ies.powerpreload.task;

import X.C1882300yyP;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.bytedance.ies.powerpreload.task.TaskTraceMetric;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public final class TaskTraceMetric implements Parcelable {
    public static final C1882300yyP CREATOR = new Parcelable.Creator<TaskTraceMetric>() { // from class: X.0yyP
        @Override // android.os.Parcelable.Creator
        public final TaskTraceMetric[] newArray(int i) {
            return new TaskTraceMetric[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TaskTraceMetric createFromParcel(Parcel parcel) {
            return new TaskTraceMetric(parcel);
        }
    };
    public final long a;
    public long b;
    public long c;
    public long d;
    public long e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public TaskTraceMetric() {
        this.a = SystemClock.elapsedRealtime();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initTime=");
        sb.append(this.a);
        sb.append("&taskExecuteStartTime=");
        sb.append(this.b);
        sb.append('&');
        sb.append("taskExecuteEndTime=");
        sb.append(this.c);
        sb.append("&shootStartTime=");
        sb.append(this.d);
        sb.append("&shootEndTime=");
        sb.append(this.e);
        return StringBuilderCache.release(sb);
    }

    public TaskTraceMetric(Parcel parcel) {
        this();
        this.a = parcel.readLong();
        this.b = parcel.readLong();
        this.c = parcel.readLong();
        this.d = parcel.readLong();
        this.e = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeLong(this.c);
        parcel.writeLong(this.d);
        parcel.writeLong(this.e);
    }
}

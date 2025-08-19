package com.bytedance.bdp.appbase.strategy;

import X.C486880IwN;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.appbase.strategy.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TaskConfig implements Parcelable {
    public static final C486880IwN CREATOR = new Parcelable.Creator<TaskConfig>() { // from class: X.0IwN
        @Override // android.os.Parcelable.Creator
        public final TaskConfig[] newArray(int i) {
            return new TaskConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TaskConfig createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (string == null) {
                string = "";
            }
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new TaskConfig(string, parcel.readFloat(), parcel.readString(), z);
        }
    };
    public final String a;
    public final boolean b;
    public final String c;
    public final float d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskConfig)) {
            return false;
        }
        TaskConfig taskConfig = (TaskConfig) obj;
        return Intrinsics.areEqual(this.a, taskConfig.a) && this.b == taskConfig.b && Intrinsics.areEqual(this.c, taskConfig.c) && Float.compare(this.d, taskConfig.d) == 0;
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + (this.b ? 1231 : 1237)) * 31;
        String str = this.c;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.d);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskConfig(key=");
        sb.append(this.a);
        sb.append(", sync=");
        sb.append(this.b);
        sb.append(", entrance=");
        sb.append(this.c);
        sb.append(", pendingTimeout=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getKey() {
        return this.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TaskConfig(String key) {
        this(key, -1.0f, null, false);
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeString(this.c);
        parcel.writeFloat(this.d);
    }

    public TaskConfig(String key, float f, String str, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
        this.b = z;
        this.c = str;
        this.d = f;
    }
}

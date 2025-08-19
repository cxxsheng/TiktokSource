package com.bytedance.bdp.bdpbase.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.bdpbase.ipc.CallbackRequest;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public class CallbackRequest implements Parcelable {
    public static final Parcelable.Creator<CallbackRequest> CREATOR = new Parcelable.Creator<CallbackRequest>() { // from class: X.1DmB
        @Override // android.os.Parcelable.Creator
        public final CallbackRequest[] newArray(int i) {
            return new CallbackRequest[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CallbackRequest createFromParcel(Parcel parcel) {
            return new CallbackRequest(parcel);
        }
    };
    public final String a;
    public final String b;
    public final ParameterList c;
    public final long d;
    public String e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String LIZ() {
        if (this.e == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append('-');
            sb.append(this.b);
            this.e = StringBuilderCache.release(sb);
        }
        return this.e;
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{Callback requestId='");
        sb.append(this.d);
        sb.append("', method='");
        sb.append(LIZ());
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{Callback requestId='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", method='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", targetClass='");
        sb.append(this.a);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public CallbackRequest(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = (ParameterList) parcel.readParcelable(ClassLoaderUtil.getApplicationClassLoader());
        this.d = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeParcelable(this.c, i);
        parcel.writeLong(this.d);
    }

    public CallbackRequest(String str, String str2, ParameterList parameterList, long j) {
        this.a = str;
        this.b = str2;
        this.c = parameterList;
        this.d = j;
    }
}

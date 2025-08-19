package com.bytedance.bdp.bdpbase.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.bdpbase.ipc.Response;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes46.dex */
public final class Response<T> implements Parcelable {
    public static final Parcelable.Creator<Response<Object>> CREATOR = new Parcelable.Creator<Response<Object>>() { // from class: X.1Dm9
        @Override // android.os.Parcelable.Creator
        public final Response<Object>[] newArray(int i) {
            return new Response[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Response<Object> createFromParcel(Parcel parcel) {
            return new Response<>(parcel);
        }
    };
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public T e;
    public long f = -1;
    public long g = -1;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public T getResult() {
        return this.e;
    }

    public int getStatusCode() {
        return this.a;
    }

    public String getStatusMessage() {
        return this.b;
    }

    public long getTransactRequestCost() {
        return this.f;
    }

    public long getTransactResponseCost() {
        return this.g;
    }

    public boolean isDispatched() {
        if (this.a == 999) {
            return true;
        }
        return false;
    }

    public boolean isSuccess() {
        if (this.a == 200) {
            return true;
        }
        return false;
    }

    public Response<T> reBox() {
        T t2 = this.e;
        if (t2 instanceof Response) {
            this.e = (T) ((Response) t2).getResult();
        }
        return this;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response{mRequestId='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", mIsCallback='");
        if (this.d != 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append('\'');
        sb.append(", mStatusCode=");
        sb.append(this.a);
        sb.append(", mStatusMessage='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", mResult=");
        sb.append(this.e);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setTransactRequestCost(long j) {
        this.f = j;
    }

    public void setTransactResponseCost(long j) {
        this.g = j;
    }

    public static <T> Response<T> create(T t2) {
        return new Response<>(-1L, t2, null, false, CameraPositionSearchWaitTime.DEFAULT);
    }

    public Response(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.e = (T) parcel.readValue(ClassLoaderUtil.getApplicationClassLoader());
        this.c = parcel.readLong();
        this.d = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeValue(this.e);
        parcel.writeLong(this.c);
        parcel.writeInt(this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Response(long j, Object obj, String str, boolean z, int i) {
        int i2;
        this.a = i;
        this.b = str;
        this.e = obj;
        this.c = j;
        if (z) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        this.d = i2;
    }
}

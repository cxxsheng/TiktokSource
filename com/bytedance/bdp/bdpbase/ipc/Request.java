package com.bytedance.bdp.bdpbase.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.bdp.bdpbase.ipc.Request;
import com.bytedance.bdp.bdpbase.util.ClassLoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public final class Request implements Parcelable {
    public static final Parcelable.Creator<Request> CREATOR = new Parcelable.Creator<Request>() { // from class: X.1DmE
        @Override // android.os.Parcelable.Creator
        public final Request[] newArray(int i) {
            return new Request[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Request createFromParcel(Parcel parcel) {
            return new Request(parcel);
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final ParameterList d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final long i;
    public String j;
    public boolean k;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getImplClass() {
        return this.b;
    }

    public String getMethodName() {
        return this.c;
    }

    public long getRequestId() {
        return this.i;
    }

    public String getTargetClass() {
        return this.a;
    }

    public boolean isLocal() {
        return this.k;
    }

    public boolean isOneWay() {
        return this.e;
    }

    public boolean enableReflection() {
        if (this.h != 0) {
            return true;
        }
        return false;
    }

    public Object[] getParameters() {
        return this.d.b;
    }

    public boolean hasCallback() {
        if (this.g != 0) {
            return true;
        }
        return false;
    }

    public boolean isNotDispatch() {
        if (this.f != 0) {
            return true;
        }
        return false;
    }

    public String methodIdentity() {
        if (this.j == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append('-');
            sb.append(this.c);
            this.j = StringBuilderCache.release(sb);
        }
        return this.j;
    }

    public String simpleInfo() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{requestId='");
        sb.append(this.i);
        sb.append("', method='");
        sb.append(methodIdentity());
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{requestId='");
        sb.append(this.i);
        sb.append('\'');
        sb.append(", method='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", reflection='");
        boolean z2 = true;
        if (this.h != 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append('\'');
        sb.append(", targetClass='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", notDispatch='");
        if (this.f == 0) {
            z2 = false;
        }
        sb.append(z2);
        sb.append("'}");
        return StringBuilderCache.release(sb);
    }

    public void setIsLocal(boolean z) {
        this.k = z;
    }

    public Request(Parcel parcel) {
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = (ParameterList) parcel.readParcelable(ClassLoaderUtil.getApplicationClassLoader());
        this.i = parcel.readLong();
        this.h = parcel.readInt();
        this.f = parcel.readInt();
        this.g = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeParcelable(this.d, i);
        parcel.writeLong(this.i);
        parcel.writeInt(this.h);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
    }

    public Request(String str, String str2, String str3, ParameterList parameterList, boolean z, boolean z2, boolean z3, boolean z4, long j) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = parameterList;
        this.h = z3 ? 1 : 0;
        this.e = z;
        this.f = z2 ? 1 : 0;
        this.g = z4 ? 1 : 0;
        this.i = j;
    }
}

package com.ss.android.ugc.aweme.upload;

import X.C1901050zSe;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.STSAuthConfig;
import com.ss.android.ugc.aweme.upload.UploadFileTask;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class UploadFileTask implements Parcelable {
    public static final C1901050zSe CREATOR = new Parcelable.Creator<UploadFileTask>() { // from class: X.0zSe
        @Override // android.os.Parcelable.Creator
        public final UploadFileTask[] newArray(int i) {
            return new UploadFileTask[i];
        }

        @Override // android.os.Parcelable.Creator
        public final UploadFileTask createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String str = "";
            if (string == null) {
                string = "";
            }
            String string2 = parcel.readString();
            if (string2 == null) {
                string2 = "";
            }
            String string3 = parcel.readString();
            if (string3 != null) {
                str = string3;
            }
            Serializable serializable = parcel.readSerializable();
            Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.STSAuthConfig");
            UploadFileTask uploadFileTask = new UploadFileTask(string, string2, str, (STSAuthConfig) serializable);
            uploadFileTask.e = parcel.readString();
            return uploadFileTask;
        }
    };
    public final String a;
    public final String b;
    public final String c;
    public final STSAuthConfig d;
    public String e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadFileTask)) {
            return false;
        }
        UploadFileTask uploadFileTask = (UploadFileTask) obj;
        return Intrinsics.areEqual(this.a, uploadFileTask.a) && Intrinsics.areEqual(this.b, uploadFileTask.b) && Intrinsics.areEqual(this.c, uploadFileTask.c) && Intrinsics.areEqual(this.d, uploadFileTask.d);
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        STSAuthConfig sTSAuthConfig = this.d;
        return iHashCode + (sTSAuthConfig == null ? 0 : sTSAuthConfig.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadFileTask(originalPath=");
        sb.append(this.a);
        sb.append(", userKey=");
        sb.append(this.b);
        sb.append(", auth=");
        sb.append(this.c);
        sb.append(", authV2=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.e);
    }

    public UploadFileTask(String originalPath, String userKey, String auth, STSAuthConfig sTSAuthConfig) {
        Intrinsics.checkNotNullParameter(originalPath, "originalPath");
        Intrinsics.checkNotNullParameter(userKey, "userKey");
        Intrinsics.checkNotNullParameter(auth, "auth");
        this.a = originalPath;
        this.b = userKey;
        this.c = auth;
        this.d = sTSAuthConfig;
    }
}

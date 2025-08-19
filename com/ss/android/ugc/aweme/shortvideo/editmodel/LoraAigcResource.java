package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.LoraAigcResource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LoraAigcResource implements Parcelable, Serializable {
    public static final Parcelable.Creator<LoraAigcResource> CREATOR = new Parcelable.Creator<LoraAigcResource>() { // from class: X.0GHr
        @Override // android.os.Parcelable.Creator
        public final LoraAigcResource[] newArray(int i) {
            return new LoraAigcResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LoraAigcResource createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LoraAigcResource(parcel.readString(), parcel.readString());
        }
    };

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    private Object[] getObjects() {
        return new Object[]{this.path, this.extra};
    }

    public final LoraAigcResource copy(String path, String extra) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new LoraAigcResource(path, extra);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LoraAigcResource) {
            return CheckNpe.checkEqual(((LoraAigcResource) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LoraAigcResource:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.path);
        dest.writeString(this.extra);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getPath() {
        return this.path;
    }

    public final void setExtra(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extra = str;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public LoraAigcResource(String path, String extra) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.path = path;
        this.extra = extra;
    }
}

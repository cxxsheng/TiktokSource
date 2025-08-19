package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CommonResourceItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CommonResourceItem implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgT
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CommonResourceItem(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CommonResourceItem[i];
        }
    };
    public int compress_type;
    public long file_size;
    public String file_uri;
    public long id;
    public String name;
    public String resource_type;
    public String version;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.id), this.name, this.resource_type, this.file_uri, Long.valueOf(this.file_size), Integer.valueOf(this.compress_type), this.version};
    }

    public final CommonResourceItem copy(long j, String str, String str2, String str3, long j2, int i, String str4) {
        return new CommonResourceItem(j, str, str2, str3, j2, i, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommonResourceItem) {
            return CheckNpe.checkEqual(((CommonResourceItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommonResourceItem:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.resource_type);
        parcel.writeString(this.file_uri);
        parcel.writeLong(this.file_size);
        parcel.writeInt(this.compress_type);
        parcel.writeString(this.version);
    }

    public final int getCompress_type() {
        return this.compress_type;
    }

    public final long getFile_size() {
        return this.file_size;
    }

    public final String getFile_uri() {
        return this.file_uri;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getResource_type() {
        return this.resource_type;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setCompress_type(int i) {
        this.compress_type = i;
    }

    public final void setFile_size(long j) {
        this.file_size = j;
    }

    public final void setFile_uri(String str) {
        this.file_uri = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setResource_type(String str) {
        this.resource_type = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public CommonResourceItem(long j, String str, String str2, String str3, long j2, int i, String str4) {
        this.id = j;
        this.name = str;
        this.resource_type = str2;
        this.file_uri = str3;
        this.file_size = j2;
        this.compress_type = i;
        this.version = str4;
    }
}

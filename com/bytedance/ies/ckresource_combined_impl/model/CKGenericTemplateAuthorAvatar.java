package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateAuthorAvatar;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateAuthorAvatar implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Fgd
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateAuthorAvatar(parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateAuthorAvatar[i];
        }
    };
    public long data_size;
    public String file_hash;
    public long height;
    public String player_accesskey;
    public String uri;
    public String url_key;
    public List<String> url_list;
    public long width;

    private Object[] getObjects() {
        return new Object[]{this.uri, this.url_list, this.url_key, this.file_hash, this.player_accesskey, Long.valueOf(this.data_size), Long.valueOf(this.width), Long.valueOf(this.height)};
    }

    public final CKGenericTemplateAuthorAvatar copy(String str, List<String> list, String str2, String str3, String str4, long j, long j2, long j3) {
        return new CKGenericTemplateAuthorAvatar(str, list, str2, str3, str4, j, j2, j3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateAuthorAvatar) {
            return CheckNpe.checkEqual(((CKGenericTemplateAuthorAvatar) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateAuthorAvatar:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uri);
        parcel.writeStringList(this.url_list);
        parcel.writeString(this.url_key);
        parcel.writeString(this.file_hash);
        parcel.writeString(this.player_accesskey);
        parcel.writeLong(this.data_size);
        parcel.writeLong(this.width);
        parcel.writeLong(this.height);
    }

    public final long getData_size() {
        return this.data_size;
    }

    public final String getFile_hash() {
        return this.file_hash;
    }

    public final long getHeight() {
        return this.height;
    }

    public final String getPlayer_accesskey() {
        return this.player_accesskey;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrl_key() {
        return this.url_key;
    }

    public final List<String> getUrl_list() {
        return this.url_list;
    }

    public final long getWidth() {
        return this.width;
    }

    public CKGenericTemplateAuthorAvatar() {
        this(null, null, null, null, null, 0L, 0L, 0L);
    }

    public final void setData_size(long j) {
        this.data_size = j;
    }

    public final void setFile_hash(String str) {
        this.file_hash = str;
    }

    public final void setHeight(long j) {
        this.height = j;
    }

    public final void setPlayer_accesskey(String str) {
        this.player_accesskey = str;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrl_key(String str) {
        this.url_key = str;
    }

    public final void setUrl_list(List<String> list) {
        this.url_list = list;
    }

    public final void setWidth(long j) {
        this.width = j;
    }

    public CKGenericTemplateAuthorAvatar(String str, List<String> list, String str2, String str3, String str4, long j, long j2, long j3) {
        this.uri = str;
        this.url_list = list;
        this.url_key = str2;
        this.file_hash = str3;
        this.player_accesskey = str4;
        this.data_size = j;
        this.width = j2;
        this.height = j3;
    }
}

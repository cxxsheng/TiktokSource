package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.UrlStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class UrlStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.03Tq
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new UrlStruct(parcel.readString(), parcel.createStringArrayList(), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new UrlStruct[i];
        }
    };
    public Long data_size;
    public String file_cs;
    public String file_hash;
    public Integer height;
    public String player_access_key;
    public String uri;
    public String url_key;
    public List<String> url_list;
    public Integer width;

    private Object[] getObjects() {
        return new Object[]{this.uri, this.url_list, this.data_size, this.width, this.height, this.url_key, this.file_hash, this.file_cs, this.player_access_key};
    }

    public final UrlStruct copy(String str, List<String> list, Long l, Integer num, Integer num2, String str2, String str3, String str4, String str5) {
        return new UrlStruct(str, list, l, num, num2, str2, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UrlStruct) {
            return CheckNpe.checkEqual(((UrlStruct) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UrlStruct:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uri);
        parcel.writeStringList(this.url_list);
        Long l = this.data_size;
        if (l != null) {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num = this.width;
        if (num != null) {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        } else {
            parcel.writeInt(0);
        }
        Integer num2 = this.height;
        if (num2 != null) {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.url_key);
        parcel.writeString(this.file_hash);
        parcel.writeString(this.file_cs);
        parcel.writeString(this.player_access_key);
    }

    public final Long getData_size() {
        return this.data_size;
    }

    public final String getFile_cs() {
        return this.file_cs;
    }

    public final String getFile_hash() {
        return this.file_hash;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getPlayer_access_key() {
        return this.player_access_key;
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

    public final Integer getWidth() {
        return this.width;
    }

    public UrlStruct() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void setData_size(Long l) {
        this.data_size = l;
    }

    public final void setFile_cs(String str) {
        this.file_cs = str;
    }

    public final void setFile_hash(String str) {
        this.file_hash = str;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setPlayer_access_key(String str) {
        this.player_access_key = str;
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

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public UrlStruct(String str, List<String> list, Long l, Integer num, Integer num2, String str2, String str3, String str4, String str5) {
        this.uri = str;
        this.url_list = list;
        this.data_size = l;
        this.width = num;
        this.height = num2;
        this.url_key = str2;
        this.file_hash = str3;
        this.file_cs = str4;
        this.player_access_key = str5;
    }
}

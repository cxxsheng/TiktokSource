package com.ss.android.ugc.effectmanager.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class UrlModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<UrlModel> CREATOR = new Creator();
    public String md5;
    public String uri;
    public List<String> url_list;
    public Integer url_type;

    public static final class Creator implements Parcelable.Creator<UrlModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UrlModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new UrlModel(parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UrlModel[] newArray(int i) {
            return new UrlModel[i];
        }
    }

    public static /* synthetic */ void getUrlList$annotations() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeStringList(this.url_list);
        out.writeString(this.uri);
        out.writeString(this.md5);
        Integer num = this.url_type;
        if (num == null) {
            iIntValue = 0;
        } else {
            out.writeInt(1);
            iIntValue = num.intValue();
        }
        out.writeInt(iIntValue);
    }

    public String getMd5() {
        return this.md5;
    }

    public String getUri() {
        return this.uri;
    }

    public List<String> getUrl_list() {
        return this.url_list;
    }

    public Integer getUrl_type() {
        return this.url_type;
    }

    public List<String> getUrlList() {
        return getUrl_list();
    }

    public UrlModel() {
        this(new ArrayList(), null, null, null);
    }

    public final boolean isValid() {
        return !getUrlList().isEmpty();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3 = getUrl_list().hashCode() * 31;
        String uri = getUri();
        int iHashCode4 = 0;
        if (uri == null) {
            iHashCode = 0;
        } else {
            iHashCode = uri.hashCode();
        }
        int i = (iHashCode3 + iHashCode) * 31;
        String md5 = getMd5();
        if (md5 == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = md5.hashCode();
        }
        int i2 = (i + iHashCode2) * 31;
        Integer url_type = getUrl_type();
        if (url_type != null) {
            iHashCode4 = url_type.hashCode();
        }
        return i2 + iHashCode4;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlModel(url_list=");
        sb.append(getUrl_list());
        sb.append(", uri=");
        sb.append((Object) getUri());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void setMd5(String str) {
        this.md5 = str;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUrl_type(Integer num) {
        this.url_type = num;
    }

    public void setUrl_list(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_list = list;
    }

    public void setUrlList(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setUrl_list(value);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrlModel)) {
            return false;
        }
        UrlModel urlModel = (UrlModel) obj;
        if (Intrinsics.areEqual(getUrl_list(), urlModel.getUrl_list()) && Intrinsics.areEqual(getUri(), urlModel.getUri()) && Intrinsics.areEqual(getMd5(), urlModel.getMd5()) && Intrinsics.areEqual(getUrl_type(), urlModel.getUrl_type())) {
            return true;
        }
        return false;
    }

    public UrlModel(List<String> url_list, String str, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(url_list, "url_list");
        this.url_list = url_list;
        this.uri = str;
        this.md5 = str2;
        this.url_type = num;
    }
}

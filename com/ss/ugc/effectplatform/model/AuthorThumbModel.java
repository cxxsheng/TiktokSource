package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.AuthorThumbModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AuthorThumbModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AuthorThumbModel> CREATOR = new Parcelable.Creator<AuthorThumbModel>() { // from class: X.0FgC
        @Override // android.os.Parcelable.Creator
        public final AuthorThumbModel[] newArray(int i) {
            return new AuthorThumbModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AuthorThumbModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new AuthorThumbModel(string, arrayListCreateStringArrayList, numValueOf, numValueOf2);
        }
    };
    public Integer height;
    public String uri;
    public List<String> url_list;
    public Integer width;

    public final AuthorThumbModel copy(String str, List<String> list, Integer num, Integer num2) {
        return new AuthorThumbModel(str, list, num, num2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthorThumbModel)) {
            return false;
        }
        AuthorThumbModel authorThumbModel = (AuthorThumbModel) obj;
        return Intrinsics.areEqual(this.uri, authorThumbModel.uri) && Intrinsics.areEqual(this.url_list, authorThumbModel.url_list) && Intrinsics.areEqual(this.width, authorThumbModel.width) && Intrinsics.areEqual(this.height, authorThumbModel.height);
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.url_list;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.width;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthorThumbModel(uri=");
        sb.append((Object) this.uri);
        sb.append(", url_list=");
        sb.append(this.url_list);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.uri);
        out.writeStringList(this.url_list);
        Integer num = this.width;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        Integer num2 = this.height;
        if (num2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num2.intValue());
        }
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrl_list() {
        return this.url_list;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public AuthorThumbModel() {
        this(null, null, null, null);
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrl_list(List<String> list) {
        this.url_list = list;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public AuthorThumbModel(String str, List<String> list, Integer num, Integer num2) {
        this.uri = str;
        this.url_list = list;
        this.width = num;
        this.height = num2;
    }
}

package com.ss.ugc.effectplatform.model.net;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.net.QueryImStickerListModel;
import com.ss.ugc.effectplatform.model.net.QueryImStickerSubListModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class QueryImStickerListModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<QueryImStickerListModel> CREATOR = new Parcelable.Creator<QueryImStickerListModel>() { // from class: X.0Fkv
        @Override // android.os.Parcelable.Creator
        public final QueryImStickerListModel[] newArray(int i) {
            return new QueryImStickerListModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final QueryImStickerListModel createFromParcel(Parcel parcel) {
            QueryImStickerSubListModel queryImStickerSubListModelCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                queryImStickerSubListModelCreateFromParcel = null;
            } else {
                queryImStickerSubListModelCreateFromParcel = QueryImStickerSubListModel.CREATOR.createFromParcel(parcel);
            }
            return new QueryImStickerListModel(string, string2, string3, queryImStickerSubListModelCreateFromParcel);
        }
    };
    public String author_name;
    public QueryImStickerSubListModel data;
    public String id;
    public String name;

    public final QueryImStickerListModel copy(String str, String str2, String str3, QueryImStickerSubListModel queryImStickerSubListModel) {
        return new QueryImStickerListModel(str, str2, str3, queryImStickerSubListModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryImStickerListModel)) {
            return false;
        }
        QueryImStickerListModel queryImStickerListModel = (QueryImStickerListModel) obj;
        return Intrinsics.areEqual(this.id, queryImStickerListModel.id) && Intrinsics.areEqual(this.name, queryImStickerListModel.name) && Intrinsics.areEqual(this.author_name, queryImStickerListModel.author_name) && Intrinsics.areEqual(this.data, queryImStickerListModel.data);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.author_name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        QueryImStickerSubListModel queryImStickerSubListModel = this.data;
        return iHashCode3 + (queryImStickerSubListModel != null ? queryImStickerSubListModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryImStickerListModel(id=");
        sb.append((Object) this.id);
        sb.append(", name=");
        sb.append((Object) this.name);
        sb.append(", author_name=");
        sb.append((Object) this.author_name);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.id);
        out.writeString(this.name);
        out.writeString(this.author_name);
        QueryImStickerSubListModel queryImStickerSubListModel = this.data;
        if (queryImStickerSubListModel == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            queryImStickerSubListModel.writeToParcel(out, i);
        }
    }

    public final String getAuthor_name() {
        return this.author_name;
    }

    public final QueryImStickerSubListModel getData() {
        return this.data;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public QueryImStickerListModel() {
        this(null, null, null, null);
    }

    public final void setAuthor_name(String str) {
        this.author_name = str;
    }

    public final void setData(QueryImStickerSubListModel queryImStickerSubListModel) {
        this.data = queryImStickerSubListModel;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public QueryImStickerListModel(String str, String str2, String str3, QueryImStickerSubListModel queryImStickerSubListModel) {
        this.id = str;
        this.name = str2;
        this.author_name = str3;
        this.data = queryImStickerSubListModel;
    }
}

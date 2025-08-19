package com.ss.ugc.effectplatform.model.net;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.model.net.QueryImStickerSubListModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class QueryImStickerSubListModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<QueryImStickerSubListModel> CREATOR = new Parcelable.Creator<QueryImStickerSubListModel>() { // from class: X.0Fku
        @Override // android.os.Parcelable.Creator
        public final QueryImStickerSubListModel[] newArray(int i) {
            return new QueryImStickerSubListModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final QueryImStickerSubListModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            return new QueryImStickerSubListModel(string, numValueOf, boolValueOf, string2, arrayList);
        }
    };
    public Integer cursor;
    public String extra;
    public Boolean has_more;
    public List<InfoStickerEffect> sticker_list;
    public String subtitle;

    public final QueryImStickerSubListModel copy(String str, Integer num, Boolean bool, String str2, List<InfoStickerEffect> list) {
        return new QueryImStickerSubListModel(str, num, bool, str2, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryImStickerSubListModel)) {
            return false;
        }
        QueryImStickerSubListModel queryImStickerSubListModel = (QueryImStickerSubListModel) obj;
        return Intrinsics.areEqual(this.subtitle, queryImStickerSubListModel.subtitle) && Intrinsics.areEqual(this.cursor, queryImStickerSubListModel.cursor) && Intrinsics.areEqual(this.has_more, queryImStickerSubListModel.has_more) && Intrinsics.areEqual(this.extra, queryImStickerSubListModel.extra) && Intrinsics.areEqual(this.sticker_list, queryImStickerSubListModel.sticker_list);
    }

    public int hashCode() {
        String str = this.subtitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.cursor;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.has_more;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.extra;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<InfoStickerEffect> list = this.sticker_list;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryImStickerSubListModel(subtitle=");
        sb.append((Object) this.subtitle);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", extra=");
        sb.append((Object) this.extra);
        sb.append(", sticker_list=");
        sb.append(this.sticker_list);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.subtitle);
        Integer num = this.cursor;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        Boolean bool = this.has_more;
        if (bool == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool.booleanValue() ? 1 : 0);
        }
        out.writeString(this.extra);
        List<InfoStickerEffect> list = this.sticker_list;
        if (list == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(list.size());
        Iterator<InfoStickerEffect> it = list.iterator();
        while (it.hasNext()) {
            out.writeSerializable(it.next());
        }
    }

    public final Integer getCursor() {
        return this.cursor;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final Boolean getHas_more() {
        return this.has_more;
    }

    public final List<InfoStickerEffect> getSticker_list() {
        return this.sticker_list;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public QueryImStickerSubListModel() {
        this(null, null, null, null, null);
    }

    public final void setCursor(Integer num) {
        this.cursor = num;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setHas_more(Boolean bool) {
        this.has_more = bool;
    }

    public final void setSticker_list(List<InfoStickerEffect> list) {
        this.sticker_list = list;
    }

    public final void setSubtitle(String str) {
        this.subtitle = str;
    }

    public QueryImStickerSubListModel(String str, Integer num, Boolean bool, String str2, List<InfoStickerEffect> list) {
        this.subtitle = str;
        this.cursor = num;
        this.has_more = bool;
        this.extra = str2;
        this.sticker_list = list;
    }
}

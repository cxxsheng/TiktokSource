package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ProviderEffectModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProviderEffectModel> CREATOR = new Creator();
    public int cursor;
    public String extra;
    public boolean has_more;
    public String search_tips;
    public List<? extends ProviderEffect> sticker_list;
    public String subtitle;

    public static final class Creator implements Parcelable.Creator<ProviderEffectModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProviderEffectModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            boolean z = parcel.readInt() != 0;
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(parcel.readParcelable(ProviderEffectModel.class.getClassLoader()));
            }
            return new ProviderEffectModel(string, i, z, arrayList, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProviderEffectModel[] newArray(int i) {
            return new ProviderEffectModel[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.search_tips);
        out.writeInt(this.cursor);
        out.writeInt(this.has_more ? 1 : 0);
        List<? extends ProviderEffect> list = this.sticker_list;
        out.writeInt(list.size());
        Iterator<? extends ProviderEffect> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        out.writeString(this.subtitle);
        out.writeString(this.extra);
    }

    public int getCursor() {
        return this.cursor;
    }

    public String getExtra() {
        return this.extra;
    }

    public boolean getHas_more() {
        return this.has_more;
    }

    public String getSearch_tips() {
        return this.search_tips;
    }

    public List<ProviderEffect> getSticker_list() {
        return this.sticker_list;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public boolean getHasMore() {
        return getHas_more();
    }

    public String getSearchTips() {
        return getSearch_tips();
    }

    public List<ProviderEffect> getStickerList() {
        return getSticker_list();
    }

    public boolean hasMore() {
        return getHasMore();
    }

    public ProviderEffectModel() {
        this(null, 0, false, new ArrayList(), null, null);
    }

    public void setCursor(int i) {
        this.cursor = i;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setHasMore(boolean z) {
        setHas_more(z);
    }

    public void setHas_more(boolean z) {
        this.has_more = z;
    }

    public void setSearchTips(String str) {
        setSearch_tips(str);
    }

    public void setSearch_tips(String str) {
        this.search_tips = str;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public void setSticker_list(List<? extends ProviderEffect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sticker_list = list;
    }

    public void setStickerList(List<? extends ProviderEffect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setSticker_list(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProviderEffectModel(ProviderEffectModel origin) {
        this(origin.getSearch_tips(), origin.getCursor(), origin.getHas_more(), origin.getSticker_list(), origin.getSubtitle(), origin.getExtra());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public ProviderEffectModel(String str, int i, boolean z, List<? extends ProviderEffect> sticker_list, String str2, String str3) {
        Intrinsics.checkNotNullParameter(sticker_list, "sticker_list");
        this.search_tips = str;
        this.cursor = i;
        this.has_more = z;
        this.sticker_list = sticker_list;
        this.subtitle = str2;
        this.extra = str3;
    }
}

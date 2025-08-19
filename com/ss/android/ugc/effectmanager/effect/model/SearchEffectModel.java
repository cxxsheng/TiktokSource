package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class SearchEffectModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchEffectModel> CREATOR = new Creator();
    public List<? extends Effect> bind_effects;
    public List<? extends Effect> collection;
    public int cursor;
    public List<? extends Effect> effects;
    public boolean has_more;
    public String search_id;
    public String search_tips;
    public Boolean use_hot;

    public static final class Creator implements Parcelable.Creator<SearchEffectModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchEffectModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z = parcel.readInt() != 0;
            int i = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList arrayList3 = null;
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i2 = parcel.readInt();
                arrayList = new ArrayList(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    arrayList.add(parcel.readParcelable(SearchEffectModel.class.getClassLoader()));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i4 = parcel.readInt();
                arrayList2 = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList2.add(parcel.readParcelable(SearchEffectModel.class.getClassLoader()));
                }
            }
            if (parcel.readInt() != 0) {
                int i6 = parcel.readInt();
                arrayList3 = new ArrayList(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    arrayList3.add(parcel.readParcelable(SearchEffectModel.class.getClassLoader()));
                }
            }
            return new SearchEffectModel(z, i, string, string2, boolValueOf, arrayList, arrayList2, arrayList3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SearchEffectModel[] newArray(int i) {
            return new SearchEffectModel[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.has_more ? 1 : 0);
        out.writeInt(this.cursor);
        out.writeString(this.search_id);
        out.writeString(this.search_tips);
        Boolean bool = this.use_hot;
        if (bool == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<? extends Effect> list = this.effects;
        if (list == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list.size());
            Iterator<? extends Effect> it = list.iterator();
            while (it.hasNext()) {
                out.writeParcelable(it.next(), i);
            }
        }
        List<? extends Effect> list2 = this.collection;
        if (list2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list2.size());
            Iterator<? extends Effect> it2 = list2.iterator();
            while (it2.hasNext()) {
                out.writeParcelable(it2.next(), i);
            }
        }
        List<? extends Effect> list3 = this.bind_effects;
        if (list3 == null) {
            out.writeInt(0);
            return;
        }
        out.writeInt(1);
        out.writeInt(list3.size());
        Iterator<? extends Effect> it3 = list3.iterator();
        while (it3.hasNext()) {
            out.writeParcelable(it3.next(), i);
        }
    }

    public List<Effect> getBind_effects() {
        return this.bind_effects;
    }

    public List<Effect> getCollection() {
        return this.collection;
    }

    public int getCursor() {
        return this.cursor;
    }

    public List<Effect> getEffects() {
        return this.effects;
    }

    public boolean getHas_more() {
        return this.has_more;
    }

    public String getSearch_id() {
        return this.search_id;
    }

    public String getSearch_tips() {
        return this.search_tips;
    }

    public Boolean getUse_hot() {
        return this.use_hot;
    }

    public SearchEffectModel() {
        this(false, 0, null, null, null, null, null, null);
    }

    public List<Effect> getEffectList() {
        List<Effect> effects = getEffects();
        if (effects != null && !effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(effects);
        }
        return new ArrayList();
    }

    public List<Effect> getBindEffects() {
        List<Effect> bind_effects = getBind_effects();
        if (bind_effects != null && !bind_effects.isEmpty()) {
            if (!(bind_effects.get(0) instanceof Effect)) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(bind_effects, 10));
                Iterator<T> it = bind_effects.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Effect((Effect) it.next()));
                }
                setBind_effects(arrayList);
                return arrayList;
            }
            return bind_effects;
        }
        return new ArrayList();
    }

    public List<Effect> getCollectionList() {
        List<Effect> collection = getCollection();
        if (collection != null && !collection.isEmpty()) {
            if (!(collection.get(0) instanceof Effect)) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
                Iterator<T> it = collection.iterator();
                while (it.hasNext()) {
                    arrayList.add(new Effect((Effect) it.next()));
                }
                setCollection(arrayList);
                return arrayList;
            }
            return collection;
        }
        return new ArrayList();
    }

    public void setBind_effects(List<? extends Effect> list) {
        this.bind_effects = list;
    }

    public void setCollection(List<? extends Effect> list) {
        this.collection = list;
    }

    public void setCursor(int i) {
        this.cursor = i;
    }

    public void setEffects(List<? extends Effect> list) {
        this.effects = list;
    }

    public void setHas_more(boolean z) {
        this.has_more = z;
    }

    public void setSearch_id(String str) {
        this.search_id = str;
    }

    public void setSearch_tips(String str) {
        this.search_tips = str;
    }

    public void setUse_hot(Boolean bool) {
        this.use_hot = bool;
    }

    public void setBindEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setBind_effects(value);
    }

    public void setCollectionList(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setCollection(value);
    }

    public void setEffectList(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEffects(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchEffectModel(SearchEffectModel origin) {
        this(origin.getHas_more(), origin.getCursor(), origin.getSearch_id(), origin.getSearch_tips(), origin.getUse_hot(), origin.getEffects(), origin.getCollection(), origin.getBind_effects());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public SearchEffectModel(boolean z, int i, String str, String str2, Boolean bool, List<? extends Effect> list, List<? extends Effect> list2, List<? extends Effect> list3) {
        this.has_more = z;
        this.cursor = i;
        this.search_id = str;
        this.search_tips = str2;
        this.use_hot = bool;
        this.effects = list;
        this.collection = list2;
        this.bind_effects = list3;
    }
}

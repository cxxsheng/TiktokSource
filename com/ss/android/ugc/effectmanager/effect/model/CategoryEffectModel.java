package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CategoryEffectModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<CategoryEffectModel> CREATOR = new Creator();
    public List<? extends Effect> bind_effects;
    public String category_key;
    public List<? extends Effect> collection;
    public int cursor;
    public List<? extends Effect> effects;
    public boolean has_more;
    public boolean isCache;
    public int sorting_position;
    public String version;

    public static final class Creator implements Parcelable.Creator<CategoryEffectModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CategoryEffectModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList.add(parcel.readParcelable(CategoryEffectModel.class.getClassLoader()));
            }
            int i5 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList2.add(parcel.readParcelable(CategoryEffectModel.class.getClassLoader()));
            }
            int i7 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i7);
            for (int i8 = 0; i8 != i7; i8++) {
                arrayList3.add(parcel.readParcelable(CategoryEffectModel.class.getClassLoader()));
            }
            return new CategoryEffectModel(string, string2, z, i, i2, arrayList, arrayList2, arrayList3);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CategoryEffectModel[] newArray(int i) {
            return new CategoryEffectModel[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.category_key);
        out.writeString(this.version);
        out.writeInt(this.has_more ? 1 : 0);
        out.writeInt(this.cursor);
        out.writeInt(this.sorting_position);
        List<? extends Effect> list = this.collection;
        out.writeInt(list.size());
        Iterator<? extends Effect> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        List<? extends Effect> list2 = this.effects;
        out.writeInt(list2.size());
        Iterator<? extends Effect> it2 = list2.iterator();
        while (it2.hasNext()) {
            out.writeParcelable(it2.next(), i);
        }
        List<? extends Effect> list3 = this.bind_effects;
        out.writeInt(list3.size());
        Iterator<? extends Effect> it3 = list3.iterator();
        while (it3.hasNext()) {
            out.writeParcelable(it3.next(), i);
        }
    }

    public List<Effect> getBind_effects() {
        return this.bind_effects;
    }

    public final List<Effect> getCategory_effects() {
        return this.effects;
    }

    public String getCategory_key() {
        return this.category_key;
    }

    public List<Effect> getCollection() {
        return this.collection;
    }

    public int getCursor() {
        return this.cursor;
    }

    public boolean getHas_more() {
        return this.has_more;
    }

    public int getSorting_position() {
        return this.sorting_position;
    }

    public String getVersion() {
        return this.version;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public List<Effect> getBindEffects() {
        return getBind_effects();
    }

    public String getCategoryKey() {
        return getCategory_key();
    }

    public boolean getHasMore() {
        return getHas_more();
    }

    public int getSortingPosition() {
        return getSorting_position();
    }

    public boolean hasMore() {
        return getHasMore();
    }

    public CategoryEffectModel() {
        this("", "", false, 0, 0, new ArrayList(), new ArrayList(), new ArrayList());
    }

    public List<Effect> getCollectEffects() {
        List<Effect> collection = getCollection();
        if (!collection.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(collection);
        }
        return new ArrayList();
    }

    public List<Effect> getEffects() {
        List<Effect> category_effects = getCategory_effects();
        if (!category_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(category_effects);
        }
        return new ArrayList();
    }

    public final void setCache(boolean z) {
        this.isCache = z;
    }

    public void setCursor(int i) {
        this.cursor = i;
    }

    public void setHasMore(boolean z) {
        setHas_more(z);
    }

    public void setHas_more(boolean z) {
        this.has_more = z;
    }

    public void setSortingPosition(int i) {
        setSorting_position(i);
    }

    public void setSorting_position(int i) {
        this.sorting_position = i;
    }

    public void setBind_effects(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.bind_effects = list;
    }

    public final void setCategory_effects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.effects = value;
    }

    public void setCategory_key(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.category_key = str;
    }

    public void setCollection(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.collection = list;
    }

    public void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public void setBindEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setBind_effects(value);
    }

    public void setCategoryKey(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setCategory_key(value);
    }

    public void setCollectEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setCollection(value);
    }

    public void setEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setCategory_effects(value);
    }

    public CategoryEffectModel(String category_key, String version, boolean z, int i, int i2, List<? extends Effect> collection, List<? extends Effect> effects, List<? extends Effect> bind_effects) {
        Intrinsics.checkNotNullParameter(category_key, "category_key");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(bind_effects, "bind_effects");
        this.category_key = category_key;
        this.version = version;
        this.has_more = z;
        this.cursor = i;
        this.sorting_position = i2;
        this.collection = collection;
        this.effects = effects;
        this.bind_effects = bind_effects;
    }
}

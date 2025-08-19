package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class EffectCategoryModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<EffectCategoryModel> CREATOR = new Creator();
    public List<Integer> children_categories;
    public List<String> effects;
    public String extra;
    public UrlModel icon;
    public UrlModel icon_selected;
    public String id;
    public boolean is_default;
    public String key;
    public String name;
    public int parent_category;
    public List<String> tags;
    public String tags_updated_at;

    public static final class Creator implements Parcelable.Creator<EffectCategoryModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectCategoryModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            UrlModel urlModel = (UrlModel) parcel.readParcelable(EffectCategoryModel.class.getClassLoader());
            UrlModel urlModel2 = (UrlModel) parcel.readParcelable(EffectCategoryModel.class.getClassLoader());
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string4 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            String string5 = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i2);
            for (int i3 = 0; i3 != i2; i3++) {
                arrayList.add(Integer.valueOf(parcel.readInt()));
            }
            return new EffectCategoryModel(string, string2, string3, urlModel, urlModel2, arrayListCreateStringArrayList, arrayListCreateStringArrayList2, string4, z, string5, i, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectCategoryModel[] newArray(int i) {
            return new EffectCategoryModel[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.id);
        out.writeString(this.name);
        out.writeString(this.key);
        out.writeParcelable(this.icon, i);
        out.writeParcelable(this.icon_selected, i);
        out.writeStringList(this.effects);
        out.writeStringList(this.tags);
        out.writeString(this.tags_updated_at);
        out.writeInt(this.is_default ? 1 : 0);
        out.writeString(this.extra);
        out.writeInt(this.parent_category);
        List<Integer> list = this.children_categories;
        out.writeInt(list.size());
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            out.writeInt(it.next().intValue());
        }
    }

    public List<Integer> getChildren_categories() {
        return this.children_categories;
    }

    public List<String> getEffects() {
        return this.effects;
    }

    public String getExtra() {
        return this.extra;
    }

    public UrlModel getIcon() {
        return this.icon;
    }

    public UrlModel getIcon_selected() {
        return this.icon_selected;
    }

    public String getId() {
        return this.id;
    }

    public String getKey() {
        return this.key;
    }

    public String getName() {
        return this.name;
    }

    public int getParent_category() {
        return this.parent_category;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public String getTags_updated_at() {
        return this.tags_updated_at;
    }

    public boolean is_default() {
        return this.is_default;
    }

    public String getTagsUpdateTime() {
        return getTags_updated_at();
    }

    public boolean isDefault() {
        return is_default();
    }

    public EffectCategoryModel() {
        this("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
    }

    public final boolean checkValued() {
        if (getIcon() == null) {
            setIcon(new UrlModel(new ArrayList(), null, null, null));
        }
        if (getIcon() == null) {
            return false;
        }
        if (getIcon_selected() == null) {
            setIcon_selected(new UrlModel(new ArrayList(), null, null, null));
        }
        if (getIcon_selected() == null) {
            return false;
        }
        return !Intrinsics.areEqual(getId(), "");
    }

    public void setDefault(boolean z) {
        set_default(z);
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public void setIcon_selected(UrlModel urlModel) {
        this.icon_selected = urlModel;
    }

    public void setIsDefault(boolean z) {
        set_default(z);
    }

    public void setParent_category(int i) {
        this.parent_category = i;
    }

    public void setTagsUpdateTime(String str) {
        setTags_updated_at(str);
    }

    public void setTags_updated_at(String str) {
        this.tags_updated_at = str;
    }

    public void set_default(boolean z) {
        this.is_default = z;
    }

    public void setChildren_categories(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.children_categories = list;
    }

    public void setEffects(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.effects = list;
    }

    public void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public void setTags(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tags = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EffectCategoryModel(EffectCategoryModel model) {
        this(model.getId(), model.getName(), model.getKey(), model.getIcon(), model.getIcon_selected(), model.getEffects(), model.getTags(), model.getTags_updated_at(), model.is_default(), model.getExtra(), model.getParent_category(), model.getChildren_categories());
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public EffectCategoryModel(String id, String name, String key, UrlModel urlModel, UrlModel urlModel2, List<String> effects, List<String> tags, String str, boolean z, String str2, int i, List<Integer> children_categories) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(children_categories, "children_categories");
        this.id = id;
        this.name = name;
        this.key = key;
        this.icon = urlModel;
        this.icon_selected = urlModel2;
        this.effects = effects;
        this.tags = tags;
        this.tags_updated_at = str;
        this.is_default = z;
        this.extra = str2;
        this.parent_category = i;
        this.children_categories = children_categories;
    }
}

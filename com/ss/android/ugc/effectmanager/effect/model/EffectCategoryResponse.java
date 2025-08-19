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
public class EffectCategoryResponse implements Serializable, Parcelable {
    public static final Parcelable.Creator<EffectCategoryResponse> CREATOR = new Creator();
    public List<? extends Effect> collectionEffect;
    public List<? extends Effect> collection_effect;
    public String extra;
    public Effect front_effect;
    public String icon_normal_url;
    public String icon_selected_url;
    public String id;
    public boolean is_default;
    public String key;
    public String name;
    public Effect rear_effect;
    public List<String> tags;
    public String tags_update_time;
    public List<? extends Effect> totalEffects;
    public List<? extends Effect> total_effects;

    public static final class Creator implements Parcelable.Creator<EffectCategoryResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectCategoryResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(EffectCategoryResponse.class.getClassLoader());
            Effect effect2 = (Effect) parcel.readParcelable(EffectCategoryResponse.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(EffectCategoryResponse.class.getClassLoader()));
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string6 = parcel.readString();
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(EffectCategoryResponse.class.getClassLoader()));
            }
            return new EffectCategoryResponse(string, string2, string3, string4, string5, effect, effect2, arrayList, arrayListCreateStringArrayList, string6, arrayList2, parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectCategoryResponse[] newArray(int i) {
            return new EffectCategoryResponse[i];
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
        out.writeString(this.icon_normal_url);
        out.writeString(this.icon_selected_url);
        out.writeParcelable(this.front_effect, i);
        out.writeParcelable(this.rear_effect, i);
        List<? extends Effect> list = this.total_effects;
        out.writeInt(list.size());
        Iterator<? extends Effect> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        out.writeStringList(this.tags);
        out.writeString(this.tags_update_time);
        List<? extends Effect> list2 = this.collection_effect;
        out.writeInt(list2.size());
        Iterator<? extends Effect> it2 = list2.iterator();
        while (it2.hasNext()) {
            out.writeParcelable(it2.next(), i);
        }
        out.writeInt(this.is_default ? 1 : 0);
        out.writeString(this.extra);
    }

    public List<Effect> getCollection_effect() {
        return this.collection_effect;
    }

    public String getExtra() {
        return this.extra;
    }

    public Effect getFront_effect() {
        return this.front_effect;
    }

    public String getIcon_normal_url() {
        return this.icon_normal_url;
    }

    public String getIcon_selected_url() {
        return this.icon_selected_url;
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

    public Effect getRear_effect() {
        return this.rear_effect;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public String getTags_update_time() {
        return this.tags_update_time;
    }

    public List<Effect> getTotal_effects() {
        return this.total_effects;
    }

    public boolean is_default() {
        return this.is_default;
    }

    public Effect getFrontEffect() {
        return getFront_effect();
    }

    public Effect getRearEffect() {
        return getRear_effect();
    }

    public String getTagsUpdateTime() {
        return getTags_update_time();
    }

    public boolean isDefault() {
        return is_default();
    }

    public EffectCategoryResponse() {
        this("", "", "", null, null, null, null, new ArrayList(), new ArrayList(), null, new ArrayList(), false, null);
    }

    public List<Effect> getCollectionEffect() {
        List<Effect> collection_effect = getCollection_effect();
        if (!collection_effect.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(collection_effect);
        }
        return new ArrayList();
    }

    public List<Effect> getTotalEffects() {
        List<Effect> total_effects = getTotal_effects();
        if (!total_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(total_effects);
        }
        return new ArrayList();
    }

    public void setDefault(boolean z) {
        set_default(z);
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setFrontEffect(Effect effect) {
        setFront_effect(effect);
    }

    public void setFront_effect(Effect effect) {
        this.front_effect = effect;
    }

    public void setIcon_normal_url(String str) {
        this.icon_normal_url = str;
    }

    public void setIcon_selected_url(String str) {
        this.icon_selected_url = str;
    }

    public void setRearEffect(Effect effect) {
        setRear_effect(effect);
    }

    public void setRear_effect(Effect effect) {
        this.rear_effect = effect;
    }

    public void setTagsUpdateTime(String str) {
        setTags_update_time(str);
    }

    public void setTags_update_time(String str) {
        this.tags_update_time = str;
    }

    public void set_default(boolean z) {
        this.is_default = z;
    }

    public void setCollection_effect(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.collection_effect = list;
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

    public void setTotal_effects(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.total_effects = list;
    }

    public void setCollectionEffect(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.collectionEffect = value;
        setCollection_effect(value);
    }

    public void setTotalEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.totalEffects = value;
        setTotal_effects(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EffectCategoryResponse(EffectCategoryResponse model) {
        this(model.getId(), model.getName(), model.getKey(), model.getIcon_normal_url(), model.getIcon_selected_url(), model.getFront_effect(), model.getRear_effect(), model.getTotal_effects(), model.getTags(), model.getTags_update_time(), model.getCollection_effect(), model.is_default(), model.getExtra());
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public EffectCategoryResponse(String id, String name, String key, String str, String str2, Effect effect, Effect effect2, List<? extends Effect> total_effects, List<String> tags, String str3, List<? extends Effect> collection_effect, boolean z, String str4) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(total_effects, "total_effects");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(collection_effect, "collection_effect");
        this.id = id;
        this.name = name;
        this.key = key;
        this.icon_normal_url = str;
        this.icon_selected_url = str2;
        this.front_effect = effect;
        this.rear_effect = effect2;
        this.total_effects = total_effects;
        this.tags = tags;
        this.tags_update_time = str3;
        this.collection_effect = collection_effect;
        this.is_default = z;
        this.extra = str4;
        this.totalEffects = new ArrayList();
        this.collectionEffect = new ArrayList();
    }
}

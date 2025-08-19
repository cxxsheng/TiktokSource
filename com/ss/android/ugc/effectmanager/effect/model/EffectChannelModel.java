package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class EffectChannelModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<EffectChannelModel> CREATOR = new Creator();
    public List<? extends EffectCategoryModel> category;
    public List<? extends Effect> collection;
    public List<? extends Effect> effects;
    public String front_effect_id;
    public EffectPanelModel panel;
    public String rear_effect_id;
    public List<String> url_prefix;
    public String version;

    public static final class Creator implements Parcelable.Creator<EffectChannelModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectChannelModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(EffectChannelModel.class.getClassLoader()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(EffectChannelModel.class.getClassLoader()));
            }
            EffectPanelModel effectPanelModel = (EffectPanelModel) parcel.readParcelable(EffectChannelModel.class.getClassLoader());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList3.add(parcel.readParcelable(EffectChannelModel.class.getClassLoader()));
            }
            return new EffectChannelModel(string, arrayList, arrayList2, effectPanelModel, string2, string3, arrayList3, parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectChannelModel[] newArray(int i) {
            return new EffectChannelModel[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.version);
        List<? extends Effect> list = this.effects;
        out.writeInt(list.size());
        Iterator<? extends Effect> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        List<? extends EffectCategoryModel> list2 = this.category;
        out.writeInt(list2.size());
        Iterator<? extends EffectCategoryModel> it2 = list2.iterator();
        while (it2.hasNext()) {
            out.writeParcelable(it2.next(), i);
        }
        out.writeParcelable(this.panel, i);
        out.writeString(this.front_effect_id);
        out.writeString(this.rear_effect_id);
        List<? extends Effect> list3 = this.collection;
        out.writeInt(list3.size());
        Iterator<? extends Effect> it3 = list3.iterator();
        while (it3.hasNext()) {
            out.writeParcelable(it3.next(), i);
        }
        out.writeStringList(this.url_prefix);
    }

    public final List<EffectCategoryModel> getCategory_list() {
        return this.category;
    }

    public final List<Effect> getCollection_list() {
        return this.collection;
    }

    public final List<Effect> getEffect_list() {
        return this.effects;
    }

    public String getFront_effect_id() {
        return this.front_effect_id;
    }

    public final EffectPanelModel getPanel_model() {
        return this.panel;
    }

    public String getRear_effect_id() {
        return this.rear_effect_id;
    }

    public List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public String getVersion() {
        return this.version;
    }

    public EffectPanelModel getPanel() {
        return getPanel_model();
    }

    public List<String> getUrlPrefix() {
        return getUrl_prefix();
    }

    public final boolean checkValued() {
        return getPanel_model().checkValued();
    }

    public List<EffectCategoryModel> getCategory() {
        List<EffectCategoryModel> category_list = getCategory_list();
        if (!category_list.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrapEffectCategoryModel(category_list);
        }
        return new ArrayList();
    }

    public List<Effect> getCollection() {
        List<Effect> collection_list = getCollection_list();
        if (!collection_list.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(collection_list);
        }
        return new ArrayList();
    }

    public List<Effect> getEffects() {
        List<Effect> effect_list = getEffect_list();
        if (!effect_list.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(effect_list);
        }
        return new ArrayList();
    }

    public EffectChannelModel() {
        this(null, new ArrayList(), new ArrayList(), new EffectPanelModel(null, null, new UrlModel(new ArrayList(), null, null, null), new ArrayList(), null, null), null, null, new ArrayList(), new ArrayList());
    }

    public void setFront_effect_id(String str) {
        this.front_effect_id = str;
    }

    public void setRear_effect_id(String str) {
        this.rear_effect_id = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public final void setCategory_list(List<? extends EffectCategoryModel> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.category = value;
    }

    public final void setCollection_list(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.collection = value;
    }

    public final void setEffect_list(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.effects = value;
    }

    public final void setPanel_model(EffectPanelModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.panel = value;
    }

    public void setUrl_prefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_prefix = list;
    }

    public void setCategory(List<? extends EffectCategoryModel> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setCategory_list(value);
    }

    public void setCollection(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setCollection_list(value);
    }

    public void setEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setEffect_list(value);
    }

    public void setPanel(EffectPanelModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setPanel_model(value);
    }

    public void setUrlPrefix(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setUrl_prefix(value);
    }

    public EffectChannelModel(String str, List<? extends Effect> effects, List<? extends EffectCategoryModel> category, EffectPanelModel panel, String str2, String str3, List<? extends Effect> collection, List<String> url_prefix) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        this.version = str;
        this.effects = effects;
        this.category = category;
        this.panel = panel;
        this.front_effect_id = str2;
        this.rear_effect_id = str3;
        this.collection = collection;
        this.url_prefix = url_prefix;
    }
}

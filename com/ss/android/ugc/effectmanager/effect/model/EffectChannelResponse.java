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
public class EffectChannelResponse implements Serializable, Parcelable {
    public static final Parcelable.Creator<EffectChannelResponse> CREATOR = new Creator();
    public List<? extends Effect> allCategoryEffects;
    public List<? extends Effect> all_category_effects;
    public List<? extends EffectCategoryResponse> categoryResponseList;
    public List<? extends EffectCategoryResponse> category_responses;
    public List<? extends Effect> collection_list;
    public List<? extends Effect> collections;
    public Effect front_effect;
    public String panel;
    public EffectPanelModel panel_model;
    public Effect rear_effect;
    public List<String> url_prefix;
    public String version;

    public static final class Creator implements Parcelable.Creator<EffectChannelResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectChannelResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            Effect effect = (Effect) parcel.readParcelable(EffectChannelResponse.class.getClassLoader());
            Effect effect2 = (Effect) parcel.readParcelable(EffectChannelResponse.class.getClassLoader());
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(EffectChannelResponse.class.getClassLoader()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(EffectChannelResponse.class.getClassLoader()));
            }
            EffectPanelModel effectPanelModel = (EffectPanelModel) parcel.readParcelable(EffectChannelResponse.class.getClassLoader());
            int i5 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList3.add(parcel.readParcelable(EffectChannelResponse.class.getClassLoader()));
            }
            return new EffectChannelResponse(string, string2, effect, effect2, arrayList, arrayList2, effectPanelModel, arrayList3, parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EffectChannelResponse[] newArray(int i) {
            return new EffectChannelResponse[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.panel);
        out.writeString(this.version);
        out.writeParcelable(this.front_effect, i);
        out.writeParcelable(this.rear_effect, i);
        List<? extends Effect> list = this.all_category_effects;
        out.writeInt(list.size());
        Iterator<? extends Effect> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        List<? extends EffectCategoryResponse> list2 = this.category_responses;
        out.writeInt(list2.size());
        Iterator<? extends EffectCategoryResponse> it2 = list2.iterator();
        while (it2.hasNext()) {
            out.writeParcelable(it2.next(), i);
        }
        out.writeParcelable(this.panel_model, i);
        List<? extends Effect> list3 = this.collection_list;
        out.writeInt(list3.size());
        Iterator<? extends Effect> it3 = list3.iterator();
        while (it3.hasNext()) {
            out.writeParcelable(it3.next(), i);
        }
        out.writeStringList(this.url_prefix);
    }

    public List<Effect> getAll_category_effects() {
        return this.all_category_effects;
    }

    public List<EffectCategoryResponse> getCategory_responses() {
        return this.category_responses;
    }

    public List<Effect> getCollection_list() {
        return this.collection_list;
    }

    public Effect getFront_effect() {
        return this.front_effect;
    }

    public String getPanel() {
        return this.panel;
    }

    public EffectPanelModel getPanel_model() {
        return this.panel_model;
    }

    public Effect getRear_effect() {
        return this.rear_effect;
    }

    public List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public String getVersion() {
        return this.version;
    }

    public Effect getFrontEffect() {
        return getFront_effect();
    }

    public EffectPanelModel getPanelModel() {
        return getPanel_model();
    }

    public Effect getRearEffect() {
        return getRear_effect();
    }

    public List<String> getUrlPrefix() {
        return getUrl_prefix();
    }

    public List<Effect> getAllCategoryEffects() {
        List<Effect> all_category_effects = getAll_category_effects();
        if (!all_category_effects.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(all_category_effects);
        }
        return new ArrayList();
    }

    public List<EffectCategoryResponse> getCategoryResponseList() {
        List<EffectCategoryResponse> category_responses = getCategory_responses();
        if (!category_responses.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrapEffectCategoryResponse(category_responses);
        }
        return new ArrayList();
    }

    public List<Effect> getCollections() {
        List<Effect> collection_list = getCollection_list();
        if (!collection_list.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrap(collection_list);
        }
        return new ArrayList();
    }

    public EffectChannelResponse() {
        this(null, null, null, null, new ArrayList(), new ArrayList(), new EffectPanelModel(null, null, new UrlModel(new ArrayList(), null, null, null), new ArrayList(), null, null), new ArrayList(), new ArrayList());
    }

    public void setFrontEffect(Effect effect) {
        setFront_effect(effect);
    }

    public void setFront_effect(Effect effect) {
        this.front_effect = effect;
    }

    public void setPanel(String str) {
        this.panel = str;
    }

    public void setRearEffect(Effect effect) {
        setRear_effect(effect);
    }

    public void setRear_effect(Effect effect) {
        this.rear_effect = effect;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public void setAll_category_effects(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.all_category_effects = list;
    }

    public void setCategory_responses(List<? extends EffectCategoryResponse> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.category_responses = list;
    }

    public void setCollection_list(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.collection_list = list;
    }

    public void setPanel_model(EffectPanelModel effectPanelModel) {
        Intrinsics.checkNotNullParameter(effectPanelModel, "<set-?>");
        this.panel_model = effectPanelModel;
    }

    public void setUrl_prefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_prefix = list;
    }

    public void setAllCategoryEffects(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.allCategoryEffects = value;
        setAll_category_effects(value);
    }

    public void setCategoryResponseList(List<? extends EffectCategoryResponse> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.categoryResponseList = value;
        setCategory_responses(value);
    }

    public void setCollections(List<? extends Effect> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.collections = value;
        setCollection_list(value);
    }

    public void setPanelModel(EffectPanelModel value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setPanel_model(value);
    }

    public void setUrlPrefix(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setUrl_prefix(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EffectChannelResponse(EffectChannelResponse origin) {
        this(origin.getPanel(), origin.getVersion(), origin.getFront_effect(), origin.getRear_effect(), origin.getAll_category_effects(), origin.getCategory_responses(), origin.getPanel_model(), origin.getCollection_list(), origin.getUrl_prefix());
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public EffectChannelResponse(String str, String str2, Effect effect, Effect effect2, List<? extends Effect> all_category_effects, List<? extends EffectCategoryResponse> category_responses, EffectPanelModel panel_model, List<? extends Effect> collection_list, List<String> url_prefix) {
        Intrinsics.checkNotNullParameter(all_category_effects, "all_category_effects");
        Intrinsics.checkNotNullParameter(category_responses, "category_responses");
        Intrinsics.checkNotNullParameter(panel_model, "panel_model");
        Intrinsics.checkNotNullParameter(collection_list, "collection_list");
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        this.panel = str;
        this.version = str2;
        this.front_effect = effect;
        this.rear_effect = effect2;
        this.all_category_effects = all_category_effects;
        this.category_responses = category_responses;
        this.panel_model = panel_model;
        this.collection_list = collection_list;
        this.url_prefix = url_prefix;
        getPanel_model().setId(getPanel());
        this.allCategoryEffects = new ArrayList();
        this.categoryResponseList = new ArrayList();
        this.collections = new ArrayList();
    }
}

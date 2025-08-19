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
public class PanelInfoModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<PanelInfoModel> CREATOR = new Creator();
    public CategoryEffectModel categoryEffectModel;
    public CategoryEffectModel category_effects;
    public List<? extends EffectCategoryModel> category_list;
    public Extra extra;
    public String front_effect_id;
    public EffectPanelModel panel;
    public String rear_effect_id;
    public List<String> url_prefix;
    public String version;

    public static final class Creator implements Parcelable.Creator<PanelInfoModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PanelInfoModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(PanelInfoModel.class.getClassLoader()));
            }
            return new PanelInfoModel(string, arrayList, (CategoryEffectModel) parcel.readParcelable(PanelInfoModel.class.getClassLoader()), (EffectPanelModel) parcel.readParcelable(PanelInfoModel.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readInt() == 0 ? null : Extra.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PanelInfoModel[] newArray(int i) {
            return new PanelInfoModel[i];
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
        List<? extends EffectCategoryModel> list = this.category_list;
        out.writeInt(list.size());
        Iterator<? extends EffectCategoryModel> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        out.writeParcelable(this.category_effects, i);
        out.writeParcelable(this.panel, i);
        out.writeString(this.front_effect_id);
        out.writeString(this.rear_effect_id);
        out.writeStringList(this.url_prefix);
        Extra extra = this.extra;
        if (extra == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            extra.writeToParcel(out, i);
        }
    }

    public static final class Extra implements Serializable, Parcelable {
        public static final Parcelable.Creator<Extra> CREATOR = new Creator();
        public String rec_id = "";

        public static final class Creator implements Parcelable.Creator<Extra> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Extra createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                parcel.readInt();
                return new Extra();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Extra[] newArray(int i) {
                return new Extra[i];
            }
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeInt(1);
        }

        public final String getRec_id() {
            return this.rec_id;
        }

        public final void setRec_id(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.rec_id = str;
        }
    }

    public CategoryEffectModel getCategory_effects() {
        return this.category_effects;
    }

    public List<EffectCategoryModel> getCategory_list() {
        return this.category_list;
    }

    public final EffectPanelModel getEffect_panel() {
        return this.panel;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public String getFront_effect_id() {
        return this.front_effect_id;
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

    public CategoryEffectModel getCategoryEffectModel() {
        return getCategory_effects();
    }

    public EffectPanelModel getPanel() {
        return getEffect_panel();
    }

    public List<String> getUrlPrefix() {
        return getUrl_prefix();
    }

    public String getRecID() {
        Extra extra = this.extra;
        if (extra == null) {
            return null;
        }
        return extra.getRec_id();
    }

    public PanelInfoModel() {
        this("", new ArrayList(), null, null, null, null, new ArrayList(), null);
    }

    public List<EffectCategoryModel> getCategoryList() {
        List<EffectCategoryModel> category_list = getCategory_list();
        if (!category_list.isEmpty()) {
            return DataExchangeUtil.INSTANCE.wrapEffectCategoryModel(category_list);
        }
        return new ArrayList();
    }

    public void setCategory_effects(CategoryEffectModel categoryEffectModel) {
        this.category_effects = categoryEffectModel;
    }

    public final void setEffect_panel(EffectPanelModel effectPanelModel) {
        this.panel = effectPanelModel;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public void setFront_effect_id(String str) {
        this.front_effect_id = str;
    }

    public void setPanel(EffectPanelModel effectPanelModel) {
        setEffect_panel(effectPanelModel);
    }

    public void setRear_effect_id(String str) {
        this.rear_effect_id = str;
    }

    public void setCategoryEffectModel(CategoryEffectModel categoryEffectModel) {
        this.categoryEffectModel = categoryEffectModel;
        setCategory_effects(categoryEffectModel);
    }

    public void setCategory_list(List<? extends EffectCategoryModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.category_list = list;
    }

    public void setUrl_prefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_prefix = list;
    }

    public void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public void setCategoryList(List<? extends EffectCategoryModel> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setCategory_list(value);
    }

    public void setUrlPrefix(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        setUrl_prefix(value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PanelInfoModel(PanelInfoModel origin) {
        this(origin.getVersion(), origin.getCategory_list(), origin.getCategory_effects(), origin.panel, origin.getFront_effect_id(), origin.getRear_effect_id(), origin.getUrl_prefix(), origin.extra);
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public PanelInfoModel(String version, List<? extends EffectCategoryModel> category_list, CategoryEffectModel categoryEffectModel, EffectPanelModel effectPanelModel, String str, String str2, List<String> url_prefix, Extra extra) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(category_list, "category_list");
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        this.version = version;
        this.category_list = category_list;
        this.category_effects = categoryEffectModel;
        this.panel = effectPanelModel;
        this.front_effect_id = str;
        this.rear_effect_id = str2;
        this.url_prefix = url_prefix;
        this.extra = extra;
    }
}

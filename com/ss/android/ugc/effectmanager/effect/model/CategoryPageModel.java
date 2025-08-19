package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CategoryPageModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<CategoryPageModel> CREATOR = new Creator();
    public CategoryEffectModel category_effects;
    public Extra extra;
    public List<String> url_prefix;

    public static final class Creator implements Parcelable.Creator<CategoryPageModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CategoryPageModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CategoryPageModel((CategoryEffectModel) parcel.readParcelable(CategoryPageModel.class.getClassLoader()), parcel.createStringArrayList(), (Extra) parcel.readSerializable());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CategoryPageModel[] newArray(int i) {
            return new CategoryPageModel[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeParcelable(this.category_effects, i);
        out.writeStringList(this.url_prefix);
        out.writeSerializable(this.extra);
    }

    public static final class Extra implements Serializable {
        public String rec_id = "";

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

    public final Extra getExtra() {
        return this.extra;
    }

    public List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public CategoryEffectModel getCategoryEffects() {
        return getCategory_effects();
    }

    public CategoryPageModel() {
        this(null, new ArrayList(), null);
    }

    public String getRecId() {
        Extra extra = this.extra;
        if (extra == null) {
            return null;
        }
        return extra.getRec_id();
    }

    public void setCategoryEffects(CategoryEffectModel categoryEffectModel) {
        setCategory_effects(categoryEffectModel);
    }

    public void setCategory_effects(CategoryEffectModel categoryEffectModel) {
        this.category_effects = categoryEffectModel;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public void setUrl_prefix(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.url_prefix = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CategoryPageModel(CategoryPageModel origin) {
        this(origin.getCategory_effects(), origin.getUrl_prefix(), origin.extra);
        Intrinsics.checkNotNullParameter(origin, "origin");
    }

    public CategoryPageModel(CategoryEffectModel categoryEffectModel, List<String> url_prefix, Extra extra) {
        Intrinsics.checkNotNullParameter(url_prefix, "url_prefix");
        this.category_effects = categoryEffectModel;
        this.url_prefix = url_prefix;
        this.extra = extra;
    }
}

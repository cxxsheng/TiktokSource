package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.effect.DataExchangeUtil;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CategoryInfoModelList implements Serializable, Parcelable {
    public static final Parcelable.Creator<CategoryInfoModelList> CREATOR = new Creator();
    public List<? extends EffectCategoryModel> category_list;

    public static final class Creator implements Parcelable.Creator<CategoryInfoModelList> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CategoryInfoModelList createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CategoryInfoModelList();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CategoryInfoModelList[] newArray(int i) {
            return new CategoryInfoModelList[i];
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

    public List<EffectCategoryModel> getCategory_list() {
        return this.category_list;
    }

    public List<EffectCategoryModel> getCategoryList() {
        List<EffectCategoryModel> category_list = getCategory_list();
        if (category_list != null && (!category_list.isEmpty())) {
            return DataExchangeUtil.INSTANCE.wrapEffectCategoryModel(category_list);
        }
        return null;
    }

    public void setCategoryList(List<? extends EffectCategoryModel> list) {
        setCategory_list(list);
    }

    public void setCategory_list(List<? extends EffectCategoryModel> list) {
        this.category_list = list;
    }
}

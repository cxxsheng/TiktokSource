package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.NewBeautyModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniBeautyData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniBeautyData> CREATOR = new Parcelable.Creator<InfiniBeautyData>() { // from class: X.0TlN
        @Override // android.os.Parcelable.Creator
        public final InfiniBeautyData[] newArray(int i) {
            return new InfiniBeautyData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniBeautyData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            boolean z = false;
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(InfiniBeautyData.class.getClassLoader()));
            }
            if (parcel.readInt() != 0) {
                z = true;
            }
            return new InfiniBeautyData(arrayList, z);
        }
    };

    @CCG(draftName = "beauty_model_list", owner = "penggongwei")
    public List<NewBeautyModel> beautyModelList;

    @CCG(draftName = "has_apply_beauty", owner = "penggongwei")
    public boolean hasApplyBeauty;

    public final Object[] LIZ() {
        return new Object[]{this.beautyModelList, Boolean.valueOf(this.hasApplyBeauty)};
    }

    public final InfiniBeautyData copy(List<NewBeautyModel> beautyModelList, boolean z) {
        Intrinsics.checkNotNullParameter(beautyModelList, "beautyModelList");
        return new InfiniBeautyData(beautyModelList, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InfiniBeautyData) {
            return CheckNpe.checkEqual(((InfiniBeautyData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InfiniBeautyData:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<NewBeautyModel> list = this.beautyModelList;
        dest.writeInt(list.size());
        Iterator<NewBeautyModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeInt(this.hasApplyBeauty ? 1 : 0);
    }

    public final List<NewBeautyModel> getBeautyModelList() {
        return this.beautyModelList;
    }

    public final boolean getHasApplyBeauty() {
        return this.hasApplyBeauty;
    }

    public InfiniBeautyData() {
        this(new ArrayList(), false);
    }

    public final void setHasApplyBeauty(boolean z) {
        this.hasApplyBeauty = z;
    }

    public final void setBeautyModelList(List<NewBeautyModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.beautyModelList = list;
    }

    public InfiniBeautyData(List<NewBeautyModel> beautyModelList, boolean z) {
        Intrinsics.checkNotNullParameter(beautyModelList, "beautyModelList");
        this.beautyModelList = beautyModelList;
        this.hasApplyBeauty = z;
    }
}

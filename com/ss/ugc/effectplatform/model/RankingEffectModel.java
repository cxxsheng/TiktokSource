package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.ugc.effectplatform.model.RankingEffectModel;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes2.dex */
public class RankingEffectModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RankingEffectModel> CREATOR = new Parcelable.Creator<RankingEffectModel>() { // from class: X.0FgD
        @Override // android.os.Parcelable.Creator
        public final RankingEffectModel[] newArray(int i) {
            return new RankingEffectModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RankingEffectModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new RankingEffectModel(string, string2, numValueOf, (UrlModel) parcel.readParcelable(RankingEffectModel.class.getClassLoader()));
        }
    };
    public String category_key;
    public String category_name;
    public Integer ranking;
    public UrlModel ranking_url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.category_key);
        out.writeString(this.category_name);
        Integer num = this.ranking;
        if (num == null) {
            iIntValue = 0;
        } else {
            out.writeInt(1);
            iIntValue = num.intValue();
        }
        out.writeInt(iIntValue);
        out.writeParcelable(this.ranking_url, i);
    }

    public String getCategory_key() {
        return this.category_key;
    }

    public String getCategory_name() {
        return this.category_name;
    }

    public Integer getRanking() {
        return this.ranking;
    }

    public UrlModel getRanking_url() {
        return this.ranking_url;
    }

    public RankingEffectModel() {
        this("", "", 0, new UrlModel(new ArrayList(), null, null, null));
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iIntValue;
        String category_key = getCategory_key();
        int iHashCode3 = 0;
        if (category_key == null) {
            iHashCode = 0;
        } else {
            iHashCode = category_key.hashCode();
        }
        int i = iHashCode * 31;
        String category_name = getCategory_name();
        if (category_name == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = category_name.hashCode();
        }
        int i2 = (i + iHashCode2) * 31;
        Integer ranking = getRanking();
        if (ranking == null) {
            iIntValue = 0;
        } else {
            iIntValue = ranking.intValue();
        }
        int i3 = (i2 + iIntValue) * 31;
        UrlModel ranking_url = getRanking_url();
        if (ranking_url != null) {
            iHashCode3 = ranking_url.hashCode();
        }
        return i3 + iHashCode3;
    }

    public void setCategory_key(String str) {
        this.category_key = str;
    }

    public void setCategory_name(String str) {
        this.category_name = str;
    }

    public void setRanking(Integer num) {
        this.ranking = num;
    }

    public void setRanking_url(UrlModel urlModel) {
        this.ranking_url = urlModel;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(getClass()), Reflection.getOrCreateKotlinClass(obj.getClass()))) {
            return false;
        }
        RankingEffectModel rankingEffectModel = (RankingEffectModel) obj;
        if (Intrinsics.areEqual(getCategory_key(), rankingEffectModel.getCategory_key()) && Intrinsics.areEqual(getCategory_name(), rankingEffectModel.getCategory_name()) && Intrinsics.areEqual(getRanking(), rankingEffectModel.getRanking()) && Intrinsics.areEqual(getRanking_url(), rankingEffectModel.getRanking_url())) {
            return true;
        }
        return false;
    }

    public RankingEffectModel(String str, String str2, Integer num, UrlModel urlModel) {
        this.category_key = str;
        this.category_name = str2;
        this.ranking = num;
        this.ranking_url = urlModel;
    }
}

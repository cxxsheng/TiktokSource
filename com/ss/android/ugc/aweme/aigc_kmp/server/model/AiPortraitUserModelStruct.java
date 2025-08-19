package com.ss.android.ugc.aweme.aigc_kmp.server.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitUserModelStruct;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AiPortraitUserModelStruct implements Parcelable, Serializable {
    public static final Parcelable.Creator<AiPortraitUserModelStruct> CREATOR = new Parcelable.Creator<AiPortraitUserModelStruct>() { // from class: X.0GHJ
        @Override // android.os.Parcelable.Creator
        public final AiPortraitUserModelStruct[] newArray(int i) {
            return new AiPortraitUserModelStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AiPortraitUserModelStruct createFromParcel(Parcel parcel) {
            Long lValueOf;
            ArrayList arrayList;
            Boolean boolValueOf;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            boolean z = false;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(AiPortraitModelStruct.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new AiPortraitUserModelStruct(lValueOf, arrayList, boolValueOf, numValueOf, numValueOf2);
        }
    };

    @SerializedName("daily_remaining_create_times")
    public final Integer dailyRemainingCreateTimes;

    @SerializedName("has_created_model")
    public final Boolean hasCreatedModel;

    @SerializedName("model_list")
    public List<AiPortraitModelStruct> modelList;

    @SerializedName("remaining_create_times")
    public final Integer remainingCreateTimes;

    @SerializedName("user_id")
    public final Long userId;

    public final AiPortraitUserModelStruct copy(Long l, List<AiPortraitModelStruct> list, Boolean bool, Integer num, Integer num2) {
        return new AiPortraitUserModelStruct(l, list, bool, num, num2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AiPortraitUserModelStruct)) {
            return false;
        }
        AiPortraitUserModelStruct aiPortraitUserModelStruct = (AiPortraitUserModelStruct) obj;
        return Intrinsics.areEqual(this.userId, aiPortraitUserModelStruct.userId) && Intrinsics.areEqual(this.modelList, aiPortraitUserModelStruct.modelList) && Intrinsics.areEqual(this.hasCreatedModel, aiPortraitUserModelStruct.hasCreatedModel) && Intrinsics.areEqual(this.dailyRemainingCreateTimes, aiPortraitUserModelStruct.dailyRemainingCreateTimes) && Intrinsics.areEqual(this.remainingCreateTimes, aiPortraitUserModelStruct.remainingCreateTimes);
    }

    public int hashCode() {
        Long l = this.userId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<AiPortraitModelStruct> list = this.modelList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.hasCreatedModel;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.dailyRemainingCreateTimes;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.remainingCreateTimes;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiPortraitUserModelStruct(userId=");
        sb.append(this.userId);
        sb.append(", modelList=");
        sb.append(this.modelList);
        sb.append(", hasCreatedModel=");
        sb.append(this.hasCreatedModel);
        sb.append(", dailyRemainingCreateTimes=");
        sb.append(this.dailyRemainingCreateTimes);
        sb.append(", remainingCreateTimes=");
        sb.append(this.remainingCreateTimes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l = this.userId;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        List<AiPortraitModelStruct> list = this.modelList;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AiPortraitModelStruct> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        Boolean bool = this.hasCreatedModel;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Integer num = this.dailyRemainingCreateTimes;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.remainingCreateTimes;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final Integer getDailyRemainingCreateTimes() {
        return this.dailyRemainingCreateTimes;
    }

    public final Integer getDailyRemainingCreateTimesImpl() {
        return this.dailyRemainingCreateTimes;
    }

    public final Boolean getHasCreatedModel() {
        return this.hasCreatedModel;
    }

    public final Boolean getHasCreatedModelImpl() {
        return this.hasCreatedModel;
    }

    public final List<AiPortraitModelStruct> getModelList() {
        return this.modelList;
    }

    public final List<AiPortraitModelStruct> getModelListImpl() {
        return this.modelList;
    }

    public final Integer getRemainingCreateTimes() {
        return this.remainingCreateTimes;
    }

    public final Integer getRemainingCreateTimesImpl() {
        return this.remainingCreateTimes;
    }

    public final Long getUserId() {
        return this.userId;
    }

    public final Long getUserIdImpl() {
        return this.userId;
    }

    public AiPortraitUserModelStruct() {
        this(null, null, null, null, null);
    }

    public final boolean createTimesIsNotEnough() {
        Integer num;
        Integer num2 = this.dailyRemainingCreateTimes;
        if (num2 != null && num2.intValue() > 0 && (num = this.remainingCreateTimes) != null && num.intValue() > 0) {
            return false;
        }
        return true;
    }

    public final void setModelList(List<AiPortraitModelStruct> list) {
        this.modelList = list;
    }

    public AiPortraitUserModelStruct(Long l, List<AiPortraitModelStruct> list, Boolean bool, Integer num, Integer num2) {
        this.userId = l;
        this.modelList = list;
        this.hasCreatedModel = bool;
        this.dailyRemainingCreateTimes = num;
        this.remainingCreateTimes = num2;
    }
}

package com.ss.android.ugc.aweme.ml.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SmartFeedLoadMoreStrategyConfig implements Parcelable {
    public static final Parcelable.Creator<SmartFeedLoadMoreStrategyConfig> CREATOR = new C445510HSg(SmartFeedLoadMoreStrategyConfig.class);

    @SerializedName("default")
    public int defaultIndex;

    @SerializedName("label_index_mapping")
    public List<String> labelIndexMapping;

    @SerializedName("plan")
    public List<FeedLoadMorePlan> plans;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.defaultIndex);
        parcel.writeStringList(this.labelIndexMapping);
        parcel.writeTypedList(this.plans);
    }

    public SmartFeedLoadMoreStrategyConfig() {
    }

    public final int getDefaultIndex() {
        return this.defaultIndex;
    }

    public final List<String> getLabelIndexMapping() {
        return this.labelIndexMapping;
    }

    public final List<FeedLoadMorePlan> getPlans() {
        return this.plans;
    }

    public final void setDefaultIndex(int i) {
        this.defaultIndex = i;
    }

    public final void setLabelIndexMapping(List<String> list) {
        this.labelIndexMapping = list;
    }

    public final void setPlans(List<FeedLoadMorePlan> list) {
        this.plans = list;
    }

    public SmartFeedLoadMoreStrategyConfig(Parcel parcel) {
        this.defaultIndex = parcel.readInt();
        this.labelIndexMapping = parcel.createStringArrayList();
        this.plans = parcel.createTypedArrayList(FeedLoadMorePlan.CREATOR);
    }

    public final FeedLoadMorePlan getPlanByIndex(int i) {
        List<FeedLoadMorePlan> list = this.plans;
        if (list != null && this.labelIndexMapping != null && i >= 0 && i < list.size()) {
            return list.get(i);
        }
        return null;
    }

    public final FeedLoadMorePlan getPlan(String label) {
        List<String> list;
        Intrinsics.checkNotNullParameter(label, "label");
        List<FeedLoadMorePlan> list2 = this.plans;
        if (list2 != null && (list = this.labelIndexMapping) != null) {
            Intrinsics.checkNotNull(list);
            int iIndexOf = list.indexOf(label);
            if (iIndexOf >= 0 && iIndexOf < list2.size()) {
                return list2.get(iIndexOf);
            }
            return null;
        }
        return null;
    }
}

package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C1748690vUu;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.playpanel.FeaturePanelConf;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FeaturePanelListConfig extends IBusinessData {
    public static final Parcelable.Creator<FeaturePanelListConfig> CREATOR = new C445510HSg(FeaturePanelListConfig.class);

    @SerializedName("items")
    public List<FeaturePanelConf> a;

    @SerializedName("bases")
    public List<String> b;

    public FeaturePanelListConfig(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(FeaturePanelConf.CREATOR);
        this.b = parcel.createStringArrayList();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.a);
        parcel.writeStringList(this.b);
    }

    public FeaturePanelListConfig() {
    }

    public final List<String> LIZIZ() {
        return this.b;
    }

    public final List<FeaturePanelConf> LIZJ() {
        return this.a;
    }

    public final void LIZ(FeaturePanelListConfig diffConf) {
        List<FeaturePanelConf> arrayList;
        Object next;
        Intrinsics.checkNotNullParameter(diffConf, "diffConf");
        List<FeaturePanelConf> list = diffConf.a;
        if (list != null) {
            List<FeaturePanelConf> list2 = this.a;
            if (list2 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) == null) {
                arrayList = new ArrayList<>();
            }
            for (FeaturePanelConf featurePanelConf : list) {
                Integer operation = featurePanelConf.getOperation();
                if (operation != null && operation.intValue() == 1) {
                    if (C1748690vUu.LIZ(featurePanelConf.getKey())) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS918S0100000_34(featurePanelConf, 828));
                    }
                    arrayList.add(featurePanelConf.cloneUsingGson());
                } else {
                    Integer operation2 = featurePanelConf.getOperation();
                    if (operation2 != null && operation2.intValue() == 2) {
                        Iterator<T> it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((FeaturePanelConf) next).getKey(), featurePanelConf.getKey())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        FeaturePanelConf featurePanelConf2 = (FeaturePanelConf) next;
                        if (featurePanelConf2 != null) {
                            featurePanelConf2.applyDiff(featurePanelConf.cloneUsingGson());
                        }
                    } else {
                        Integer operation3 = featurePanelConf.getOperation();
                        if (operation3 != null && operation3.intValue() == 3) {
                            CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS918S0100000_34(featurePanelConf, 829));
                        }
                    }
                }
            }
            this.a = arrayList;
        }
    }
}

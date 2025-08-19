package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C1748690vUu;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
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
public final class ServiceComponentConf extends IBusinessData {
    public static final Parcelable.Creator<ServiceComponentConf> CREATOR = new C445510HSg(ServiceComponentConf.class);

    @SerializedName("component_conf")
    public List<ServiceComponentSingleConf> a;

    @SerializedName("show_count")
    public Integer b;

    @SerializedName("base_conf")
    public List<String> c;

    @SerializedName(Scene.SCENE_SERVICE)
    public String d;

    @SerializedName("last_update_time")
    public Long e;

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.a);
        if (this.b == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.b.intValue());
        }
        parcel.writeStringList(this.c);
        parcel.writeString(this.d);
        if (this.e == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.e.longValue());
        }
    }

    public ServiceComponentConf() {
    }

    public final List<String> LIZJ() {
        return this.c;
    }

    public final List<ServiceComponentSingleConf> LIZLLL() {
        return this.a;
    }

    public final Long LJ() {
        return this.e;
    }

    public final String LJFF() {
        return this.d;
    }

    public final ServiceComponentConf LIZIZ() {
        ServiceComponentConf serviceComponentConf = (ServiceComponentConf) GsonUtil.LJ(ServiceComponentConf.class, GsonUtil.LJIIJJI(this));
        if (serviceComponentConf == null) {
            return this;
        }
        return serviceComponentConf;
    }

    public final void LJI(List<ServiceComponentSingleConf> list) {
        this.a = list;
    }

    public final void LJII(Long l) {
        this.e = l;
    }

    public ServiceComponentConf(Parcel parcel) {
        super(parcel);
        this.a = parcel.createTypedArrayList(ServiceComponentSingleConf.CREATOR);
        if (parcel.readByte() == 0) {
            this.b = null;
        } else {
            this.b = Integer.valueOf(parcel.readInt());
        }
        this.c = parcel.createStringArrayList();
        this.d = parcel.readString();
        if (parcel.readByte() == 0) {
            this.e = null;
        } else {
            this.e = Long.valueOf(parcel.readLong());
        }
    }

    public final void LIZ(ServiceComponentConf diffConf) {
        List<ServiceComponentSingleConf> arrayList;
        Object next;
        Intrinsics.checkNotNullParameter(diffConf, "diffConf");
        Integer num = diffConf.b;
        if (num != null) {
            this.b = Integer.valueOf(num.intValue());
        }
        List<ServiceComponentSingleConf> list = diffConf.a;
        if (list != null) {
            List<ServiceComponentSingleConf> list2 = this.a;
            if (list2 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) == null) {
                arrayList = new ArrayList<>();
            }
            for (ServiceComponentSingleConf serviceComponentSingleConf : list) {
                Integer numLJI = serviceComponentSingleConf.LJI();
                if (numLJI != null && numLJI.intValue() == 1) {
                    if (C1748690vUu.LIZ(serviceComponentSingleConf.LIZLLL())) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS918S0100000_34(serviceComponentSingleConf, 830));
                    }
                    arrayList.add(serviceComponentSingleConf.LIZIZ());
                } else {
                    Integer numLJI2 = serviceComponentSingleConf.LJI();
                    if (numLJI2 != null && numLJI2.intValue() == 2) {
                        Iterator<T> it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((ServiceComponentSingleConf) next).LIZLLL(), serviceComponentSingleConf.LIZLLL())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ServiceComponentSingleConf serviceComponentSingleConf2 = (ServiceComponentSingleConf) next;
                        if (serviceComponentSingleConf2 != null) {
                            serviceComponentSingleConf2.LIZ(serviceComponentSingleConf.LIZIZ());
                        }
                    } else {
                        Integer numLJI3 = serviceComponentSingleConf.LJI();
                        if (numLJI3 != null && numLJI3.intValue() == 3) {
                            CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS918S0100000_34(serviceComponentSingleConf, 831));
                        }
                    }
                }
            }
            this.a = arrayList;
        }
    }
}

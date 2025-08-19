package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C1748690vUu;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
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
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ActionbarConf extends IBusinessData {
    public static final Parcelable.Creator<ActionbarConf> CREATOR = new C445510HSg(ActionbarConf.class);

    @SerializedName("btn_conf")
    public List<ActionbarButtonConf> a;

    @SerializedName("sort_group_conf")
    public List<SortGroupConf> b;

    @SerializedName("show_count")
    public Integer c;

    @SerializedName("ui_style")
    public String d;

    @SerializedName("base_conf")
    public List<String> e;
    public transient boolean f;

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.IBusinessData, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.a);
        parcel.writeTypedList(this.b);
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.c.intValue());
        }
        parcel.writeString(this.d);
        parcel.writeStringList(this.e);
    }

    public final List<String> LIZIZ() {
        return this.e;
    }

    public final List<ActionbarButtonConf> LIZJ() {
        return this.a;
    }

    public final Integer LIZLLL() {
        return this.c;
    }

    public final List<SortGroupConf> LJ() {
        return this.b;
    }

    public final String LJFF() {
        return this.d;
    }

    public ActionbarConf() {
        this.f = true;
    }

    public ActionbarConf(Parcel parcel) {
        Integer numValueOf;
        super(parcel);
        this.f = true;
        this.a = parcel.createTypedArrayList(ActionbarButtonConf.CREATOR);
        this.b = parcel.createTypedArrayList(SortGroupConf.CREATOR);
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.c = numValueOf;
        this.d = parcel.readString();
        this.e = parcel.createStringArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(ActionbarConf diffActionbar) {
        List<SortGroupConf> arrayList;
        Object next;
        List<ActionbarButtonConf> arrayList2;
        Object next2;
        Intrinsics.checkNotNullParameter(diffActionbar, "diffActionbar");
        Integer num = diffActionbar.c;
        if (num != null) {
            this.c = Integer.valueOf(num.intValue());
        }
        String str = diffActionbar.d;
        if (str != null) {
            this.d = str;
        }
        List<ActionbarButtonConf> list = diffActionbar.a;
        if (list != null) {
            List<ActionbarButtonConf> list2 = this.a;
            if (list2 == null || (arrayList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) == null) {
                arrayList2 = new ArrayList<>();
            }
            for (ActionbarButtonConf actionbarButtonConf : list) {
                if (actionbarButtonConf.n) {
                    Integer numLJIIIZ = actionbarButtonConf.LJIIIZ();
                    if (numLJIIIZ != null && numLJIIIZ.intValue() == 1) {
                        if (C1748690vUu.LIZ(actionbarButtonConf.getId())) {
                            CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList2, (Function1) new ALambdaS918S0100000_34(actionbarButtonConf, 857));
                        }
                        Object objLJ = GsonUtil.LJ(ActionbarButtonConf.class, GsonUtil.LJIIJJI(actionbarButtonConf));
                        if (objLJ != 0) {
                            actionbarButtonConf = objLJ;
                        }
                        arrayList2.add(actionbarButtonConf);
                    } else {
                        Integer numLJIIIZ2 = actionbarButtonConf.LJIIIZ();
                        if (numLJIIIZ2 != null && numLJIIIZ2.intValue() == 2) {
                            Iterator<T> it = arrayList2.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next2 = it.next();
                                    if (Intrinsics.areEqual(((ActionbarButtonConf) next2).getId(), actionbarButtonConf.getId())) {
                                        break;
                                    }
                                } else {
                                    next2 = null;
                                    break;
                                }
                            }
                            ActionbarButtonConf actionbarButtonConf2 = (ActionbarButtonConf) next2;
                            if (actionbarButtonConf2 != null) {
                                ActionbarButtonConf actionbarButtonConf3 = (ActionbarButtonConf) GsonUtil.LJ(ActionbarButtonConf.class, GsonUtil.LJIIJJI(actionbarButtonConf));
                                if (actionbarButtonConf3 != null) {
                                    actionbarButtonConf = actionbarButtonConf3;
                                }
                                actionbarButtonConf2.LIZ(actionbarButtonConf);
                            }
                        } else {
                            Integer numLJIIIZ3 = actionbarButtonConf.LJIIIZ();
                            if (numLJIIIZ3 == null || numLJIIIZ3.intValue() != 3 || CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList2, (Function1) new ALambdaS918S0100000_34(actionbarButtonConf, 858))) {
                            }
                        }
                    }
                }
            }
            this.a = arrayList2;
        }
        List<SortGroupConf> list3 = diffActionbar.b;
        if (list3 != null) {
            if (!((Boolean) AcbSortGroupDiffEnable.LIZ.getValue()).booleanValue()) {
                this.b = list3;
                return;
            }
            List<SortGroupConf> list4 = this.b;
            if (list4 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list4)) == null) {
                arrayList = new ArrayList<>();
            }
            for (SortGroupConf sortGroupConf : list3) {
                Integer numLIZIZ = sortGroupConf.LIZIZ();
                if (numLIZIZ != null && numLIZIZ.intValue() == 1) {
                    if (C1748690vUu.LIZ(sortGroupConf.getId())) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS893S0100000_9(sortGroupConf, 206));
                    }
                    Object objLJ2 = GsonUtil.LJ(SortGroupConf.class, GsonUtil.LJIIJJI(sortGroupConf));
                    if (objLJ2 != 0) {
                        sortGroupConf = objLJ2;
                    }
                    arrayList.add(sortGroupConf);
                } else {
                    Integer numLIZIZ2 = sortGroupConf.LIZIZ();
                    if (numLIZIZ2 != null && numLIZIZ2.intValue() == 2) {
                        Iterator<T> it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (Intrinsics.areEqual(((SortGroupConf) next).getId(), sortGroupConf.getId())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        SortGroupConf sortGroupConf2 = (SortGroupConf) next;
                        if (sortGroupConf2 != null) {
                            SortGroupConf sortGroupConf3 = (SortGroupConf) GsonUtil.LJ(SortGroupConf.class, GsonUtil.LJIIJJI(sortGroupConf));
                            if (sortGroupConf3 != null) {
                                sortGroupConf = sortGroupConf3;
                            }
                            sortGroupConf2.LIZ(sortGroupConf);
                        }
                    } else {
                        Integer numLIZIZ3 = sortGroupConf.LIZIZ();
                        if (numLIZIZ3 == null || numLIZIZ3.intValue() != 3 || CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS893S0100000_9(sortGroupConf, 207))) {
                        }
                    }
                }
            }
            this.b = arrayList;
        }
    }
}

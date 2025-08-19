package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C1748690vUu;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ActionbarButtonConf implements Parcelable {
    public static final Parcelable.Creator<ActionbarButtonConf> CREATOR = new C445510HSg(ActionbarButtonConf.class);

    @SerializedName("id")
    public String a;

    @SerializedName("operation")
    public Integer b;

    @SerializedName("priorityV2")
    public Float c;

    @SerializedName("priority")
    public Integer d;

    @SerializedName("dynamic_btn")
    public DynamicBtn e;

    @SerializedName("select_mode")
    public Integer f;

    @SerializedName("click_refresh_mode")
    public Integer g;

    @SerializedName("type")
    public Integer h;

    @SerializedName("sort_name")
    public String i;

    @SerializedName("hit")
    public List<ActionbarShowInfo> j;

    @SerializedName("local_is_modify")
    public boolean k;

    @SerializedName("default")
    public ActionbarShowInfo l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("exit_configs")
    public List<StraExitConfig> f10844m;
    public transient boolean n = true;

    @SerializedName("mob_extra")
    public Map<String, String> o;

    @SerializedName("dynamic_biz")
    public String p;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        if (this.b == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.b.intValue());
        }
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.c.floatValue());
        }
        if (this.d == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.d.intValue());
        }
        parcel.writeParcelable(this.e, i);
        if (this.f == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.f.intValue());
        }
        if (this.g == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.g.intValue());
        }
        if (this.h == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.h.intValue());
        }
        parcel.writeString(this.i);
        parcel.writeTypedList(this.j);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.l, i);
        parcel.writeTypedList(this.f10844m);
        parcel.writeMap(this.o);
        parcel.writeString(this.p);
    }

    public final Integer LIZIZ() {
        return this.g;
    }

    public final ActionbarShowInfo LIZJ() {
        return this.l;
    }

    public final String LIZLLL() {
        return this.p;
    }

    public final DynamicBtn LJ() {
        return this.e;
    }

    public final List<StraExitConfig> LJFF() {
        return this.f10844m;
    }

    public final List<ActionbarShowInfo> LJI() {
        return this.j;
    }

    public final Map<String, String> LJII() {
        return this.o;
    }

    public final Integer LJIIIIZZ() {
        return this.d;
    }

    public final Integer LJIIIZ() {
        return this.b;
    }

    public final Float LJIIJ() {
        return this.c;
    }

    public final Integer LJIIJJI() {
        return this.f;
    }

    public final String LJIIL() {
        return this.i;
    }

    public final Integer LJIILIIL() {
        return this.h;
    }

    public final String getId() {
        return this.a;
    }

    public ActionbarButtonConf() {
    }

    public ActionbarButtonConf(Parcel parcel) {
        this.a = parcel.readString();
        if (parcel.readByte() == 0) {
            this.b = null;
        } else {
            this.b = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            this.c = Float.valueOf(parcel.readFloat());
        }
        if (parcel.readByte() == 0) {
            this.d = null;
        } else {
            this.d = Integer.valueOf(parcel.readInt());
        }
        this.e = (DynamicBtn) parcel.readParcelable(DynamicBtn.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.f = null;
        } else {
            this.f = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.g = null;
        } else {
            this.g = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.h = null;
        } else {
            this.h = Integer.valueOf(parcel.readInt());
        }
        this.i = parcel.readString();
        this.j = parcel.createTypedArrayList(ActionbarShowInfo.CREATOR);
        this.k = parcel.readByte() != 0;
        this.l = (ActionbarShowInfo) parcel.readParcelable(ActionbarShowInfo.class.getClassLoader());
        this.f10844m = parcel.createTypedArrayList(StraExitConfig.CREATOR);
        this.o = parcel.readHashMap(ActionbarButtonConf.class.getClassLoader());
        this.p = parcel.readString();
    }

    public final void LIZ(ActionbarButtonConf diffButtonConf) {
        List<ActionbarShowInfo> arrayList;
        Object next;
        Intrinsics.checkNotNullParameter(diffButtonConf, "diffButtonConf");
        Float f = diffButtonConf.c;
        if (f != null) {
            this.c = Float.valueOf(f.floatValue());
        }
        Integer num = diffButtonConf.h;
        if (num != null) {
            this.h = Integer.valueOf(num.intValue());
        }
        String str = diffButtonConf.i;
        if (str != null) {
            this.i = str;
        }
        Integer num2 = diffButtonConf.f;
        if (num2 != null) {
            this.f = Integer.valueOf(num2.intValue());
        }
        Integer num3 = diffButtonConf.g;
        if (num3 != null) {
            this.g = Integer.valueOf(num3.intValue());
        }
        DynamicBtn dynamicBtn = diffButtonConf.e;
        if (dynamicBtn != null) {
            DynamicBtn dynamicBtn2 = this.e;
            if (dynamicBtn2 == null) {
                this.e = dynamicBtn;
            } else {
                dynamicBtn2.LIZ(dynamicBtn);
            }
        }
        String str2 = diffButtonConf.p;
        if (str2 != null) {
            this.p = str2;
        }
        List<StraExitConfig> list = diffButtonConf.f10844m;
        if (list != null) {
            this.f10844m = list;
        }
        this.k = diffButtonConf.k;
        Map<String, String> map = diffButtonConf.o;
        if (map != null) {
            this.o = map;
        }
        ActionbarShowInfo actionbarShowInfo = diffButtonConf.l;
        if (actionbarShowInfo != null) {
            Integer numLJIIJ = actionbarShowInfo.LJIIJ();
            if (numLJIIJ != null && numLJIIJ.intValue() == 1) {
                this.l = actionbarShowInfo;
            } else {
                Integer numLJIIJ2 = actionbarShowInfo.LJIIJ();
                if (numLJIIJ2 != null && numLJIIJ2.intValue() == 2) {
                    ActionbarShowInfo actionbarShowInfo2 = this.l;
                    if (actionbarShowInfo2 != null) {
                        actionbarShowInfo2.LIZ(actionbarShowInfo);
                    }
                } else {
                    Integer numLJIIJ3 = actionbarShowInfo.LJIIJ();
                    if (numLJIIJ3 != null && numLJIIJ3.intValue() == 3) {
                        this.l = null;
                    }
                }
            }
        }
        List<ActionbarShowInfo> list2 = diffButtonConf.j;
        if (list2 != null) {
            List<ActionbarShowInfo> list3 = this.j;
            if (list3 == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list3)) == null) {
                arrayList = new ArrayList<>();
            }
            for (ActionbarShowInfo actionbarShowInfo3 : list2) {
                Integer numLJIIJ4 = actionbarShowInfo3.LJIIJ();
                if (numLJIIJ4 != null && numLJIIJ4.intValue() == 1) {
                    if (C1748690vUu.LIZ(actionbarShowInfo3.getId())) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS918S0100000_34(actionbarShowInfo3, 855));
                    }
                    arrayList.add(actionbarShowInfo3);
                } else {
                    Integer numLJIIJ5 = actionbarShowInfo3.LJIIJ();
                    if (numLJIIJ5 != null && numLJIIJ5.intValue() == 2) {
                        Iterator<T> it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((ActionbarShowInfo) next).getId(), actionbarShowInfo3.getId())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ActionbarShowInfo actionbarShowInfo4 = (ActionbarShowInfo) next;
                        if (actionbarShowInfo4 != null) {
                            actionbarShowInfo4.LIZ(actionbarShowInfo3);
                        }
                    } else {
                        Integer numLJIIJ6 = actionbarShowInfo3.LJIIJ();
                        if (numLJIIJ6 == null || numLJIIJ6.intValue() != 3 || CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS918S0100000_34(actionbarShowInfo3, 856))) {
                        }
                    }
                }
            }
            this.j = arrayList;
        }
    }
}

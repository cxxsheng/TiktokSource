package com.bytedance.ruler.model;

import X.C0HJB;
import X.C1F1H;
import X.C1F1J;
import X.C2283801EKp;
import X.C719202kd;
import X.C719402kf;
import X.C719502kg;
import X.C721202kx;
import X.C722602lB;
import X.InterfaceC718402kV;
import X.InterfaceC719102kc;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.command.Instruction;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.model.RuleModel;
import com.bytedance.ruler.strategy.utils.RuleParseUtil;
import com.bytedance.ruler.utils.AsyncExecutorKt;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RuleModel extends C719402kf implements Parcelable {
    public static final Parcelable.Creator<RuleModel> CREATOR = new Parcelable.Creator<RuleModel>() { // from class: X.02kk
        @Override // android.os.Parcelable.Creator
        public final RuleModel[] newArray(int i) {
            return new RuleModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RuleModel createFromParcel(Parcel parcel) {
            return new RuleModel(parcel);
        }
    };
    public List<? extends InterfaceC719102kc> e;
    public InterfaceC718402kV f;
    public List<RuleModel> g;
    public int h;
    public List<Instruction> i;
    public String j;
    public String k;
    public List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public int f8108m;
    public int n;
    public long o;

    public RuleModel() {
        this(null, null, null, null, 0, null, 8191);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        String key = getKey();
        if (key != null) {
            return key.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        String strLIZ = LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" cel = ");
            sb2.append(LIZ());
            sb.append(StringBuilderCache.release(sb2));
        }
        if (LIZIZ() != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" conf = ");
            sb3.append(String.valueOf(LIZIZ()));
            sb.append(StringBuilderCache.release(sb3));
        }
        String key = getKey();
        if (key != null && key.length() != 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" key = ");
            sb4.append(getKey());
            sb.append(StringBuilderCache.release(sb4));
        }
        List<RuleModel> list = this.g;
        if (list != null && !list.isEmpty()) {
            sb.append("\nchild = ");
            List<RuleModel> list2 = this.g;
            if (list2 != null) {
                for (Object obj : list2) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("  ");
                    sb5.append(obj);
                    sb.append(StringBuilderCache.release(sb5));
                }
            }
        }
        sb.append("type = " + this.h);
        if (this.h == 2) {
            sb.append("c_para = " + this.l);
            sb.append("c_type = " + this.f8108m);
            sb.append("c_limi = " + this.n);
            sb.append("c_ival = " + this.o);
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof RuleModel)) {
            return false;
        }
        if (this.h != 2) {
            RuleModel ruleModel = (RuleModel) obj;
            if (ruleModel.h != 2) {
                return Intrinsics.areEqual(getKey(), ruleModel.getKey());
            }
        }
        RuleModel ruleModel2 = (RuleModel) obj;
        if (!Intrinsics.areEqual(getKey(), ruleModel2.getKey()) || !Intrinsics.areEqual(this.j, ruleModel2.j)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Character] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Double] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.String] */
    public RuleModel(Parcel parcel) throws NumberFormatException {
        String string;
        String string2;
        String string3;
        String string4;
        ArrayList arrayList;
        ArrayList arrayList2;
        this(null, null, null, null, 0, null, 8191);
        ArrayList arrayList3 = null;
        ArrayList arrayList4 = null;
        if (parcel.readInt() == 0) {
            string = null;
        } else {
            string = parcel.readString();
        }
        LJI(string);
        LJ(C2283801EKp.LIZ(parcel));
        if (parcel.readInt() == 0) {
            string2 = null;
        } else {
            string2 = parcel.readString();
        }
        LIZLLL(string2);
        if (parcel.readInt() == 0) {
            string3 = null;
        } else {
            string3 = parcel.readString();
        }
        LJFF(string3);
        this.h = parcel.readInt();
        int i = parcel.readInt();
        if (i != 0) {
            arrayList4 = new ArrayList();
            for (int i2 = 0; i2 < i; i2++) {
                Gson gson = RuleParseUtil.LIZ;
                int i3 = parcel.readInt();
                Object value = parcel.readString();
                if (value == 0) {
                    Intrinsics.throwNpe();
                }
                Intrinsics.checkExpressionValueIsNotNull(value, "it.readString()!!");
                switch (C1F1H.LIZIZ[C1F1J.LIZ((i3 << 18) >> 28).ordinal()]) {
                    case 1:
                        value = Boolean.valueOf(Boolean.parseBoolean(value));
                        break;
                    case 2:
                        value = Integer.valueOf((String) value);
                        break;
                    case 3:
                        value = Long.valueOf((String) value);
                        break;
                    case 4:
                        value = Float.valueOf((String) value);
                        break;
                    case 5:
                        value = Double.valueOf((String) value);
                        break;
                    case 6:
                        value = Character.valueOf(value.charAt(0));
                        break;
                    case 7:
                        break;
                    default:
                        value = "null";
                        break;
                }
                Intrinsics.checkExpressionValueIsNotNull(value, "value");
                arrayList4.add(new Instruction(i3, value));
            }
        }
        this.i = arrayList4;
        if (parcel.readInt() == 0) {
            string4 = null;
        } else {
            string4 = parcel.readString();
        }
        this.j = string4;
        int i4 = parcel.readInt();
        if (i4 == 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (int i5 = 0; i5 < i4; i5++) {
                String string5 = parcel.readString();
                if (string5 == null) {
                    Intrinsics.throwNpe();
                }
                arrayList.add(string5);
            }
        }
        this.l = arrayList;
        this.f8108m = parcel.readInt();
        this.n = parcel.readInt();
        this.o = parcel.readLong();
        int i6 = parcel.readInt();
        if (i6 == 0) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            for (int i7 = 0; i7 < i6; i7++) {
                arrayList2.add(new RuleModel(parcel));
            }
        }
        this.g = arrayList2;
        RuleParseUtil.LIZJ.add(this);
        try {
            if (C721202kx.LJIILL) {
                List<Instruction> list = this.i;
                if (list == null || list.isEmpty()) {
                    String strLIZ = LIZ();
                    this.i = (List) ((ConcurrentHashMap) C719202kd.LIZ).get(strLIZ == null ? "" : strLIZ);
                }
                if (this.i != null && (!r0.isEmpty())) {
                    List<Instruction> list2 = this.i;
                    if (list2 != null) {
                        arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(C719502kg.LIZ((Instruction) it.next(), C721202kx.LIZIZ().LIZ));
                        }
                    }
                    this.e = arrayList3;
                } else {
                    List<? extends InterfaceC719102kc> listLJIIIZ = C721202kx.LJIIIZ(this);
                    this.e = listLJIIIZ;
                    if (listLJIIIZ != null) {
                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
                        Iterator<? extends InterfaceC719102kc> it2 = listLJIIIZ.iterator();
                        while (it2.hasNext()) {
                            arrayList5.add(it2.next().LIZIZ());
                        }
                        this.i = arrayList5;
                        String strLIZ2 = LIZ();
                        strLIZ2 = strLIZ2 == null ? "" : strLIZ2;
                        List<Instruction> list3 = this.i;
                        if (list3 == null) {
                            Intrinsics.throwNpe();
                        }
                        ((ConcurrentHashMap) C719202kd.LIZ).put(strLIZ2, list3);
                    }
                }
                if (this.i != null && (!r0.isEmpty())) {
                    String strLIZ3 = LIZ();
                    String str = strLIZ3 != null ? strLIZ3 : "";
                    List<Instruction> list4 = this.i;
                    if (list4 == null) {
                        Intrinsics.throwNpe();
                    }
                    ((ConcurrentHashMap) C719202kd.LIZ).put(str, list4);
                }
            } else {
                C722602lB c722602lB = C721202kx.LIZIZ;
                if (c722602lB != null && c722602lB.LJIIJ) {
                    if (Intrinsics.areEqual(AsyncExecutorKt.LIZIZ.get(), Boolean.TRUE)) {
                        AsyncExecutorKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.utils.RuleParseUtil$$special$$inlined$runInBackground$3
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                C721202kx.LJIIIIZZ(this.$this_apply$inlined);
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        TransmitHandler transmitHandler = C0HJB.LIZ;
                        C0HJB.LIZ(0L, new Function0<Unit>() { // from class: com.bytedance.ruler.strategy.utils.RuleParseUtil$$special$$inlined$runInBackground$4
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                C721202kx.LJIIIIZZ(this.$this_apply$inlined);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            }
            Result.m1866constructorimpl(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.str.ut.RuleParseUtil", "updateParcelRuleModel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int size;
        int size2;
        String strLIZJ = LIZJ();
        int i2 = !TextUtils.isEmpty(LIZJ()) ? 1 : 0;
        parcel.writeInt(i2);
        if (1 == i2) {
            if (strLIZJ == null) {
                Intrinsics.throwNpe();
            }
            parcel.writeString(strLIZJ);
        }
        C2283801EKp.LIZIZ(parcel, LIZIZ());
        String strLIZ = LIZ();
        int i3 = !TextUtils.isEmpty(LIZ()) ? 1 : 0;
        parcel.writeInt(i3);
        if (1 == i3) {
            if (strLIZ == null) {
                Intrinsics.throwNpe();
            }
            parcel.writeString(strLIZ);
        }
        String key = getKey();
        int i4 = !TextUtils.isEmpty(getKey()) ? 1 : 0;
        parcel.writeInt(i4);
        if (1 == i4) {
            if (key == null) {
                Intrinsics.throwNpe();
            }
            parcel.writeString(key);
        }
        parcel.writeInt(this.h);
        Gson gson = RuleParseUtil.LIZ;
        String strLIZ2 = LIZ();
        String str = "";
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        List<Instruction> list = (List) ((ConcurrentHashMap) C719202kd.LIZ).get(strLIZ2);
        this.i = list;
        if (list == null) {
            if (this.e == null) {
                this.e = C721202kx.LJIIIZ(this);
            }
            List<? extends InterfaceC719102kc> list2 = this.e;
            if (list2 != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((InterfaceC719102kc) it.next()).LIZIZ());
                }
                this.i = arrayList;
                String strLIZ3 = LIZ();
                if (strLIZ3 != null) {
                    str = strLIZ3;
                }
                List<Instruction> list3 = this.i;
                if (list3 == null) {
                    Intrinsics.throwNpe();
                }
                ((ConcurrentHashMap) C719202kd.LIZ).put(str, list3);
            }
        }
        List<Instruction> list4 = this.i;
        int size3 = 0;
        if (list4 != null) {
            size = list4.size();
        } else {
            size = 0;
        }
        parcel.writeInt(size);
        if (size > 0) {
            if (list4 == null) {
                Intrinsics.throwNpe();
            }
            for (Instruction instruction : list4) {
                parcel.writeInt(instruction.getI());
                parcel.writeString(instruction.getV().toString());
            }
        }
        String str2 = this.j;
        int i5 = !TextUtils.isEmpty(str2) ? 1 : 0;
        parcel.writeInt(i5);
        if (1 == i5) {
            if (str2 == null) {
                Intrinsics.throwNpe();
            }
            parcel.writeString(str2);
        }
        List<String> list5 = this.l;
        if (list5 != null) {
            size2 = list5.size();
        } else {
            size2 = 0;
        }
        parcel.writeInt(size2);
        if (size2 > 0) {
            if (list5 == null) {
                Intrinsics.throwNpe();
            }
            Iterator<T> it2 = list5.iterator();
            while (it2.hasNext()) {
                parcel.writeString((String) it2.next());
            }
        }
        parcel.writeInt(this.f8108m);
        parcel.writeInt(this.n);
        parcel.writeLong(this.o);
        List<RuleModel> list6 = this.g;
        if (list6 != null) {
            size3 = list6.size();
        }
        parcel.writeInt(size3);
        if (size3 > 0) {
            if (list6 == null) {
                Intrinsics.throwNpe();
            }
            Iterator<T> it3 = list6.iterator();
            while (it3.hasNext()) {
                ((RuleModel) it3.next()).writeToParcel(parcel, i);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RuleModel(String str, List list, JsonElement jsonElement, String str2, int i, List list2, int i2) {
        int i3;
        str = (i2 & 1) != 0 ? null : str;
        list = (i2 & 2) != 0 ? null : list;
        jsonElement = (i2 & 4) != 0 ? null : jsonElement;
        str2 = (i2 & 8) != 0 ? null : str2;
        i = (i2 & 32) != 0 ? 0 : i;
        list2 = (i2 & 64) != 0 ? null : list2;
        if ((i2 & 1024) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        super(str, jsonElement, str2, null);
        this.g = list;
        this.h = i;
        this.i = list2;
        this.j = null;
        this.k = null;
        this.l = null;
        this.f8108m = i3;
        this.n = 0;
        this.o = 0L;
    }
}

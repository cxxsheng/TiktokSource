package com.bytedance.oscar.module.p015case;

import X.C858440XfD;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.oscar.module.p015case.TargetViewInfo;
import com.bytedance.oscar.module.p015case.ViewInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TargetViewInfo implements Parcelable {
    public static final C858440XfD CREATOR = new Parcelable.Creator<TargetViewInfo>() { // from class: X.0XfD
        @Override // android.os.Parcelable.Creator
        public final TargetViewInfo[] newArray(int i) {
            return new TargetViewInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TargetViewInfo createFromParcel(Parcel parcel) {
            Parcelable parcelable = parcel.readParcelable(ViewInfo.class.getClassLoader());
            if (parcelable == null) {
                Intrinsics.throwNpe();
            }
            Intrinsics.checkExpressionValueIsNotNull(parcelable, "parcel.readParcelable<Vi…class.java.classLoader)!!");
            return new TargetViewInfo((ViewInfo) parcelable);
        }
    };
    public static final TargetViewInfo n = new TargetViewInfo(new ViewInfo("", "", null, CollectionsKt__CollectionsKt.emptyList()));
    public final ViewInfo a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final int i;
    public final String j;
    public final String k;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final int f8093m;

    public final Object[] LIZ() {
        return new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.e), this.f, this.g, Integer.valueOf(this.h), Integer.valueOf(this.i), this.j, this.k, this.l, Integer.valueOf(this.f8093m)};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TargetViewInfo) {
            return CheckNpe.checkEqual(((TargetViewInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TargetViewInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ TargetViewInfo(ViewInfo viewInfo) {
        this(viewInfo, 0, 0, 0, 0, "", "", -1, -1, "", "", "", -1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (parcel != null) {
            parcel.writeParcelable(this.a, i);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeString(this.f);
        }
    }

    public TargetViewInfo(ViewInfo viewInfo, int i, int i2, int i3, int i4, String str, String str2, int i5, int i6, String str3, String str4, String str5, int i7) {
        this.a = viewInfo;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = str;
        this.g = str2;
        this.h = i5;
        this.i = i6;
        this.j = str3;
        this.k = str4;
        this.l = str5;
        this.f8093m = i7;
    }
}

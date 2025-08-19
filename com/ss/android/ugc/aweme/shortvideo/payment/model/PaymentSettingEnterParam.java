package com.ss.android.ugc.aweme.shortvideo.payment.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.shortvideo.payment.model.PaymentSettingEnterParam;
import com.ss.ugc.aweme.creative.ChargeInfoAnchorInfoStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class PaymentSettingEnterParam implements Parcelable {
    public static final Parcelable.Creator<PaymentSettingEnterParam> CREATOR = new Parcelable.Creator<PaymentSettingEnterParam>() { // from class: X.03X0
        @Override // android.os.Parcelable.Creator
        public final PaymentSettingEnterParam[] newArray(int i) {
            return new PaymentSettingEnterParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PaymentSettingEnterParam createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            ArrayList arrayList;
            boolean z5;
            boolean z6;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            long j = parcel.readLong();
            String string4 = parcel.readString();
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            String string5 = parcel.readString();
            long j4 = parcel.readLong();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            String string8 = parcel.readString();
            int i5 = parcel.readInt();
            HashMap map = new HashMap(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                map.put(parcel.readString(), parcel.readString());
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            String string9 = parcel.readString();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            String string10 = parcel.readString();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(parcel.readParcelable(PaymentSettingEnterParam.class.getClassLoader()));
                }
            }
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            return new PaymentSettingEnterParam(z, string, string2, string3, j, string4, j2, j3, string5, j4, i, i2, string6, string7, i3, i4, string8, (HashMap<String, String>) map, z2, string9, z3, string10, z4, arrayList, z5, z6);
        }
    };
    public final boolean a;
    public final String b;
    public final String c;
    public final String d;
    public final long e;
    public final String f;
    public final long g;
    public final long h;
    public final String i;
    public final long j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final String f12491m;
    public final String n;
    public final int o;
    public final int p;
    public final String q;
    public final HashMap<String, String> r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final String f12492t;
    public final boolean u;
    public final String v;
    public final boolean w;
    public final List<? extends ChargeInfoAnchorInfoStruct> x;
    public final boolean y;
    public boolean z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PaymentSettingEnterParam)) {
            return false;
        }
        PaymentSettingEnterParam paymentSettingEnterParam = (PaymentSettingEnterParam) obj;
        return this.a == paymentSettingEnterParam.a && Intrinsics.areEqual(this.b, paymentSettingEnterParam.b) && Intrinsics.areEqual(this.c, paymentSettingEnterParam.c) && Intrinsics.areEqual(this.d, paymentSettingEnterParam.d) && this.e == paymentSettingEnterParam.e && Intrinsics.areEqual(this.f, paymentSettingEnterParam.f) && this.g == paymentSettingEnterParam.g && this.h == paymentSettingEnterParam.h && Intrinsics.areEqual(this.i, paymentSettingEnterParam.i) && this.j == paymentSettingEnterParam.j && this.k == paymentSettingEnterParam.k && this.l == paymentSettingEnterParam.l && Intrinsics.areEqual(this.f12491m, paymentSettingEnterParam.f12491m) && Intrinsics.areEqual(this.n, paymentSettingEnterParam.n) && this.o == paymentSettingEnterParam.o && this.p == paymentSettingEnterParam.p && Intrinsics.areEqual(this.q, paymentSettingEnterParam.q) && Intrinsics.areEqual(this.r, paymentSettingEnterParam.r) && this.s == paymentSettingEnterParam.s && Intrinsics.areEqual(this.f12492t, paymentSettingEnterParam.f12492t) && this.u == paymentSettingEnterParam.u && Intrinsics.areEqual(this.v, paymentSettingEnterParam.v) && this.w == paymentSettingEnterParam.w && Intrinsics.areEqual(this.x, paymentSettingEnterParam.x) && this.y == paymentSettingEnterParam.y && this.z == paymentSettingEnterParam.z;
    }

    public final int hashCode() {
        int iHashCode = (((this.a ? 1231 : 1237) * 31) + this.b.hashCode()) * 31;
        String str = this.c;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.d.hashCode()) * 31;
        long j = this.e;
        int iHashCode3 = (((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + this.f.hashCode()) * 31;
        long j2 = this.g;
        int i = (iHashCode3 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.h;
        int iHashCode4 = (((i + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.i.hashCode()) * 31;
        long j4 = this.j;
        int iHashCode5 = (((((((((((((((((((((((iHashCode4 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.k) * 31) + this.l) * 31) + this.f12491m.hashCode()) * 31) + this.n.hashCode()) * 31) + this.o) * 31) + this.p) * 31) + this.q.hashCode()) * 31) + this.r.hashCode()) * 31) + (this.s ? 1231 : 1237)) * 31) + this.f12492t.hashCode()) * 31) + (this.u ? 1231 : 1237)) * 31;
        String str2 = this.v;
        int iHashCode6 = (((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.w ? 1231 : 1237)) * 31;
        List<? extends ChargeInfoAnchorInfoStruct> list = this.x;
        return ((((iHashCode6 + (list != null ? list.hashCode() : 0)) * 31) + (this.y ? 1231 : 1237)) * 31) + (this.z ? 1231 : 1237);
    }

    public final String toString() {
        return "PaymentSettingEnterParam(isSubscribeContent=" + this.a + ", videoOriginTitle=" + this.b + ", videoOriginCoverPath=" + this.c + ", videoOriginPrice=" + this.d + ", finalPrice=" + this.e + ", videoOriginLimitTime=" + this.f + ", videoOriginLimitStartTime=" + this.g + ", videoOriginLimitEndTime=" + this.h + ", nleData=" + this.i + ", videoDuration=" + this.j + ", trialTimeType=" + this.k + ", currentPreviewTime=" + this.l + ", guideDialogGif=" + this.f12491m + ", privacySchema=" + this.n + ", hintBarLimit=" + this.o + ", guideDialogLimit=" + this.p + ", musicId=" + this.q + ", mobParams=" + this.r + ", firstEnter=" + this.s + ", isCoverChange=" + this.f12492t + ", fromReedit=" + this.u + ", reeditAwemeId=" + this.v + ", hasEdit=" + this.w + ", anchorInfos=" + this.x + ", isFreeForVip=" + this.y + ", hasFreeForVipRight=" + this.z + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a ? 1 : 0);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeLong(this.e);
        dest.writeString(this.f);
        dest.writeLong(this.g);
        dest.writeLong(this.h);
        dest.writeString(this.i);
        dest.writeLong(this.j);
        dest.writeInt(this.k);
        dest.writeInt(this.l);
        dest.writeString(this.f12491m);
        dest.writeString(this.n);
        dest.writeInt(this.o);
        dest.writeInt(this.p);
        dest.writeString(this.q);
        HashMap<String, String> map = this.r;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
        dest.writeInt(this.s ? 1 : 0);
        dest.writeString(this.f12492t);
        dest.writeInt(this.u ? 1 : 0);
        dest.writeString(this.v);
        dest.writeInt(this.w ? 1 : 0);
        List<? extends ChargeInfoAnchorInfoStruct> list = this.x;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<? extends ChargeInfoAnchorInfoStruct> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeInt(this.y ? 1 : 0);
        dest.writeInt(this.z ? 1 : 0);
    }

    public PaymentSettingEnterParam(boolean z, String videoOriginTitle, String str, String videoOriginPrice, long j, String videoOriginLimitTime, long j2, long j3, String nleData, long j4, int i, int i2, String guideDialogGif, String privacySchema, int i3, int i4, String musicId, HashMap<String, String> mobParams, boolean z2, String isCoverChange, boolean z3, String str2, boolean z4, List<? extends ChargeInfoAnchorInfoStruct> list, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(videoOriginTitle, "videoOriginTitle");
        Intrinsics.checkNotNullParameter(videoOriginPrice, "videoOriginPrice");
        Intrinsics.checkNotNullParameter(videoOriginLimitTime, "videoOriginLimitTime");
        Intrinsics.checkNotNullParameter(nleData, "nleData");
        Intrinsics.checkNotNullParameter(guideDialogGif, "guideDialogGif");
        Intrinsics.checkNotNullParameter(privacySchema, "privacySchema");
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(isCoverChange, "isCoverChange");
        this.a = z;
        this.b = videoOriginTitle;
        this.c = str;
        this.d = videoOriginPrice;
        this.e = j;
        this.f = videoOriginLimitTime;
        this.g = j2;
        this.h = j3;
        this.i = nleData;
        this.j = j4;
        this.k = i;
        this.l = i2;
        this.f12491m = guideDialogGif;
        this.n = privacySchema;
        this.o = i3;
        this.p = i4;
        this.q = musicId;
        this.r = mobParams;
        this.s = z2;
        this.f12492t = isCoverChange;
        this.u = z3;
        this.v = str2;
        this.w = z4;
        this.x = list;
        this.y = z5;
        this.z = z6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PaymentSettingEnterParam(boolean z, String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, long j4, int i, int i2, String str6, String str7, int i3, String str8, HashMap map, boolean z2, String str9, boolean z3, String str10, boolean z4, List list, boolean z5, boolean z6, int i4) {
        int i5;
        boolean z7 = z6;
        boolean z8 = z4;
        boolean z9 = z3;
        String str11 = str8;
        int i6 = i3;
        List list2 = list;
        boolean z10 = z2;
        boolean z11 = z5;
        String str12 = str7;
        String str13 = str6;
        String str14 = str9;
        long j5 = (i4 & 16) != 0 ? -1L : j;
        str13 = (i4 & 4096) != 0 ? "" : str13;
        str12 = (i4 & 8192) != 0 ? "https://lf3-cdn-tos.draftstatic.com/obj/ies-hotsoon-draft/platform_use/a65ace8d-80e2-4b02-ab67-c73ff7bf107e.html" : str12;
        i6 = (i4 & 16384) != 0 ? 3 : i6;
        if ((32768 & i4) != 0) {
            i5 = 1;
        } else {
            i5 = 0;
        }
        this(z, str, str2, str3, j5, str4, j2, j3, str5, j4, i, i2, str13, str12, i6, i5, (65536 & i4) != 0 ? "" : str11, (HashMap<String, String>) map, (262144 & i4) != 0 ? true : z10, (524288 & i4) != 0 ? "0" : str14, (1048576 & i4) != 0 ? false : z9, (2097152 & i4) == 0 ? str10 : "", (4194304 & i4) != 0 ? false : z8, (List<? extends ChargeInfoAnchorInfoStruct>) ((8388608 & i4) != 0 ? null : list2), (16777216 & i4) != 0 ? false : z11, (i4 & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) != 0 ? false : z7);
    }
}

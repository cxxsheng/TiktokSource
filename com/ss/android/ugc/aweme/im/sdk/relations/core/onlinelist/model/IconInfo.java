package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C240100pY;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes24.dex */
public final class IconInfo extends BaseInfo {
    public static final Parcelable.Creator<IconInfo> CREATOR = new C445510HSg(IconInfo.class);

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("sub_title")
    public String c;

    @SerializedName("avatar_url")
    public String d;

    @SerializedName("avatar_url_dark")
    public String e;

    @SerializedName("show_red_dot")
    public Boolean f;

    @SerializedName("schema")
    public String g;

    @SerializedName("show_days")
    public int h;

    @SerializedName("show_times")
    public int i;

    @SerializedName("click_times")
    public int j;

    @SerializedName("version")
    public int k;

    @SerializedName("long_press")
    public List<LongPressConfData> l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("type")
    public int f10809m;

    @SerializedName("guide_video")
    public String n;

    @SerializedName("min_version")
    public String o;

    @SerializedName("icon_url")
    public String p;

    @SerializedName("icon_url_dark")
    public String q;

    @SerializedName("avatar_size_type")
    public int r;

    @SerializedName("dot")
    public final DotInfo s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> f10810t;

    @SerializedName("extra_data")
    public ExtraStruct u;

    @SerializedName("background_url")
    public String v;

    @SerializedName("background_url_dark")
    public String w;

    @SerializedName("theme_id")
    public String x;

    @SerializedName("color_ring_info")
    public ColorRingInfo y;
    public transient boolean z;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int LIZJ() {
        return this.r;
    }

    public final String LIZLLL() {
        return this.d;
    }

    public final String LJ() {
        return this.e;
    }

    public final String LJFF() {
        return this.v;
    }

    public final String LJI() {
        return this.w;
    }

    public final int LJII() {
        return this.j;
    }

    public final ColorRingInfo LJIIIIZZ() {
        return this.y;
    }

    public final DotInfo LJIIIZ() {
        return this.s;
    }

    public final Map<String, String> LJIIJ() {
        return this.f10810t;
    }

    public final ExtraStruct LJIIJJI() {
        return this.u;
    }

    public final String LJIIL() {
        return this.x;
    }

    public final String LJIILIIL() {
        return this.n;
    }

    public final String LJIILJJIL() {
        return this.p;
    }

    public final String LJIILL() {
        return this.q;
    }

    public final List<LongPressConfData> LJIILLIIL() {
        return this.l;
    }

    public final String LJIIZILJ() {
        return this.o;
    }

    public final String LJIJ() {
        return this.g;
    }

    public final int LJIJI() {
        return this.i;
    }

    public final int LJIJJ() {
        return this.h;
    }

    public final Boolean LJIJJLI() {
        return this.f;
    }

    public final String LJIL() {
        return this.c;
    }

    public final String LJJ() {
        return this.b;
    }

    public final int LJJI() {
        return this.f10809m;
    }

    public final int LJJIFFI() {
        return this.k;
    }

    public IconInfo() {
        this.f10809m = TopWindowType.DEFAULT.getType();
        this.f10810t = new LinkedHashMap();
    }

    public final void LJJII(String str) {
        this.d = str;
    }

    public final void LJJIII(String str) {
        this.e = str;
    }

    public final void LJJIIJ(String str) {
        this.v = str;
    }

    public final void LJJIIJZLJL(String str) {
        this.w = str;
    }

    public final void LJJIIZ(int i) {
        this.j = i;
    }

    public final void LJJIIZI(Map<String, String> map) {
        this.f10810t = map;
    }

    public final void LJJIJ(ExtraStruct extraStruct) {
        this.u = extraStruct;
    }

    public final void LJJIJIIJI(String str) {
        this.x = str;
    }

    public final void LJJIJIIJIL(List<LongPressConfData> list) {
        this.l = list;
    }

    public final void LJJIJIL(String str) {
        this.o = str;
    }

    public final void LJJIJL(String str) {
        this.g = str;
    }

    public final void LJJIJLIJ(int i) {
        this.h = i;
    }

    public final void LJJIL(Boolean bool) {
        this.f = bool;
    }

    public final void LJJIZ(String str) {
        this.c = str;
    }

    public final void LJJJ(String str) {
        this.b = str;
    }

    public final void LJJJI(int i) {
        this.f10809m = i;
    }

    public final void LJJJIL(int i) {
        this.k = i;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZIZ(Object obj) {
        if (obj instanceof IconInfo) {
            IconInfo iconInfo = (IconInfo) obj;
            if (iconInfo.f10809m == this.f10809m && iconInfo.k == this.k) {
                return true;
            }
            return false;
        }
        return false;
    }

    public IconInfo(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        super(parcel);
        this.f10809m = TopWindowType.DEFAULT.getType();
        this.f10810t = new LinkedHashMap();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.f = boolValueOf;
        this.g = parcel.readString();
        this.h = parcel.readInt();
        this.i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
        this.l = parcel.createTypedArrayList(LongPressConfData.CREATOR);
        this.f10809m = parcel.readInt();
        this.n = parcel.readString();
        this.o = parcel.readString();
        this.p = parcel.readString();
        this.q = parcel.readString();
        this.r = parcel.readInt();
        this.s = (DotInfo) parcel.readParcelable(DotInfo.class.getClassLoader());
        this.f10810t = parcel.readHashMap(IconInfo.class.getClassLoader());
        this.u = (ExtraStruct) parcel.readParcelable(ExtraStruct.class.getClassLoader());
        this.v = parcel.readString();
        this.w = parcel.readString();
        this.x = parcel.readString();
        this.y = (ColorRingInfo) parcel.readParcelable(ColorRingInfo.class.getClassLoader());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo
    public final boolean LIZ(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (C240100pY.LIZ) {
            if (obj instanceof IconInfo) {
                IconInfo iconInfo = (IconInfo) obj;
                if (iconInfo.f10809m == this.f10809m && iconInfo.k == this.k && (str5 = iconInfo.b) != null && str5.equals(this.b) && (str6 = iconInfo.d) != null && str6.equals(this.d) && StringsKt__StringsJVMKt.equals$default(iconInfo.v, this.v, false, 2, null) && StringsKt__StringsJVMKt.equals$default(iconInfo.w, this.w, false, 2, null) && StringsKt__StringsJVMKt.equals$default(iconInfo.a, this.a, false, 2, null)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        if (obj instanceof IconInfo) {
            IconInfo iconInfo2 = (IconInfo) obj;
            int i = iconInfo2.f10809m;
            int i2 = this.f10809m;
            if (i == i2 && iconInfo2.k == i2 && (str = iconInfo2.b) != null && str.equals(this.b) && (str2 = iconInfo2.d) != null && str2.equals(this.d) && (str3 = iconInfo2.v) != null && str3.equals(this.v) && (str4 = iconInfo2.w) != null && str4.equals(this.w)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        if (this.f == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.f.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.g);
        parcel.writeInt(this.h);
        parcel.writeInt(this.i);
        parcel.writeInt(this.j);
        parcel.writeInt(this.k);
        parcel.writeTypedList(this.l);
        parcel.writeInt(this.f10809m);
        parcel.writeString(this.n);
        parcel.writeString(this.o);
        parcel.writeString(this.p);
        parcel.writeString(this.q);
        parcel.writeInt(this.r);
        parcel.writeParcelable(this.s, i);
        parcel.writeMap(this.f10810t);
        parcel.writeParcelable(this.u, i);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeString(this.x);
        parcel.writeParcelable(this.y, i);
    }
}

package com.bytedance.im.core.exp;

import X.C20463414vV;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class OptConfig implements Parcelable {
    public static final Parcelable.Creator<OptConfig> CREATOR = new C445510HSg(OptConfig.class);

    @SerializedName("enable")
    public boolean a;

    @SerializedName("init_split_enable")
    public boolean b;

    @SerializedName("enable_process_check")
    public boolean c;

    @SerializedName("base_task_sequence")
    public JsonObject d;

    @SerializedName("portrait_config")
    public PortraitStrategyConfig e;

    @SerializedName("user_strategy_config")
    public Map<Integer, StrategyConfig> f;

    @SerializedName("template_enable")
    public boolean g;

    @SerializedName("im_sdk_login_sync_execute")
    public boolean h;

    @SerializedName("delay_pre_async")
    public boolean i;

    @SerializedName("second_opt")
    public boolean j;

    @SerializedName("enable_alog")
    public boolean k;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.d, i);
        parcel.writeParcelable(this.e, i);
        parcel.writeMap(this.f);
        parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
    }

    public final JsonObject LIZ() {
        return this.d;
    }

    public final boolean LIZIZ() {
        return this.a;
    }

    public final boolean LIZJ() {
        return this.k;
    }

    public final boolean LIZLLL() {
        return this.i;
    }

    public final boolean LJ() {
        return this.h;
    }

    public final boolean LJFF() {
        return this.c;
    }

    public final boolean LJI() {
        return this.b;
    }

    public final PortraitStrategyConfig LJII() {
        return this.e;
    }

    public final boolean LJIIIIZZ() {
        return this.j;
    }

    public final boolean LJIIIZ() {
        return this.g;
    }

    public final Map<Integer, StrategyConfig> LJIIJ() {
        return this.f;
    }

    public OptConfig() {
        this.e = C20463414vV.LIZIZ;
    }

    public final void LJIIJJI(JsonObject jsonObject) {
        this.d = jsonObject;
    }

    public final void LJIIL(boolean z) {
        this.a = z;
    }

    public final void LJIILIIL(boolean z) {
        this.k = z;
    }

    public final void LJIILJJIL(boolean z) {
        this.i = z;
    }

    public final void LJIILL(boolean z) {
        this.h = z;
    }

    public final void LJIILLIIL(boolean z) {
        this.c = z;
    }

    public final void LJIIZILJ(boolean z) {
        this.b = z;
    }

    public final void LJIJI(boolean z) {
        this.j = z;
    }

    public final void LJIJJ(boolean z) {
        this.g = z;
    }

    public final void LJIJJLI(Map<Integer, StrategyConfig> map) {
        this.f = map;
    }

    public final void LJIJ(PortraitStrategyConfig portraitStrategyConfig) {
        Intrinsics.checkNotNullParameter(portraitStrategyConfig, "<set-?>");
        this.e = portraitStrategyConfig;
    }

    public OptConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        this.e = C20463414vV.LIZIZ;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.b = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.c = z3;
        this.d = (JsonObject) parcel.readParcelable(JsonObject.class.getClassLoader());
        this.e = (PortraitStrategyConfig) parcel.readParcelable(PortraitStrategyConfig.class.getClassLoader());
        this.f = parcel.readHashMap(OptConfig.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.g = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.h = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.i = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.j = z7;
        this.k = parcel.readByte() != 0;
    }
}

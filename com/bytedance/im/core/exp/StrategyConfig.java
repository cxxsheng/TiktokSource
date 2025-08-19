package com.bytedance.im.core.exp;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public final class StrategyConfig implements Parcelable {
    public static final Parcelable.Creator<StrategyConfig> CREATOR = new C445510HSg(StrategyConfig.class);

    @SerializedName("strategy")
    public int a;

    @SerializedName("preload_delay")
    public int b;

    @SerializedName("recent_link_opt_delay")
    public int c;

    @SerializedName("work_thread_count")
    public int d;

    @SerializedName("task_config_disable_list")
    public List<Integer> e;

    @SerializedName("task_config_enable_list")
    public List<Integer> f;

    @SerializedName("task_type_change_enable")
    public int g;

    @SerializedName("task_type_info_white_map")
    public Map<Integer, Integer> h;

    @SerializedName("task_type_info_black_map")
    public Map<Integer, Integer> i;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeList(this.e);
        parcel.writeList(this.f);
        parcel.writeInt(this.g);
        parcel.writeMap(this.h);
        parcel.writeMap(this.i);
    }

    public final int LIZ() {
        return this.b;
    }

    public final int LIZIZ() {
        return this.c;
    }

    public final int LIZJ() {
        return this.a;
    }

    public final List<Integer> LIZLLL() {
        return this.e;
    }

    public final List<Integer> LJ() {
        return this.f;
    }

    public final int LJFF() {
        return this.g;
    }

    public final Map<Integer, Integer> LJI() {
        return this.i;
    }

    public final Map<Integer, Integer> LJII() {
        return this.h;
    }

    public final int LJIIIIZZ() {
        return this.d;
    }

    public StrategyConfig() {
        this.b = 100020030;
        this.c = 100020;
        this.d = 1;
    }

    public final void LJIIIZ(int i) {
        this.b = i;
    }

    public final void LJIIJ(int i) {
        this.c = i;
    }

    public final void LJIIJJI(int i) {
        this.a = i;
    }

    public final void LJIIL(List<Integer> list) {
        this.e = list;
    }

    public final void LJIILIIL(List<Integer> list) {
        this.f = list;
    }

    public final void LJIILJJIL(int i) {
        this.g = i;
    }

    public final void LJIILL(Map<Integer, Integer> map) {
        this.i = map;
    }

    public final void LJIILLIIL(Map<Integer, Integer> map) {
        this.h = map;
    }

    public final void LJIIZILJ(int i) {
        this.d = i;
    }

    public StrategyConfig(Parcel parcel) {
        this.b = 100020030;
        this.c = 100020;
        this.d = 1;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.e = parcel.readArrayList(StrategyConfig.class.getClassLoader());
        this.f = parcel.readArrayList(StrategyConfig.class.getClassLoader());
        this.g = parcel.readInt();
        this.h = parcel.readHashMap(StrategyConfig.class.getClassLoader());
        this.i = parcel.readHashMap(StrategyConfig.class.getClassLoader());
    }
}

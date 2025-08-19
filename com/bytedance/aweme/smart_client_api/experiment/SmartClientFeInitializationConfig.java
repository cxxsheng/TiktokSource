package com.bytedance.aweme.smart_client_api.experiment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

@ABKey("smart_client_fe_initialization_config")
/* loaded from: classes21.dex */
public final class SmartClientFeInitializationConfig {
    public static final SmartClientFeInitializationConfig LIZ = new SmartClientFeInitializationConfig();

    @Group(isDefault = true, value = "默认10s，BOOT_FINISH")
    public static final TimeAndPriority LIZIZ = new TimeAndPriority();

    public static final class TimeAndPriority implements Parcelable {
        public static final Parcelable.Creator<TimeAndPriority> CREATOR = new C445510HSg(TimeAndPriority.class);

        @SerializedName("enable")
        public final boolean a;

        @SerializedName("delay_time")
        public final int b;

        @SerializedName("task_priority")
        public final int c;

        @SerializedName("setup_mode")
        public final int d;

        @SerializedName("enable_report")
        public final boolean e;

        @SerializedName("only_boot_finish_load")
        public final boolean f;

        @SerializedName("pre_init_module")
        public final List<String> g;

        @SerializedName("pre_load_pack")
        public final List<String> h;

        @SerializedName("pre_load_pack_delay")
        public final int i;

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.writeByte(this.a ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
            parcel.writeStringList(this.g);
            parcel.writeStringList(this.h);
            parcel.writeInt(this.i);
        }

        public final int LIZ() {
            return this.b;
        }

        public final boolean LIZIZ() {
            return this.a;
        }

        public final boolean LIZJ() {
            return this.e;
        }

        public final boolean LIZLLL() {
            return this.f;
        }

        public final List<String> LJ() {
            return this.g;
        }

        public final List<String> LJFF() {
            return this.h;
        }

        public final int LJI() {
            return this.i;
        }

        public final int LJII() {
            return this.d;
        }

        public TimeAndPriority() {
            this.c = 2;
            this.d = 1;
            this.g = CollectionsKt__CollectionsJVMKt.listOf("cep");
            this.i = -1;
        }

        public TimeAndPriority(Parcel parcel) {
            boolean z;
            boolean z2;
            this.c = 2;
            this.d = 1;
            this.g = CollectionsKt__CollectionsJVMKt.listOf("cep");
            this.i = -1;
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.a = z;
            this.b = parcel.readInt();
            this.c = parcel.readInt();
            this.d = parcel.readInt();
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.e = z2;
            this.f = parcel.readByte() != 0;
            this.g = parcel.createStringArrayList();
            this.h = parcel.createStringArrayList();
            this.i = parcel.readInt();
        }
    }
}

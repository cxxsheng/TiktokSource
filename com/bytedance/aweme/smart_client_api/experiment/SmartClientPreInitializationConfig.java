package com.bytedance.aweme.smart_client_api.experiment;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ABKey("smart_client_pre_initialization_config")
/* loaded from: classes21.dex */
public final class SmartClientPreInitializationConfig {
    public static final SmartClientPreInitializationConfig LIZ = new SmartClientPreInitializationConfig();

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

        @SerializedName("lite_init_module")
        public final List<String> g;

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

        public final List<String> LIZLLL() {
            return this.g;
        }

        public final boolean LJ() {
            return this.f;
        }

        public final int LJFF() {
            return this.d;
        }

        public TimeAndPriority() {
            this.b = 10;
            this.c = 3;
            this.d = 3;
            this.f = true;
        }

        public TimeAndPriority(Parcel parcel) {
            boolean z;
            boolean z2;
            this.b = 10;
            this.c = 3;
            this.d = 3;
            this.f = true;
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
        }
    }
}

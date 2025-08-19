package com.ss.android.ugc.aweme.im.sdk.chat.strategy;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelStruct;
import com.ss.android.ugc.aweme.im.sdk.resource.StraExitConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ServiceComponentSingleConf implements Parcelable {
    public static final Parcelable.Creator<ServiceComponentSingleConf> CREATOR = new C445510HSg(ServiceComponentSingleConf.class);

    @SerializedName("priority")
    public Float a;

    @SerializedName("component_id")
    public String b;

    @SerializedName("component_type")
    public Integer c;

    @SerializedName("component_group")
    public String d;

    @SerializedName("operation")
    public Integer e;

    @SerializedName(Scene.SCENE_SERVICE)
    public String f;

    @SerializedName("exit_configs")
    public List<StraExitConfig> g;

    @SerializedName("menu_item")
    public MenuItemOtherStruct h;

    @SerializedName("plus_panel_item")
    public PlusPanelStruct i;

    @SerializedName("ignore_priority_on_diff")
    public Boolean j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.a == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.a.floatValue());
        }
        parcel.writeString(this.b);
        if (this.c == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.c.intValue());
        }
        parcel.writeString(this.d);
        if (this.e == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.e.intValue());
        }
        parcel.writeString(this.f);
        parcel.writeTypedList(this.g);
        parcel.writeParcelable(this.h, i);
        parcel.writeParcelable(this.i, i);
        if (this.j == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.j.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public ServiceComponentSingleConf() {
    }

    public final String LIZJ() {
        return this.d;
    }

    public final String LIZLLL() {
        return this.b;
    }

    public final Integer LJ() {
        return this.c;
    }

    public final MenuItemOtherStruct LJFF() {
        return this.h;
    }

    public final Integer LJI() {
        return this.e;
    }

    public final PlusPanelStruct LJII() {
        return this.i;
    }

    public final Float LJIIIIZZ() {
        return this.a;
    }

    public final String LJIIIZ() {
        return this.f;
    }

    public final ServiceComponentSingleConf LIZIZ() {
        ServiceComponentSingleConf serviceComponentSingleConf = (ServiceComponentSingleConf) GsonUtil.LJ(ServiceComponentSingleConf.class, GsonUtil.LJIIJJI(this));
        if (serviceComponentSingleConf == null) {
            return this;
        }
        return serviceComponentSingleConf;
    }

    public final void LJIIJ(MenuItemOtherStruct menuItemOtherStruct) {
        this.h = menuItemOtherStruct;
    }

    public final void LJIIJJI(PlusPanelStruct plusPanelStruct) {
        this.i = plusPanelStruct;
    }

    public final void LIZ(ServiceComponentSingleConf diffButtonConf) {
        Float f;
        Intrinsics.checkNotNullParameter(diffButtonConf, "diffButtonConf");
        if (!Intrinsics.areEqual(diffButtonConf.j, Boolean.TRUE) && (f = diffButtonConf.a) != null) {
            this.a = Float.valueOf(f.floatValue());
        }
        String str = diffButtonConf.b;
        if (str != null) {
            this.b = str;
        }
        Integer num = diffButtonConf.c;
        if (num != null) {
            this.c = Integer.valueOf(num.intValue());
        }
        String str2 = diffButtonConf.d;
        if (str2 != null) {
            this.d = str2;
        }
        Integer num2 = diffButtonConf.e;
        if (num2 != null) {
            this.e = Integer.valueOf(num2.intValue());
        }
        String str3 = diffButtonConf.f;
        if (str3 != null) {
            this.f = str3;
        }
        List<StraExitConfig> list = diffButtonConf.g;
        if (list != null) {
            this.g = list;
        }
        MenuItemOtherStruct menuItemOtherStruct = diffButtonConf.h;
        if (menuItemOtherStruct != null) {
            this.h = menuItemOtherStruct;
        }
        PlusPanelStruct plusPanelStruct = diffButtonConf.i;
        if (plusPanelStruct != null) {
            this.i = plusPanelStruct;
        }
    }

    public ServiceComponentSingleConf(Parcel parcel) {
        boolean z;
        if (parcel.readByte() == 0) {
            this.a = null;
        } else {
            this.a = Float.valueOf(parcel.readFloat());
        }
        this.b = parcel.readString();
        if (parcel.readByte() == 0) {
            this.c = null;
        } else {
            this.c = Integer.valueOf(parcel.readInt());
        }
        this.d = parcel.readString();
        if (parcel.readByte() == 0) {
            this.e = null;
        } else {
            this.e = Integer.valueOf(parcel.readInt());
        }
        this.f = parcel.readString();
        this.g = parcel.createTypedArrayList(StraExitConfig.CREATOR);
        this.h = (MenuItemOtherStruct) parcel.readParcelable(MenuItemOtherStruct.class.getClassLoader());
        this.i = (PlusPanelStruct) parcel.readParcelable(PlusPanelStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.j = null;
            return;
        }
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.j = Boolean.valueOf(z);
    }
}

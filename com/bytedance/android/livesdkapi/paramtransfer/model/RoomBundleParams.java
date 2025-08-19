package com.bytedance.android.livesdkapi.paramtransfer.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.livesdkapi.depend.model.live.MetricTrackerData;
import com.bytedance.android.livesdkapi.enterparam.CommonEnterParamsData;
import com.bytedance.android.livesdkapi.paramtransfer.model.RoomBundleParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class RoomBundleParams implements Parcelable {
    public static final Parcelable.Creator<RoomBundleParams> CREATOR = new Parcelable.Creator<RoomBundleParams>() { // from class: X.0AlI
        @Override // android.os.Parcelable.Creator
        public final RoomBundleParams[] newArray(int i) {
            return new RoomBundleParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RoomBundleParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new RoomBundleParams();
        }
    };
    public CommonEnterParamsData a;
    public final HashMap<String, String> b = new HashMap<>();
    public final HashMap<String, String> c = new HashMap<>();
    public final HashMap<String, String> d = new HashMap<>();
    public List<MetricTrackerData> e = new ArrayList();
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";
    public String j = "";
    public final HashMap<String, String> k = new HashMap<>();
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f6987m = "";
    public String n = "";
    public String o = "";
    public String p = "";
    public String q = "";
    public String r = "";
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f6988t = "";
    public String u = "";

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getAdClick() {
        return this.n;
    }

    public final String getAdCommon() {
        return this.f6987m;
    }

    public final String getAdFirstShow() {
        return this.o;
    }

    public final CommonEnterParamsData getCommonEnterParams() {
        return this.a;
    }

    public final String getCommunityClick() {
        return this.j;
    }

    public final String getCommunityCommon() {
        return this.i;
    }

    public final String getCommunityFirstShow() {
        return this.l;
    }

    public final String getEcomClick() {
        return this.g;
    }

    public final String getEcomCommon() {
        return this.f;
    }

    public final String getEcomFirstShow() {
        return this.h;
    }

    public final HashMap<String, String> getEnterClick() {
        return this.d;
    }

    public final HashMap<String, String> getEnterCommon() {
        return this.c;
    }

    public final HashMap<String, String> getEventFirstShow() {
        return this.b;
    }

    public final String getLifeClick() {
        return this.q;
    }

    public final String getLifeCommon() {
        return this.p;
    }

    public final String getLifeFirstShow() {
        return this.r;
    }
}

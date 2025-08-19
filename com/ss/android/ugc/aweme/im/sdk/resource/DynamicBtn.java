package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DynamicBtn implements Parcelable {
    public static final Parcelable.Creator<DynamicBtn> CREATOR = new C445510HSg(DynamicBtn.class);

    @SerializedName("data_type")
    public List<Integer> a;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.a);
        parcel.writeMap(this.b);
    }

    public DynamicBtn() {
    }

    public final Map<String, String> LIZIZ() {
        return this.b;
    }

    public DynamicBtn(Parcel parcel) {
        this.a = parcel.readArrayList(DynamicBtn.class.getClassLoader());
        this.b = parcel.readHashMap(DynamicBtn.class.getClassLoader());
    }

    public final void LIZ(DynamicBtn diffDynamicBtn) {
        Intrinsics.checkNotNullParameter(diffDynamicBtn, "diffDynamicBtn");
        List<Integer> list = diffDynamicBtn.a;
        if (list != null) {
            this.a = list;
        }
        Map<String, String> map = diffDynamicBtn.b;
        if (map != null) {
            this.b = map;
        }
    }
}

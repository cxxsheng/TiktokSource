package com.ss.android.ugc.aweme.im.sdk.resource;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ActionbarResourceConfigs implements Parcelable {
    public static final Parcelable.Creator<ActionbarResourceConfigs> CREATOR = new C445510HSg(ActionbarResourceConfigs.class);

    @SerializedName("resource_configs")
    public Map<String, String> a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.a);
    }

    public ActionbarResourceConfigs() {
    }

    public final Map<String, String> LIZ() {
        return this.a;
    }

    public ActionbarResourceConfigs(Parcel parcel) {
        this.a = parcel.readHashMap(ActionbarResourceConfigs.class.getClassLoader());
    }
}

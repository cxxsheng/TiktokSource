package com.ss.android.ugc.aweme.services.composer.feature.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class FeatureCameraTabMode implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeatureCameraTabMode> CREATOR = new Creator();

    @SerializedName("is_fake_mode")
    public boolean isFakeMode;

    @SerializedName("landing_sub_mode_id")
    public String landingSubModeId;

    @SerializedName("mode_id")
    public String modeId;

    @SerializedName("name")
    public String name;

    @SerializedName("sub_modes")
    public List<FeatureCameraTabMode> subModeList;

    public static final class Creator implements Parcelable.Creator<FeatureCameraTabMode> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraTabMode createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(FeatureCameraTabMode.class.getClassLoader()));
            }
            return new FeatureCameraTabMode(string, string2, string3, arrayList, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraTabMode[] newArray(int i) {
            return new FeatureCameraTabMode[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.modeId);
        dest.writeString(this.name);
        dest.writeString(this.landingSubModeId);
        List<FeatureCameraTabMode> list = this.subModeList;
        dest.writeInt(list.size());
        Iterator<FeatureCameraTabMode> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeInt(this.isFakeMode ? 1 : 0);
    }

    public final String getLandingSubModeId() {
        return this.landingSubModeId;
    }

    public final String getModeId() {
        return this.modeId;
    }

    public final String getName() {
        return this.name;
    }

    public final List<FeatureCameraTabMode> getSubModeList() {
        return this.subModeList;
    }

    public final boolean isFakeMode() {
        return this.isFakeMode;
    }

    public FeatureCameraTabMode() {
        this(null, null, null, new ArrayList(), false);
    }

    public final void setFakeMode(boolean z) {
        this.isFakeMode = z;
    }

    public final void setLandingSubModeId(String str) {
        this.landingSubModeId = str;
    }

    public final void setModeId(String str) {
        this.modeId = str;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setSubModeList(List<FeatureCameraTabMode> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.subModeList = list;
    }

    public FeatureCameraTabMode(String str, String str2, String str3, List<FeatureCameraTabMode> subModeList, boolean z) {
        Intrinsics.checkNotNullParameter(subModeList, "subModeList");
        this.modeId = str;
        this.name = str2;
        this.landingSubModeId = str3;
        this.subModeList = subModeList;
        this.isFakeMode = z;
    }
}

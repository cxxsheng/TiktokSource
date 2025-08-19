package com.ss.ugc.aweme.creation.settings;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import com.ss.ugc.aweme.creation.settings.FeatureCameraCustomStorage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class FeatureCameraCustomStorage implements Parcelable, Serializable {
    public static final Parcelable.Creator<FeatureCameraCustomStorage> CREATOR = new Parcelable.Creator<FeatureCameraCustomStorage>() { // from class: X.0zym
        @Override // android.os.Parcelable.Creator
        public final FeatureCameraCustomStorage[] newArray(int i) {
            return new FeatureCameraCustomStorage[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FeatureCameraCustomStorage createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(CameraSettingsKey.valueOf(parcel.readString()));
                }
            }
            return new FeatureCameraCustomStorage(string, arrayList);
        }
    };

    @SerializedName("items")
    public List<? extends CameraSettingsKey> items;

    @SerializedName("repo_name")
    public String repoName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.repoName);
        List<? extends CameraSettingsKey> list = this.items;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<? extends CameraSettingsKey> it = list.iterator();
        while (it.hasNext()) {
            dest.writeString(it.next().name());
        }
    }

    public final List<CameraSettingsKey> getItems() {
        return this.items;
    }

    public final String getRepoName() {
        return this.repoName;
    }

    public FeatureCameraCustomStorage() {
        this(null, null);
    }

    public final void setItems(List<? extends CameraSettingsKey> list) {
        this.items = list;
    }

    public final void setRepoName(String str) {
        this.repoName = str;
    }

    public FeatureCameraCustomStorage(String str, List<? extends CameraSettingsKey> list) {
        this.repoName = str;
        this.items = list;
    }
}

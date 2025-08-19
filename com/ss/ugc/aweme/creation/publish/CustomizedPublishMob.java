package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.CustomizedPublishMob;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class CustomizedPublishMob implements Parcelable, Serializable {
    public static final Parcelable.Creator<CustomizedPublishMob> CREATOR = new Parcelable.Creator<CustomizedPublishMob>() { // from class: X.0Amp
        @Override // android.os.Parcelable.Creator
        public final CustomizedPublishMob[] newArray(int i) {
            return new CustomizedPublishMob[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CustomizedPublishMob createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new CustomizedPublishMob(string, linkedHashMap);
        }
    };

    @SerializedName("additional_mob_params")
    public Map<String, String> additionalMobParams;

    @SerializedName("custom_event_name")
    public String customEventName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.customEventName);
        Map<String, String> map = this.additionalMobParams;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public final Map<String, String> getAdditionalMobParams() {
        return this.additionalMobParams;
    }

    public final String getCustomEventName() {
        return this.customEventName;
    }

    public CustomizedPublishMob() {
        this(null, new LinkedHashMap());
    }

    public final void setCustomEventName(String str) {
        this.customEventName = str;
    }

    public final void setAdditionalMobParams(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.additionalMobParams = map;
    }

    public CustomizedPublishMob(String str, Map<String, String> additionalMobParams) {
        Intrinsics.checkNotNullParameter(additionalMobParams, "additionalMobParams");
        this.customEventName = str;
        this.additionalMobParams = additionalMobParams;
    }
}

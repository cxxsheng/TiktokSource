package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.IMInfo;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class IMInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<IMInfo> CREATOR = new Parcelable.Creator<IMInfo>() { // from class: X.03UW
        @Override // android.os.Parcelable.Creator
        public final IMInfo[] newArray(int i) {
            return new IMInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final IMInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i);
            for (int i2 = 0; i2 != i; i2++) {
                linkedHashMap.put(parcel.readString(), parcel.readString());
            }
            return new IMInfo(linkedHashMap);
        }
    };

    @SerializedName("send_message_extra")
    public Map<String, String> sendMessageExtra;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Map<String, String> map = this.sendMessageExtra;
        dest.writeInt(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeString(entry.getValue());
        }
    }

    public final Map<String, String> getSendMessageExtra() {
        return this.sendMessageExtra;
    }

    public IMInfo() {
        this(new LinkedHashMap());
    }

    public final void setSendMessageExtra(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.sendMessageExtra = map;
    }

    public IMInfo(Map<String, String> sendMessageExtra) {
        Intrinsics.checkNotNullParameter(sendMessageExtra, "sendMessageExtra");
        this.sendMessageExtra = sendMessageExtra;
    }
}

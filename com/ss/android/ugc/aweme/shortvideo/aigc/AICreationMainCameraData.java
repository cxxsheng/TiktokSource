package com.ss.android.ugc.aweme.shortvideo.aigc;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.aigc.AICreationMainCameraData;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AICreationMainCameraData implements Parcelable, Serializable {
    public static final Parcelable.Creator<AICreationMainCameraData> CREATOR = new Parcelable.Creator<AICreationMainCameraData>() { // from class: X.0ArO
        @Override // android.os.Parcelable.Creator
        public final AICreationMainCameraData[] newArray(int i) {
            return new AICreationMainCameraData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AICreationMainCameraData createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashMap.put(parcel.readString(), Integer.valueOf(parcel.readInt()));
                }
            }
            return new AICreationMainCameraData(linkedHashMap);
        }
    };
    public Map<String, Integer> uploadedMaterialPathList;

    public final AICreationMainCameraData copy(Map<String, Integer> map) {
        return new AICreationMainCameraData(map);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AICreationMainCameraData) && Intrinsics.areEqual(this.uploadedMaterialPathList, ((AICreationMainCameraData) obj).uploadedMaterialPathList);
    }

    public int hashCode() {
        Map<String, Integer> map = this.uploadedMaterialPathList;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationMainCameraData(uploadedMaterialPathList=");
        sb.append(this.uploadedMaterialPathList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Map<String, Integer> map = this.uploadedMaterialPathList;
        if (map == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(map.size());
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            dest.writeString(entry.getKey());
            dest.writeInt(entry.getValue().intValue());
        }
    }

    public final Map<String, Integer> getUploadedMaterialPathList() {
        return this.uploadedMaterialPathList;
    }

    public AICreationMainCameraData() {
        this(null);
    }

    public final void setUploadedMaterialPathList(Map<String, Integer> map) {
        this.uploadedMaterialPathList = map;
    }

    public AICreationMainCameraData(Map<String, Integer> map) {
        this.uploadedMaterialPathList = map;
    }
}

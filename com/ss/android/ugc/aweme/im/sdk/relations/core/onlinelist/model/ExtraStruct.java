package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.aweme.im.platform.host.model.memories.IMMemoriesThemeVideoServerInfo;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes24.dex */
public final class ExtraStruct implements Parcelable {
    public static final Parcelable.Creator<ExtraStruct> CREATOR = new C445510HSg(ExtraStruct.class);

    @SerializedName("past_memories")
    public ArrayList<MemoriesSkylight> memoriesSkylights;

    @SerializedName("topic_list")
    public List<IMMemoriesThemeVideoServerInfo> themeVideoInfo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.memoriesSkylights);
        parcel.writeTypedList(this.themeVideoInfo);
    }

    public ExtraStruct() {
    }

    public final ArrayList<MemoriesSkylight> getMemoriesSkylights() {
        return this.memoriesSkylights;
    }

    public final List<IMMemoriesThemeVideoServerInfo> getThemeVideoInfo() {
        return this.themeVideoInfo;
    }

    public final void setMemoriesSkylights(ArrayList<MemoriesSkylight> arrayList) {
        this.memoriesSkylights = arrayList;
    }

    public final void setThemeVideoInfo(List<IMMemoriesThemeVideoServerInfo> list) {
        this.themeVideoInfo = list;
    }

    public ExtraStruct(Parcel parcel) {
        this.memoriesSkylights = parcel.readArrayList(ExtraStruct.class.getClassLoader());
        this.themeVideoInfo = parcel.createTypedArrayList(IMMemoriesThemeVideoServerInfo.CREATOR);
    }
}

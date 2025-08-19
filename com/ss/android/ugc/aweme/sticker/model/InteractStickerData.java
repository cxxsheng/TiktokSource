package com.ss.android.ugc.aweme.sticker.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InteractStickerData implements Serializable, Parcelable {
    public static final Parcelable.Creator<InteractStickerData> CREATOR = new Parcelable.Creator<InteractStickerData>() { // from class: X.0SgO
        @Override // android.os.Parcelable.Creator
        public final InteractStickerData[] newArray(int i) {
            return new InteractStickerData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InteractStickerData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readSerializable());
            }
            return new InteractStickerData(arrayList);
        }
    };

    @SerializedName("plugin_sticker_structs")
    public List<InteractStickerStruct> pluginStickerStructs;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<InteractStickerStruct> list = this.pluginStickerStructs;
        dest.writeInt(list.size());
        Iterator<InteractStickerStruct> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
    }

    public final List<InteractStickerStruct> getPluginStickerStructs() {
        return this.pluginStickerStructs;
    }

    public InteractStickerData() {
        this(new CopyOnWriteArrayList());
    }

    public final void setPluginStickerStructs(List<InteractStickerStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.pluginStickerStructs = list;
    }

    public InteractStickerData(List<InteractStickerStruct> pluginStickerStructs) {
        Intrinsics.checkNotNullParameter(pluginStickerStructs, "pluginStickerStructs");
        this.pluginStickerStructs = pluginStickerStructs;
    }
}

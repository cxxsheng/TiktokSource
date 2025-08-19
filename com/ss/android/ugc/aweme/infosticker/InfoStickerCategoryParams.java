package com.ss.android.ugc.aweme.infosticker;

import X.C749860TMv;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.infosticker.InfoStickerCategoryParams;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfoStickerCategoryParams implements Serializable, Parcelable {
    public static final C749860TMv CREATOR = new Parcelable.Creator<InfoStickerCategoryParams>() { // from class: X.0TMv
        @Override // android.os.Parcelable.Creator
        public final InfoStickerCategoryParams[] newArray(int i) {
            return new InfoStickerCategoryParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfoStickerCategoryParams createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new InfoStickerCategoryParams(parcel);
        }
    };

    @SerializedName("info_sticker_category")
    public LinkedHashMap<String, String> infoStickerCategoryMap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final LinkedHashMap<String, String> getInfoStickerCategoryMap() {
        return this.infoStickerCategoryMap;
    }

    public InfoStickerCategoryParams() {
        this.infoStickerCategoryMap = new LinkedHashMap<>();
    }

    public final void setInfoStickerCategoryMap(LinkedHashMap<String, String> linkedHashMap) {
        Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
        this.infoStickerCategoryMap = linkedHashMap;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InfoStickerCategoryParams(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.LinkedHashMap<kotlin.String, kotlin.String>");
        this.infoStickerCategoryMap = (LinkedHashMap) serializable;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.infoStickerCategoryMap);
    }
}

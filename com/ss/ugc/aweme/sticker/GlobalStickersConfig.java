package com.ss.ugc.aweme.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.sticker.GlobalStickersConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class GlobalStickersConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<GlobalStickersConfig> CREATOR = new Parcelable.Creator<GlobalStickersConfig>() { // from class: X.0Fli
        @Override // android.os.Parcelable.Creator
        public final GlobalStickersConfig[] newArray(int i) {
            return new GlobalStickersConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GlobalStickersConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(GlobalStickersConfig.class.getClassLoader()));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(parcel.readParcelable(GlobalStickersConfig.class.getClassLoader()));
            }
            return new GlobalStickersConfig(arrayList, arrayList2);
        }
    };

    @SerializedName("new_hashtag_sticker")
    public List<NewHashtagStickerConfig> newHashtagSticker;

    @SerializedName("quick_flash_sticker")
    public List<QuickFlashStickerConfig> quickFlashSticker;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<QuickFlashStickerConfig> list = this.quickFlashSticker;
        dest.writeInt(list.size());
        Iterator<QuickFlashStickerConfig> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        List<NewHashtagStickerConfig> list2 = this.newHashtagSticker;
        dest.writeInt(list2.size());
        Iterator<NewHashtagStickerConfig> it2 = list2.iterator();
        while (it2.hasNext()) {
            dest.writeParcelable(it2.next(), i);
        }
    }

    public final List<NewHashtagStickerConfig> getNewHashtagSticker() {
        return this.newHashtagSticker;
    }

    public final List<QuickFlashStickerConfig> getQuickFlashSticker() {
        return this.quickFlashSticker;
    }

    public GlobalStickersConfig() {
        this(new ArrayList(), new ArrayList());
    }

    public final void setNewHashtagSticker(List<NewHashtagStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.newHashtagSticker = list;
    }

    public final void setQuickFlashSticker(List<QuickFlashStickerConfig> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.quickFlashSticker = list;
    }

    public GlobalStickersConfig(List<QuickFlashStickerConfig> quickFlashSticker, List<NewHashtagStickerConfig> newHashtagSticker) {
        Intrinsics.checkNotNullParameter(quickFlashSticker, "quickFlashSticker");
        Intrinsics.checkNotNullParameter(newHashtagSticker, "newHashtagSticker");
        this.quickFlashSticker = quickFlashSticker;
        this.newHashtagSticker = newHashtagSticker;
    }
}

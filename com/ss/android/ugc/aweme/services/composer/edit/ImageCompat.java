package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.ugc.aweme.images.Image;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ImageCompat extends Image {
    public static final Parcelable.Creator<ImageCompat> CREATOR = new Creator();
    public FilterBean filterBean;
    public List<? extends StickerItemModel> stickerItemModelList;

    public static final class Creator implements Parcelable.Creator<ImageCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ImageCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageCompat[] newArray(int i) {
            return new ImageCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.images.Image, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final FilterBean getFilterBean() {
        return this.filterBean;
    }

    public final List<StickerItemModel> getStickerItemModelList() {
        return this.stickerItemModelList;
    }

    public ImageCompat() {
        super("", null, null, null);
    }

    public final void setFilterBean(FilterBean filterBean) {
        this.filterBean = filterBean;
    }

    public final void setStickerItemModelList(List<? extends StickerItemModel> list) {
        this.stickerItemModelList = list;
    }
}

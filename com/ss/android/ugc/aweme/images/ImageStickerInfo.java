package com.ss.android.ugc.aweme.images;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageStickerInfo implements Serializable {

    @SerializedName("stickers")
    public final ArrayList<ImageStickerItemModel> stickers;

    public final ImageStickerInfo copy(ArrayList<ImageStickerItemModel> stickers) {
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        return new ImageStickerInfo(stickers);
    }

    public final ArrayList<ImageStickerItemModel> getStickers() {
        return this.stickers;
    }

    public int hashCode() {
        return Objects.hash(this.stickers);
    }

    public String toString() {
        return CheckNpe.toStringFormat("ImageStickerInfo:%s", this.stickers);
    }

    public final int getMaxStickerSublayer() {
        ArrayList<ImageStickerItemModel> arrayList = this.stickers;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<ImageStickerItemModel> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(it.next().getSubLayer()));
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList2);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public ImageStickerInfo(ArrayList<ImageStickerItemModel> stickers) {
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        this.stickers = stickers;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageStickerInfo)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((ImageStickerInfo) obj).stickers}, new Object[]{this.stickers});
    }
}

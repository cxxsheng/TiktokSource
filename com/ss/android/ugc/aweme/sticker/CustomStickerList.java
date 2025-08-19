package com.ss.android.ugc.aweme.sticker;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CustomStickerList {
    public int cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("sticker_list")
    public ArrayList<CustomStickerWrapper> stickerList = new ArrayList<>();

    public final int getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final ArrayList<CustomStickerWrapper> getStickerList() {
        return this.stickerList;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setStickerList(ArrayList<CustomStickerWrapper> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.stickerList = arrayList;
    }
}

package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.ugc.aweme.EditorInstance;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorInstanceCompat extends EditorInstance {
    public static final Parcelable.Creator<EditorInstanceCompat> CREATOR = new Creator();
    public FilterBean filterBean;
    public InteractInfo interactInfo;
    public List<? extends StickerItemModel> stickerItemModelList;

    public static final class Creator implements Parcelable.Creator<EditorInstanceCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorInstanceCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new EditorInstanceCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorInstanceCompat[] newArray(int i) {
            return new EditorInstanceCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.EditorInstance, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final FilterBean getFilterBean() {
        return this.filterBean;
    }

    public final InteractInfo getInteractInfo() {
        return this.interactInfo;
    }

    public final List<StickerItemModel> getStickerItemModelList() {
        return this.stickerItemModelList;
    }

    public EditorInstanceCompat() {
        super(null, null, null, null, null);
    }

    public final void setFilterBean(FilterBean filterBean) {
        this.filterBean = filterBean;
    }

    public final void setInteractInfo(InteractInfo interactInfo) {
        this.interactInfo = interactInfo;
    }

    public final void setStickerItemModelList(List<? extends StickerItemModel> list) {
        this.stickerItemModelList = list;
    }
}

package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.ugc.aweme.images.Image;
import com.ss.ugc.aweme.images.ImageAlbum;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ImageAlbumCompat extends ImageAlbum {
    public static final Parcelable.Creator<ImageAlbumCompat> CREATOR = new Creator();
    public List<String> draftImageList;

    public static final class Creator implements Parcelable.Creator<ImageAlbumCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageAlbumCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new ImageAlbumCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ImageAlbumCompat[] newArray(int i) {
            return new ImageAlbumCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.images.ImageAlbum, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final List<String> getDraftImageList() {
        return this.draftImageList;
    }

    public ImageAlbumCompat() {
        super(new ArrayList(), null, null, null);
    }

    public final List<String> paths() {
        List<Image> contents = getContents();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(contents, 10));
        Iterator<T> it = contents.iterator();
        while (it.hasNext()) {
            arrayList.add(((Image) it.next()).getPath());
        }
        return arrayList;
    }

    public final void setDraftImageList(List<String> list) {
        this.draftImageList = list;
    }
}

package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Images implements Slab, Serializable {
    public Boolean autoPlay;
    public ArrayList<Image> contents = new ArrayList<>();
    public int currentIndex;
    public Boolean disableAddImages;
    public List<String> draftImageList;
    public Boolean editingThumbnailOpen;

    public final Boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final ArrayList<Image> getContents() {
        return this.contents;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final Boolean getDisableAddImages() {
        return this.disableAddImages;
    }

    public final List<String> getDraftImageList() {
        return this.draftImageList;
    }

    public final Boolean getEditingThumbnailOpen() {
        return this.editingThumbnailOpen;
    }

    public final List<String> paths() {
        ArrayList<Image> arrayList = this.contents;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<Image> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().getPath());
        }
        return arrayList2;
    }

    public final void setAutoPlay(Boolean bool) {
        this.autoPlay = bool;
    }

    public final void setCurrentIndex(int i) {
        this.currentIndex = i;
    }

    public final void setDisableAddImages(Boolean bool) {
        this.disableAddImages = bool;
    }

    public final void setDraftImageList(List<String> list) {
        this.draftImageList = list;
    }

    public final void setEditingThumbnailOpen(Boolean bool) {
        this.editingThumbnailOpen = bool;
    }

    public final Image image(Function1<? super Image, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Image image = new Image();
        init.invoke(image);
        this.contents.add(image);
        return image;
    }
}

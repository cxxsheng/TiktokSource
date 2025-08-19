package com.ss.android.ugc.aweme.crossplatform.business;

import X.C520490KMq;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class AVPublishInfo implements Serializable {
    public transient BaseShortVideoContext a;
    public transient List<C520490KMq> b = new ArrayList();
    public transient AVMusic c;
    public String creationId;
    public PoiCommentImgAction currAction;
    public transient Object d;
    public boolean isContributionImagesInitialized;
    public boolean isCreationIdUpdated;

    public final Object getContributionImages() {
        return this.d;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final PoiCommentImgAction getCurrAction() {
        return this.currAction;
    }

    public final List<C520490KMq> getImageList() {
        return this.b;
    }

    public final AVMusic getMusic() {
        return this.c;
    }

    public final BaseShortVideoContext getVideoContext() {
        return this.a;
    }

    public final boolean isContributionImagesInitialized() {
        return this.isContributionImagesInitialized;
    }

    public final boolean isCreationIdUpdated() {
        return this.isCreationIdUpdated;
    }

    public AVPublishInfo() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.creationId = string;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AVPublishInfo(videoContext=");
        sb.append(this.a);
        sb.append(", imageList=");
        sb.append(this.b);
        sb.append(", music=");
        sb.append(this.c);
        sb.append(", creationId='");
        sb.append(this.creationId);
        sb.append("', isCreationIdUpdated=");
        sb.append(this.isCreationIdUpdated);
        sb.append(", contributionImages=");
        sb.append(this.d);
        sb.append(", currAction=");
        sb.append(this.currAction);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setContributionImages(Object obj) {
        this.d = obj;
    }

    public final void setContributionImagesInitialized(boolean z) {
        this.isContributionImagesInitialized = z;
    }

    public final void setCurrAction(PoiCommentImgAction poiCommentImgAction) {
        this.currAction = poiCommentImgAction;
    }

    public final void setMusic(AVMusic aVMusic) {
        this.c = aVMusic;
    }

    public final void setVideoContext(BaseShortVideoContext baseShortVideoContext) {
        this.a = baseShortVideoContext;
    }

    public final void setImageList(List<C520490KMq> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.b = list;
    }

    public final void addImageItems(List<C520490KMq> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            addImageItem((C520490KMq) it.next());
        }
    }

    public final void addImageItem(C520490KMq item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.b.contains(item)) {
            this.b.add(item);
        }
    }

    public final void addImageItem(C520490KMq item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!this.b.contains(item)) {
            this.b.add(i, item);
        }
    }

    public final void updateCreationId(String creationId, boolean z) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        if (this.isCreationIdUpdated && !z) {
            return;
        }
        this.creationId = creationId;
        this.isCreationIdUpdated = true;
    }
}

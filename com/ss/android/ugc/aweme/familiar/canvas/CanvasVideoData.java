package com.ss.android.ugc.aweme.familiar.canvas;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@CreativeSuppressCheck
/* loaded from: classes10.dex */
public final class CanvasVideoData implements Serializable {
    public List<CanvasFilterParam> _transformInfo;
    public PhotoCanvasBackground background;
    public List<CanvasVideoData> externalTracks;
    public CanvasExtra extra;
    public boolean isContainsDynamicInteractSticker;
    public boolean needExpandVideoSize;
    public List<String> photoPath;

    @DraftTransMark
    public List<CanvasSegment> sourceInfo;
    public String uniqueImageTemplateId;

    public final CanvasVideoData copy(List<CanvasSegment> list, PhotoCanvasBackground photoCanvasBackground, CanvasExtra canvasExtra, List<CanvasVideoData> list2, boolean z, String str) {
        return new CanvasVideoData(list, photoCanvasBackground, canvasExtra, list2, z, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CanvasVideoData)) {
            return false;
        }
        CanvasVideoData canvasVideoData = (CanvasVideoData) obj;
        return Intrinsics.areEqual(this.sourceInfo, canvasVideoData.sourceInfo) && Intrinsics.areEqual(this.background, canvasVideoData.background) && Intrinsics.areEqual(this.extra, canvasVideoData.extra) && Intrinsics.areEqual(this.externalTracks, canvasVideoData.externalTracks) && this.needExpandVideoSize == canvasVideoData.needExpandVideoSize && Intrinsics.areEqual(this.uniqueImageTemplateId, canvasVideoData.uniqueImageTemplateId);
    }

    public int hashCode() {
        List<CanvasSegment> list = this.sourceInfo;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        PhotoCanvasBackground photoCanvasBackground = this.background;
        int iHashCode2 = (iHashCode + (photoCanvasBackground == null ? 0 : photoCanvasBackground.hashCode())) * 31;
        CanvasExtra canvasExtra = this.extra;
        int iHashCode3 = (iHashCode2 + (canvasExtra == null ? 0 : canvasExtra.hashCode())) * 31;
        List<CanvasVideoData> list2 = this.externalTracks;
        int iHashCode4 = (((iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.needExpandVideoSize ? 1231 : 1237)) * 31;
        String str = this.uniqueImageTemplateId;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CanvasVideoData(sourceInfo=");
        sb.append(this.sourceInfo);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", externalTracks=");
        sb.append(this.externalTracks);
        sb.append(", needExpandVideoSize=");
        sb.append(this.needExpandVideoSize);
        sb.append(", uniqueImageTemplateId=");
        sb.append(this.uniqueImageTemplateId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PhotoCanvasBackground getBackground() {
        return this.background;
    }

    public final List<CanvasVideoData> getExternalTracks() {
        return this.externalTracks;
    }

    public final CanvasExtra getExtra() {
        return this.extra;
    }

    public final boolean getNeedExpandVideoSize() {
        return this.needExpandVideoSize;
    }

    public final List<String> getPhotoPath() {
        return this.photoPath;
    }

    public final List<CanvasSegment> getSourceInfo() {
        return this.sourceInfo;
    }

    public final List<CanvasFilterParam> getTransformInfo() {
        return this._transformInfo;
    }

    public final String getUniqueImageTemplateId() {
        return this.uniqueImageTemplateId;
    }

    public final boolean isContainsDynamicInteractSticker() {
        return this.isContainsDynamicInteractSticker;
    }

    public final int getCount() {
        List<CanvasSegment> list = this.sourceInfo;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final String firstPath() {
        CanvasSegment canvasSegment;
        String sourcePath;
        List<CanvasSegment> list = this.sourceInfo;
        if (list == null || (canvasSegment = (CanvasSegment) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (sourcePath = canvasSegment.getSourcePath()) == null) {
            return "";
        }
        return sourcePath;
    }

    public final void setBackground(PhotoCanvasBackground photoCanvasBackground) {
        this.background = photoCanvasBackground;
    }

    public final void setContainsDynamicInteractSticker(boolean z) {
        this.isContainsDynamicInteractSticker = z;
    }

    public final void setExternalTracks(List<CanvasVideoData> list) {
        this.externalTracks = list;
    }

    public final void setExtra(CanvasExtra canvasExtra) {
        this.extra = canvasExtra;
    }

    public final void setNeedExpandVideoSize(boolean z) {
        this.needExpandVideoSize = z;
    }

    public final void setPhotoPath(List<String> list) {
        this.photoPath = list;
    }

    public final void setSourceInfo(List<CanvasSegment> list) {
        this.sourceInfo = list;
    }

    public final void setUniqueImageTemplateId(String str) {
        this.uniqueImageTemplateId = str;
    }

    public final void putTransform(CanvasFilterParam canvasFilterParam) {
        if (canvasFilterParam == null) {
            return;
        }
        if (this._transformInfo == null) {
            this._transformInfo = new ArrayList();
        }
        List<CanvasFilterParam> list = this._transformInfo;
        if (list != null) {
            list.add(canvasFilterParam);
        }
    }

    public final CanvasFilterParam getClipTransform(int i) {
        List<CanvasFilterParam> transformInfo = getTransformInfo();
        Object obj = null;
        if (transformInfo == null) {
            return null;
        }
        Iterator<T> it = transformInfo.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((CanvasFilterParam) next).getClipIndex() == i) {
                obj = next;
                break;
            }
        }
        return (CanvasFilterParam) obj;
    }

    public final void updateSourcePath(String imagePath) {
        CanvasSegment canvasSegment;
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        List<CanvasSegment> list = this.sourceInfo;
        if (list != null && (canvasSegment = (CanvasSegment) CollectionsKt___CollectionsKt.first((List) list)) != null) {
            this.sourceInfo = CollectionsKt__CollectionsJVMKt.listOf(new CanvasSegment(imagePath, canvasSegment.getTimeIn(), canvasSegment.getTimeOut()));
            this.photoPath = CollectionsKt__CollectionsJVMKt.listOf(imagePath);
        }
    }

    public CanvasVideoData(List<CanvasSegment> list, PhotoCanvasBackground photoCanvasBackground, CanvasExtra canvasExtra, List<CanvasVideoData> list2, boolean z, String str) {
        this.sourceInfo = list;
        this.background = photoCanvasBackground;
        this.extra = canvasExtra;
        this.externalTracks = list2;
        this.needExpandVideoSize = z;
        this.uniqueImageTemplateId = str;
    }
}

package com.ss.android.ugc.aweme.images;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ImageAlbumData implements Serializable {
    public ImagesBizModel bizModel;
    public List<String> extraUploadFrames;
    public Map<Integer, ? extends List<String>> extraUploadText;

    @SerializedName("imageAlbumItems")
    public final List<ImageEditBean> imageAlbumItems;

    public final ImagesBizModel getBizModel() {
        return this.bizModel;
    }

    public final List<String> getExtraUploadFrames() {
        return this.extraUploadFrames;
    }

    public final Map<Integer, List<String>> getExtraUploadText() {
        return this.extraUploadText;
    }

    public final List<ImageEditBean> getImageAlbumItems() {
        return this.imageAlbumItems;
    }

    public final boolean shouldImageUploadExtractFrames() {
        List<ImageEditBean> list = this.imageAlbumItems;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((ImageEditBean) it.next()).getStickerInfo().getStickers().size() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void setBizModel(ImagesBizModel imagesBizModel) {
        this.bizModel = imagesBizModel;
    }

    public final void setExtraUploadFrames(List<String> list) {
        this.extraUploadFrames = list;
    }

    public final void setExtraUploadText(Map<Integer, ? extends List<String>> map) {
        this.extraUploadText = map;
    }

    public ImageAlbumData(List<ImageEditBean> imageAlbumItems, Map<Integer, ? extends List<String>> map, List<String> list, ImagesBizModel imagesBizModel) {
        Intrinsics.checkNotNullParameter(imageAlbumItems, "imageAlbumItems");
        this.imageAlbumItems = imageAlbumItems;
        this.extraUploadText = map;
        this.extraUploadFrames = list;
        this.bizModel = imagesBizModel;
    }
}

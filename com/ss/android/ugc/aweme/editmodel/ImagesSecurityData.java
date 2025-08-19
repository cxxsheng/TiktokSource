package com.ss.android.ugc.aweme.editmodel;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes53.dex */
public final class ImagesSecurityData implements Serializable {
    public List<String> imagesExtraUploadFrames;
    public Map<Integer, ? extends List<String>> imagesExtraUploadText;

    public final List<String> getImagesExtraUploadFrames() {
        return this.imagesExtraUploadFrames;
    }

    public final Map<Integer, List<String>> getImagesExtraUploadText() {
        return this.imagesExtraUploadText;
    }

    public ImagesSecurityData() {
        this(null, null);
    }

    public final void setImagesExtraUploadFrames(List<String> list) {
        this.imagesExtraUploadFrames = list;
    }

    public final void setImagesExtraUploadText(Map<Integer, ? extends List<String>> map) {
        this.imagesExtraUploadText = map;
    }

    public ImagesSecurityData(Map<Integer, ? extends List<String>> map, List<String> list) {
        this.imagesExtraUploadText = map;
        this.imagesExtraUploadFrames = list;
    }
}

package com.ss.android.ugc.aweme.im.sdk.chat.media.video;

import com.ss.android.ugc.aweme.im.camera.EffectInfo;
import com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class VideoParam extends ChangeMediaParam implements Serializable {
    public String checkPic;
    public List<String> checkTexts;
    public Serializable creationData;
    public long duration;
    public EffectInfo effectInfo;
    public Map<String, String> ext = new HashMap();
    public int fromGallery;
    public int height;
    public boolean isAigc;
    public boolean isOnceView;
    public boolean needSaveToAlbum;
    public String relativePath;
    public String shootEntrance;
    public String srcVideoMD5;
    public String thumbnailPath;
    public String videoPath;
    public int width;

    public final String getCheckPic() {
        return this.checkPic;
    }

    public final List<String> getCheckTexts() {
        return this.checkTexts;
    }

    public final Serializable getCreationData() {
        return this.creationData;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final EffectInfo getEffectInfo() {
        return this.effectInfo;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final int getFromGallery() {
        return this.fromGallery;
    }

    public final int getHeight() {
        return this.height;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam
    public ChangeMediaParam.MediaType getMediaType() {
        return ChangeMediaParam.MediaType.VIDEO;
    }

    public final boolean getNeedSaveToAlbum() {
        return this.needSaveToAlbum;
    }

    public final String getRelativePath() {
        return this.relativePath;
    }

    public final String getShootEntrance() {
        return this.shootEntrance;
    }

    public final String getSrcVideoMD5() {
        return this.srcVideoMD5;
    }

    public final String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public final String getVideoPath() {
        return this.videoPath;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isAigc() {
        return this.isAigc;
    }

    public final boolean isOnceView() {
        return this.isOnceView;
    }

    public final void setAigc(boolean z) {
        this.isAigc = z;
    }

    public final void setCheckPic(String str) {
        this.checkPic = str;
    }

    public final void setCheckTexts(List<String> list) {
        this.checkTexts = list;
    }

    public final void setCreationData(Serializable serializable) {
        this.creationData = serializable;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEffectInfo(EffectInfo effectInfo) {
        this.effectInfo = effectInfo;
    }

    public final void setFromGallery(int i) {
        this.fromGallery = i;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setNeedSaveToAlbum(boolean z) {
        this.needSaveToAlbum = z;
    }

    public final void setOnceView(boolean z) {
        this.isOnceView = z;
    }

    public final void setRelativePath(String str) {
        this.relativePath = str;
    }

    public final void setShootEntrance(String str) {
        this.shootEntrance = str;
    }

    public final void setSrcVideoMD5(String str) {
        this.srcVideoMD5 = str;
    }

    public final void setThumbnailPath(String str) {
        this.thumbnailPath = str;
    }

    public final void setVideoPath(String str) {
        this.videoPath = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setExt(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.ext = map;
    }
}

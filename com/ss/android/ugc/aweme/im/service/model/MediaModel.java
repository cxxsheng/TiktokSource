package com.ss.android.ugc.aweme.im.service.model;

import X.C0M7L;
import X.InterfaceC560800LsJ;
import android.database.Cursor;
import com.ss.android.ugc.aweme.im.service.experiment.ImTakeSameStyleAddBtnSetting;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* loaded from: classes6.dex */
public class MediaModel implements Serializable, InterfaceC560800LsJ {
    public static final C0M7L Companion = new C0M7L();
    public static final long HEADER_PART_PERMISSION_ID = -156120;
    public List<String> checkTexts;
    public transient Serializable compileData;
    public long date;
    public long dateModify;
    public long duration;
    public boolean edited;
    public String effectId;
    public String filePath;
    public long fileSize;
    public int height;
    public final long id;
    public boolean isQorLater = true;
    public boolean isResized;
    public String mimeType;
    public String relativePath;
    public String thumbnail;
    public int type;
    public int width;

    @JvmStatic
    public static final String dateAndTime(MediaModel mediaModel) {
        Companion.getClass();
        return C0M7L.LIZIZ(mediaModel);
    }

    @JvmStatic
    public static final MediaModel fromCursor(Cursor cursor) {
        Companion.getClass();
        return C0M7L.LIZJ(cursor);
    }

    public final List<String> getCheckTexts() {
        return this.checkTexts;
    }

    public final Serializable getCompileData() {
        return this.compileData;
    }

    public final long getDate() {
        return this.date;
    }

    public final long getDateModify() {
        return this.dateModify;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean getEdited() {
        return this.edited;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public long getId() {
        return this.id;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getRelativePath() {
        return this.relativePath;
    }

    public final String getThumbnail() {
        return this.thumbnail;
    }

    public final int getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isQorLater() {
        return this.isQorLater;
    }

    public final boolean isResized() {
        return this.isResized;
    }

    public final boolean isImage() {
        if (this.type == 0) {
            return true;
        }
        return false;
    }

    public final boolean isVideo() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long id = getId();
        return (int) (id ^ (id >>> 32));
    }

    public final boolean isGif() {
        if (this.type == 2) {
            return true;
        }
        return false;
    }

    public final boolean isPartPermissionHeader() {
        if (getId() == HEADER_PART_PERMISSION_ID) {
            return true;
        }
        return false;
    }

    public final MediaModel clone() {
        MediaModel mediaModel = new MediaModel(getId());
        mediaModel.isResized = this.isResized;
        mediaModel.filePath = this.filePath;
        mediaModel.relativePath = this.relativePath;
        mediaModel.date = this.date;
        mediaModel.dateModify = this.dateModify;
        mediaModel.type = this.type;
        mediaModel.duration = this.duration;
        mediaModel.fileSize = this.fileSize;
        mediaModel.mimeType = this.mimeType;
        mediaModel.thumbnail = this.thumbnail;
        mediaModel.width = this.width;
        mediaModel.checkTexts = this.checkTexts;
        mediaModel.height = this.height;
        return mediaModel;
    }

    public final void setCheckTexts(List<String> list) {
        this.checkTexts = list;
    }

    public final void setCompileData(Serializable serializable) {
        this.compileData = serializable;
    }

    public final void setDate(long j) {
        this.date = j;
    }

    public final void setDateModify(long j) {
        this.dateModify = j;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEdited(boolean z) {
        this.edited = z;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setFileSize(long j) {
        this.fileSize = j;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setMimeType(String str) {
        this.mimeType = str;
    }

    public final void setQorLater(boolean z) {
        this.isQorLater = z;
    }

    public final void setRelativePath(String str) {
        this.relativePath = str;
    }

    public final void setResized(boolean z) {
        this.isResized = z;
    }

    public final void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public MediaModel(long j) {
        this.id = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof MediaModel) && getId() == ((MediaModel) obj).getId()) {
            return true;
        }
        return false;
    }

    public final PhotoParam convertToPhotoParam(boolean z) {
        PhotoParam photoParam = new PhotoParam();
        photoParam.setRelativePath(this.relativePath);
        photoParam.setPath(this.filePath);
        photoParam.setMime(this.mimeType);
        photoParam.setWidth(this.width);
        photoParam.setHeight(this.height);
        photoParam.setGif(isGif());
        photoParam.setCheckTexts(this.checkTexts);
        photoParam.setEdited(this.edited);
        if (z && ImTakeSameStyleAddBtnSetting.LIZ()) {
            photoParam.setStickerId(null);
        } else if (photoParam.getStickerId() == null) {
            photoParam.setStickerId(this.effectId);
        }
        photoParam.compileData = this.compileData;
        return photoParam;
    }

    public final PhotoParam convertToPhotoParam(int i, int i2) {
        PhotoParam photoParam = new PhotoParam();
        photoParam.setRelativePath(this.relativePath);
        photoParam.setPath(this.filePath);
        photoParam.setMime(this.mimeType);
        photoParam.setWidth(i);
        photoParam.setHeight(i2);
        photoParam.setGif(isGif());
        photoParam.setCheckTexts(this.checkTexts);
        photoParam.setEdited(this.edited);
        photoParam.compileData = this.compileData;
        return photoParam;
    }

    public static /* synthetic */ PhotoParam convertToPhotoParam$default(MediaModel mediaModel, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            return mediaModel.convertToPhotoParam(z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: convertToPhotoParam");
    }
}

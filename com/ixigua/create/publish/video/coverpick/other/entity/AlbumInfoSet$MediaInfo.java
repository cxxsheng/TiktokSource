package com.ixigua.create.publish.video.coverpick.other.entity;

import android.net.Uri;
import java.io.Serializable;

/* loaded from: classes30.dex */
public abstract class AlbumInfoSet$MediaInfo implements Serializable, Comparable<AlbumInfoSet$MediaInfo> {
    public static final long serialVersionUID = 4768639343898021972L;
    public int bucketId;
    public long dateModify;
    public long dateTaken;
    public int decodeStatus;
    public int id;
    public int imageHeight;
    public int imageWidth;
    public boolean isSelect;
    public long mediaSize;
    public String parentPath;
    public int position;
    public int rotation;
    public boolean isValid = true;
    public boolean enable = true;
    public String parentName = "";

    public abstract int getMediaType();

    public abstract Uri getShowImagePath();

    public int getBucketId() {
        return this.bucketId;
    }

    public long getDateModify() {
        return this.dateModify;
    }

    public long getDateTaken() {
        return this.dateTaken;
    }

    public int getDecodeStatus() {
        return this.decodeStatus;
    }

    public int getId() {
        return this.id;
    }

    public int getImageHeight() {
        return this.imageHeight;
    }

    public int getImageWidth() {
        return this.imageWidth;
    }

    public long getMediaSize() {
        return this.mediaSize;
    }

    public String getParentName() {
        return this.parentName;
    }

    public String getParentPath() {
        return this.parentPath;
    }

    public int getPosition() {
        return this.position;
    }

    public int getRotation() {
        return this.rotation;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public boolean isSelect() {
        return this.isSelect;
    }

    public boolean isValid() {
        return this.isValid;
    }

    public void setBucketId(int i) {
        this.bucketId = i;
    }

    public void setDateModify(long j) {
        this.dateModify = j;
    }

    public void setDateTaken(long j) {
        this.dateTaken = j;
    }

    public void setDecodeStatus(int i) {
        this.decodeStatus = i;
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setImageHeight(int i) {
        this.imageHeight = i;
    }

    public void setImageWidth(int i) {
        this.imageWidth = i;
    }

    public void setMediaSize(long j) {
        this.mediaSize = j;
    }

    public void setParentName(String str) {
        this.parentName = str;
    }

    public void setParentPath(String str) {
        this.parentPath = str;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public void setRotation(int i) {
        this.rotation = i;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public void setValid(boolean z) {
        this.isValid = z;
    }

    @Override // java.lang.Comparable
    public int compareTo(AlbumInfoSet$MediaInfo albumInfoSet$MediaInfo) {
        if (albumInfoSet$MediaInfo.getDateTaken() > this.dateTaken) {
            return 1;
        }
        if (albumInfoSet$MediaInfo.getDateTaken() < this.dateTaken) {
            return -1;
        }
        return 0;
    }
}
